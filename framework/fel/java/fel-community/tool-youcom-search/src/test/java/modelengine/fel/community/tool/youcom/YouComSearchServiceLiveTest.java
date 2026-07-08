/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom;

import static org.assertj.core.api.Assertions.assertThat;

import modelengine.fel.community.tool.youcom.api.YouComSearchApi;
import modelengine.fel.community.tool.youcom.config.YouComSearchConfig;
import modelengine.fit.http.client.HttpClassicClientFactory;
import modelengine.fit.http.client.okhttp.OkHttpClassicClientFactory;
import modelengine.fit.serialization.json.jackson.JacksonObjectSerializer;
import modelengine.fit.value.fastjson.FastJsonValueHandler;
import modelengine.fitframework.serialization.ObjectSerializer;
import modelengine.fitframework.util.MapBuilder;
import modelengine.fitframework.value.ValueFetcher;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.util.Map;

/**
 * {@link YouComSearchServiceImpl} 的真实接口联调测试。
 * <p>仅当环境变量 {@value YouComSearchApi#API_KEY_ENV_NAME} 存在时才会执行，
 * 避免在没有密钥的流水线环境中失败；执行时仅发起一次真实的网络请求。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@EnabledIfEnvironmentVariable(named = YouComSearchApi.API_KEY_ENV_NAME, matches = ".+")
public class YouComSearchServiceLiveTest {
    @Test
    @DisplayName("使用真实密钥调用 You.com 接口，应返回非空的检索结果")
    void shouldReturnRealResultWhenApiKeyPresent() {
        ObjectSerializer jsonSerializer = new JacksonObjectSerializer(null, null, null, false);
        Map<String, ObjectSerializer> serializers =
                MapBuilder.<String, ObjectSerializer>get().put("json", jsonSerializer).build();
        ValueFetcher valueFetcher = new FastJsonValueHandler();
        HttpClassicClientFactory httpClientFactory = new OkHttpClassicClientFactory(serializers, valueFetcher, 1);
        YouComSearchConfig config = new YouComSearchConfig();
        YouComSearchServiceImpl service = new YouComSearchServiceImpl(httpClientFactory, config, jsonSerializer);
        String result = service.webSearch("ModelEngine FIT framework", 3, null);
        assertThat(result).isNotBlank();
        assertThat(result).doesNotContain("未检测到 You.com 搜索密钥");
        assertThat(result).contains("检索完成");
    }
}
