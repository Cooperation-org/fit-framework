/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom.api;

/**
 * 提供 You.com 联网搜索接口的相关常量。
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
public interface YouComSearchApi {
    /**
     * You.com 搜索服务默认的地址。
     */
    String DEFAULT_API_BASE = "https://ydc-index.io";

    /**
     * 搜索请求的端点。
     */
    String SEARCH_ENDPOINT = "/v1/search";

    /**
     * 请求头中携带密钥的字段名。
     */
    String API_KEY_HEADER = "X-API-Key";

    /**
     * 查询关键字的请求参数名。
     */
    String PARAM_QUERY = "query";

    /**
     * 返回条数的请求参数名。
     */
    String PARAM_COUNT = "count";

    /**
     * 结果新鲜度的请求参数名。
     */
    String PARAM_FRESHNESS = "freshness";

    /**
     * 密钥来源的环境变量名。
     */
    String API_KEY_ENV_NAME = "YDC_API_KEY";
}
