/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom;

import modelengine.fel.tool.annotation.Group;
import modelengine.fel.tool.annotation.ToolMethod;
import modelengine.fitframework.annotation.Genericable;
import modelengine.fitframework.annotation.Property;

/**
 * 表示 You.com 联网搜索工具的接口定义。
 * <p>该工具通过 You.com 的搜索接口，为智能体提供联网检索能力，返回格式化后的中文文本结果。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@Group(name = "youcom_search_service")
public interface YouComSearchService {
    /**
     * 使用 You.com 检索互联网上的相关信息。
     *
     * @param query 表示检索关键字的 {@link String}。
     * @param count 表示期望返回结果条数的 {@link Integer}，默认值为 {@code 5}，实际会被限制在
     * {@code 1} 到 {@code 20} 之间。
     * @param freshness 表示结果时效性过滤条件的 {@link String}，可选，取值参考 You.com 官方文档
     * （例如 {@code day}、{@code week}、{@code month}、{@code year}）。
     * @return 表示格式化后的检索结果的 {@link String}；当密钥未配置或调用失败时，返回对应的中文提示信息，不会抛出异常。
     */
    @ToolMethod(namespace = "youcom", name = "web_search", description = "使用 You.com 联网搜索获取实时信息")
    @Genericable("modelengine.fel.community.tool.youcom.web_search")
    String webSearch(@Property(description = "检索关键字", required = true) String query,
            @Property(description = "期望返回的结果条数，默认 5 条，最多 20 条", defaultValue = "5") Integer count,
            @Property(description = "结果时效性，可选，如 day、week、month、year") String freshness);
}
