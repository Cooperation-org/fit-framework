/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom.entity;

import java.util.List;

/**
 * 表示 You.com 搜索接口响应中的 {@code results} 字段。
 * <p>{@code web} 与 {@code news} 均可能缺失，调用方需要防御式处理。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
public class YouComSearchResults {
    private List<YouComSearchResultItem> web;
    private List<YouComSearchResultItem> news;

    /**
     * 获取网页搜索结果列表。
     *
     * @return 表示网页搜索结果列表的 {@link List}{@code <}{@link YouComSearchResultItem}{@code >}，可能为 {@code null}。
     */
    public List<YouComSearchResultItem> web() {
        return this.web;
    }

    /**
     * 获取新闻搜索结果列表。
     *
     * @return 表示新闻搜索结果列表的 {@link List}{@code <}{@link YouComSearchResultItem}{@code >}，可能为 {@code null}。
     */
    public List<YouComSearchResultItem> news() {
        return this.news;
    }
}
