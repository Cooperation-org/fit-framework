/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom.config;

import modelengine.fel.community.tool.youcom.api.YouComSearchApi;
import modelengine.fitframework.annotation.AcceptConfigValues;
import modelengine.fitframework.annotation.Component;

/**
 * 表示 You.com 搜索工具的可选配置。
 * <p>密钥不在此配置范围内：出于安全约定，密钥只能通过环境变量
 * {@value YouComSearchApi#API_KEY_ENV_NAME} 提供，不支持配置文件覆盖。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@Component
@AcceptConfigValues("fel.youcom-search")
public class YouComSearchConfig {
    private String apiBase = YouComSearchApi.DEFAULT_API_BASE;
    private int connectTimeout = 10000;
    private int readTimeout = 10000;

    /**
     * 获取 You.com 搜索服务地址。
     *
     * @return 表示服务地址的 {@link String}。
     */
    public String getApiBase() {
        return this.apiBase;
    }

    /**
     * 设置 You.com 搜索服务地址。
     *
     * @param apiBase 表示服务地址的 {@link String}。
     */
    public void setApiBase(String apiBase) {
        this.apiBase = apiBase;
    }

    /**
     * 获取连接建立的超时时间。
     *
     * @return 表示连接建立超时时间的 {@code int}，单位毫秒。
     */
    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    /**
     * 设置连接建立的超时时间。
     *
     * @param connectTimeout 表示连接建立超时时间的 {@code int}，单位毫秒。
     */
    public void setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
    }

    /**
     * 获取读取响应的超时时间。
     *
     * @return 表示读取响应超时时间的 {@code int}，单位毫秒。
     */
    public int getReadTimeout() {
        return this.readTimeout;
    }

    /**
     * 设置读取响应的超时时间。
     *
     * @param readTimeout 表示读取响应超时时间的 {@code int}，单位毫秒。
     */
    public void setReadTimeout(int readTimeout) {
        this.readTimeout = readTimeout;
    }
}
