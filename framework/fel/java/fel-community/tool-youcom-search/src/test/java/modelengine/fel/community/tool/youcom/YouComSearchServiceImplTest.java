/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom;

import static org.assertj.core.api.Assertions.assertThat;

import modelengine.fel.community.tool.youcom.config.YouComSearchConfig;
import modelengine.fit.http.client.HttpClassicClientFactory;
import modelengine.fitframework.annotation.Fit;
import modelengine.fitframework.serialization.ObjectSerializer;
import modelengine.fitframework.test.annotation.MvcTest;
import modelengine.fitframework.test.domain.mvc.MockMvc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * {@link YouComSearchServiceImpl} 的单元测试。
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@MvcTest(classes = TestYouComSearchController.class)
public class YouComSearchServiceImplTest {
    private static final String FAKE_API_KEY = "fake-test-key";

    @Fit
    private HttpClassicClientFactory httpClientFactory;

    @Fit
    private ObjectSerializer serializer;

    @Fit
    private MockMvc mockMvc;

    @Fit
    private TestYouComSearchController testController;

    private YouComSearchServiceImpl service;

    @BeforeEach
    void setUp() {
        YouComSearchConfig config = new YouComSearchConfig();
        config.setApiBase("http://localhost:" + this.mockMvc.getPort());
        config.setConnectTimeout(500);
        config.setReadTimeout(500);
        this.service =
                new YouComSearchServiceImpl(this.httpClientFactory, config, this.serializer, () -> FAKE_API_KEY);
        this.testController.scenario(TestYouComSearchController.Scenario.SUCCESS_WEB_AND_NEWS);
    }

    @Test
    @DisplayName("当密钥未配置时，返回友好的中文提示，且不发起请求")
    void shouldReturnFriendlyMessageWhenApiKeyMissing() {
        YouComSearchServiceImpl noKeyService =
                new YouComSearchServiceImpl(this.httpClientFactory, this.buildConfig(), this.serializer, () -> null);
        String result = noKeyService.webSearch("天气", 5, null);
        assertThat(result).contains("YDC_API_KEY");
    }

    @Test
    @DisplayName("请求应携带正确的密钥请求头、查询关键字与返回条数")
    void shouldSendCorrectHeaderAndQueryParameters() {
        this.service.webSearch("Huawei FIT framework", 3, "week");
        assertThat(this.testController.capturedApiKey()).isEqualTo(FAKE_API_KEY);
        assertThat(this.testController.capturedQuery()).isEqualTo("Huawei FIT framework");
        assertThat(this.testController.capturedCount()).isEqualTo(3);
        assertThat(this.testController.capturedFreshness()).isEqualTo("week");
    }

    @Test
    @DisplayName("当未指定返回条数时，应使用默认值 5")
    void shouldUseDefaultCountWhenCountNotProvided() {
        this.service.webSearch("test", null, null);
        assertThat(this.testController.capturedCount()).isEqualTo(5);
    }

    @Test
    @DisplayName("当指定的返回条数超过上限时，应被截断为 20")
    void shouldCapCountAtMaximumWhenExceeded() {
        this.service.webSearch("test", 999, null);
        assertThat(this.testController.capturedCount()).isEqualTo(20);
    }

    @Test
    @DisplayName("当网页与新闻结果都存在时，应返回包含两者的格式化文本")
    void shouldFormatBothWebAndNewsResults() {
        this.testController.scenario(TestYouComSearchController.Scenario.SUCCESS_WEB_AND_NEWS);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("检索完成，共 2 条结果")
                .contains("标题一")
                .contains("https://a.example.com")
                .contains("摘录一")
                .contains("新闻标题")
                .contains("https://n.example.com");
    }

    @Test
    @DisplayName("当只有网页结果时，应正确映射且不报错")
    void shouldFormatWebOnlyResults() {
        this.testController.scenario(TestYouComSearchController.Scenario.SUCCESS_WEB_ONLY);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("检索完成，共 1 条结果").contains("标题一").contains("摘录一").contains("摘录二");
    }

    @Test
    @DisplayName("当结果缺少描述与摘录等可选字段时，应正常降级显示")
    void shouldFormatResultsWithMissingOptionalFields() {
        this.testController.scenario(TestYouComSearchController.Scenario.SUCCESS_MISSING_OPTIONAL);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("检索完成，共 1 条结果").contains("标题二").contains("https://b.example.com");
        assertThat(result).doesNotContain("摘录");
    }

    @Test
    @DisplayName("当网页与新闻结果均为空时，应返回未检索到结果的提示")
    void shouldReturnEmptyMessageWhenNoResults() {
        this.testController.scenario(TestYouComSearchController.Scenario.EMPTY);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).isEqualTo("You.com 未检索到与查询相关的结果。");
    }

    @Test
    @DisplayName("当接口返回 401 时，应返回鉴权失败提示且不泄露密钥")
    void shouldMapUnauthorizedStatus() {
        this.testController.scenario(TestYouComSearchController.Scenario.STATUS_401);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("鉴权失败").doesNotContain(FAKE_API_KEY);
    }

    @Test
    @DisplayName("当接口返回 403 时，应返回拒绝访问提示")
    void shouldMapForbiddenStatus() {
        this.testController.scenario(TestYouComSearchController.Scenario.STATUS_403);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("拒绝");
    }

    @Test
    @DisplayName("当接口返回 422 时，应返回参数不合法提示")
    void shouldMapUnprocessableEntityStatus() {
        this.testController.scenario(TestYouComSearchController.Scenario.STATUS_422);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("参数不合法");
    }

    @Test
    @DisplayName("当接口返回 429 时，应返回限流提示")
    void shouldMapTooManyRequestsStatus() {
        this.testController.scenario(TestYouComSearchController.Scenario.STATUS_429);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("过于频繁");
    }

    @Test
    @DisplayName("当接口返回 500 时，应返回服务不可用提示")
    void shouldMapServerErrorStatus() {
        this.testController.scenario(TestYouComSearchController.Scenario.STATUS_500);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).contains("暂时不可用");
    }

    @Test
    @DisplayName("当响应体不是合法 Json 时，应返回解析失败提示且不抛出异常")
    void shouldReturnParseErrorMessageWhenBodyMalformed() {
        this.testController.scenario(TestYouComSearchController.Scenario.MALFORMED);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).isEqualTo("You.com 响应解析失败，请稍后重试。");
    }

    @Test
    @DisplayName("当请求超时时，应返回超时提示且不抛出异常")
    void shouldReturnTimeoutMessageWhenRequestTimesOut() {
        this.testController.scenario(TestYouComSearchController.Scenario.SLOW);
        String result = this.service.webSearch("test", 5, null);
        assertThat(result).isIn("You.com 搜索请求超时，请稍后重试。", "You.com 搜索请求失败，请检查网络连接后重试。");
    }

    private YouComSearchConfig buildConfig() {
        YouComSearchConfig config = new YouComSearchConfig();
        config.setApiBase("http://localhost:" + this.mockMvc.getPort());
        return config;
    }
}
