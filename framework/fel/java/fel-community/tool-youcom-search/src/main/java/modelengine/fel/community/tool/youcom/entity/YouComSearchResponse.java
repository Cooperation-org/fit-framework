/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom.entity;

/**
 * 表示 You.com 搜索接口的响应。
 * <p>仅映射当前工具需要用到的字段，其余字段（如 {@code metadata}）按需忽略。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
public class YouComSearchResponse {
    private YouComSearchResults results;

    /**
     * 获取搜索结果集合。
     *
     * @return 表示搜索结果集合的 {@link YouComSearchResults}，可能为 {@code null}。
     */
    public YouComSearchResults results() {
        return this.results;
    }
}
