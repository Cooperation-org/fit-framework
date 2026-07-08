/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom;

import modelengine.fel.community.tool.youcom.api.YouComSearchApi;
import modelengine.fit.http.annotation.GetMapping;
import modelengine.fit.http.annotation.RequestHeader;
import modelengine.fit.http.annotation.RequestQuery;
import modelengine.fit.http.protocol.HttpResponse;
import modelengine.fit.http.protocol.HttpResponseStatus;
import modelengine.fitframework.annotation.Component;

/**
 * 表示测试用的模拟 You.com 搜索服务端。
 * <p>通过 {@link #scenario} 控制返回的场景，供单元测试驱动不同的响应分支。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@Component
public class TestYouComSearchController {
    /**
     * 表示测试可以驱动的响应场景。
     */
    public enum Scenario {
        /** 网页与新闻结果都存在。 */
        SUCCESS_WEB_AND_NEWS,
        /** 仅存在网页结果。 */
        SUCCESS_WEB_ONLY,
        /** 结果缺失可选字段（描述、摘录）。 */
        SUCCESS_MISSING_OPTIONAL,
        /** 网页与新闻均为空列表。 */
        EMPTY,
        /** 模拟 401 鉴权失败。 */
        STATUS_401,
        /** 模拟 403 拒绝访问。 */
        STATUS_403,
        /** 模拟 422 参数不合法。 */
        STATUS_422,
        /** 模拟 429 限流。 */
        STATUS_429,
        /** 模拟 500 服务异常。 */
        STATUS_500,
        /** 返回不合法的 Json 文本。 */
        MALFORMED,
        /** 睡眠超过客户端超时时间，模拟超时。 */
        SLOW
    }

    private volatile Scenario scenario = Scenario.SUCCESS_WEB_AND_NEWS;
    private volatile String capturedApiKey;
    private volatile String capturedQuery;
    private volatile Integer capturedCount;
    private volatile String capturedFreshness;

    /**
     * 设置下一次请求要驱动的场景。
     *
     * @param scenario 表示待驱动场景的 {@link Scenario}。
     */
    public void scenario(Scenario scenario) {
        this.scenario = scenario;
    }

    /**
     * 获取上一次请求捕获到的密钥请求头。
     *
     * @return 表示密钥的 {@link String}。
     */
    public String capturedApiKey() {
        return this.capturedApiKey;
    }

    /**
     * 获取上一次请求捕获到的检索关键字。
     *
     * @return 表示检索关键字的 {@link String}。
     */
    public String capturedQuery() {
        return this.capturedQuery;
    }

    /**
     * 获取上一次请求捕获到的返回条数。
     *
     * @return 表示返回条数的 {@link Integer}。
     */
    public Integer capturedCount() {
        return this.capturedCount;
    }

    /**
     * 获取上一次请求捕获到的时效性参数。
     *
     * @return 表示时效性参数的 {@link String}。
     */
    public String capturedFreshness() {
        return this.capturedFreshness;
    }

    /**
     * 模拟 You.com 搜索接口。
     *
     * @param apiKey 表示请求头中携带的密钥的 {@link String}。
     * @param query 表示检索关键字的 {@link String}。
     * @param count 表示返回条数的 {@link Integer}。
     * @param freshness 表示时效性参数的 {@link String}。
     * @return 表示响应内容的 {@link Object}，错误场景返回 {@link HttpResponse}，其余场景返回响应体文本。
     */
    @GetMapping(YouComSearchApi.SEARCH_ENDPOINT)
    public Object search(@RequestHeader(value = "X-API-Key", required = false) String apiKey,
            @RequestQuery("query") String query, @RequestQuery("count") Integer count,
            @RequestQuery(value = "freshness", required = false) String freshness) {
        this.capturedApiKey = apiKey;
        this.capturedQuery = query;
        this.capturedCount = count;
        this.capturedFreshness = freshness;
        switch (this.scenario) {
            case STATUS_401:
                return HttpResponse.create(HttpResponseStatus.UNAUTHORIZED, "");
            case STATUS_403:
                return HttpResponse.create(HttpResponseStatus.FORBIDDEN, "");
            case STATUS_422:
                return HttpResponse.create(HttpResponseStatus.UNPROCESSABLE_ENTITY, "");
            case STATUS_429:
                return HttpResponse.create(HttpResponseStatus.TOO_MANY_REQUESTS, "");
            case STATUS_500:
                return HttpResponse.create(HttpResponseStatus.INTERNAL_SERVER_ERROR, "");
            case MALFORMED:
                return "{not-a-valid-json";
            case EMPTY:
                return "{\"results\":{\"web\":[],\"news\":[]}}";
            case SUCCESS_WEB_ONLY:
                return "{\"results\":{\"web\":[{\"url\":\"https://a.example.com\",\"title\":\"标题一\","
                        + "\"description\":\"描述一\",\"snippets\":[\"摘录一\",\"摘录二\"]}]}}";
            case SUCCESS_MISSING_OPTIONAL:
                return "{\"results\":{\"web\":[{\"url\":\"https://b.example.com\",\"title\":\"标题二\"}]}}";
            case SLOW:
                this.sleepQuietly();
                return "{\"results\":{\"web\":[{\"url\":\"https://c.example.com\",\"title\":\"标题三\"}]}}";
            case SUCCESS_WEB_AND_NEWS:
            default:
                return "{\"results\":{\"web\":[{\"url\":\"https://a.example.com\",\"title\":\"标题一\","
                        + "\"description\":\"描述一\",\"snippets\":[\"摘录一\"]}],"
                        + "\"news\":[{\"url\":\"https://n.example.com\",\"title\":\"新闻标题\","
                        + "\"description\":\"新闻描述\",\"snippets\":[\"新闻摘录\"]}]}}";
        }
    }

    private void sleepQuietly() {
        try {
            Thread.sleep(1500L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
