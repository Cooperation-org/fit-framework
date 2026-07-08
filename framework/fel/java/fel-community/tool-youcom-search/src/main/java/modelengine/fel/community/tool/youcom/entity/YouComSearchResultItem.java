/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom.entity;

import java.util.List;

/**
 * 表示 You.com 搜索接口中单条网页或新闻结果。
 * <p>除 {@code url}、{@code title}、{@code description}、{@code snippets} 外的其余字段
 * （如 {@code page_age}、{@code contents}、{@code authors}）均视为可选，当前工具不做映射。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
public class YouComSearchResultItem {
    private String url;
    private String title;
    private String description;
    private List<String> snippets;

    /**
     * 获取结果的链接地址。
     *
     * @return 表示链接地址的 {@link String}，可能为 {@code null}。
     */
    public String url() {
        return this.url;
    }

    /**
     * 获取结果的标题。
     *
     * @return 表示标题的 {@link String}，可能为 {@code null}。
     */
    public String title() {
        return this.title;
    }

    /**
     * 获取结果的摘要描述。
     *
     * @return 表示摘要描述的 {@link String}，可能为 {@code null}。
     */
    public String description() {
        return this.description;
    }

    /**
     * 获取结果的正文摘录列表。
     *
     * @return 表示正文摘录列表的 {@link List}{@code <}{@link String}{@code >}，可能为 {@code null}。
     */
    public List<String> snippets() {
        return this.snippets;
    }
}
