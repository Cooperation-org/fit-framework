/*---------------------------------------------------------------------------------------------
 *  Copyright (c) 2026 Huawei Technologies Co., Ltd. All rights reserved.
 *  This file is a part of the ModelEngine Project.
 *  Licensed under the MIT License. See License.txt in the project root for license information.
 *--------------------------------------------------------------------------------------------*/

package modelengine.fel.community.tool.youcom;

import static org.assertj.core.api.Assertions.assertThat;

import modelengine.fel.tool.Tool;
import modelengine.fel.tool.annotation.Group;
import modelengine.fel.tool.annotation.ToolMethod;
import modelengine.fitframework.annotation.Genericable;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

/**
 * 验证 {@link YouComSearchService} 上的工具注解能够被 FEL 工具框架正确解析。
 * <p>该测试不依赖 HTTP 或容器启动，直接通过 {@link Tool.Metadata#fromMethod(Method)} 验证注解语义，
 * 证明该接口可以被 {@code tool-discoverer} 正常发现和注册。</p>
 *
 * @author Amos Mwangi
 * @since 2026-07-08
 */
@DisplayName("测试 YouComSearchService 的工具元数据")
public class YouComSearchServiceMetadataTest {
    @Test
    @DisplayName("应正确解析组名、命名空间、工具名与描述")
    void shouldResolveGroupNamespaceNameAndDescription() throws NoSuchMethodException {
        Method method = YouComSearchService.class.getDeclaredMethod("webSearch", String.class, Integer.class,
                String.class);

        Group group = YouComSearchService.class.getAnnotation(Group.class);
        assertThat(group.name()).isEqualTo("youcom_search_service");

        ToolMethod toolMethod = method.getAnnotation(ToolMethod.class);
        assertThat(toolMethod.namespace()).isEqualTo("youcom");
        assertThat(toolMethod.name()).isEqualTo("web_search");
        assertThat(toolMethod.description()).isEqualTo("使用 You.com 联网搜索获取实时信息");

        Genericable genericable = method.getAnnotation(Genericable.class);
        assertThat(genericable.value()).isEqualTo("modelengine.fel.community.tool.youcom.web_search");

        Tool.Metadata metadata = Tool.Metadata.fromMethod(method);
        assertThat(metadata.definitionGroupName()).isEqualTo("youcom_search_service");
        assertThat(metadata.description()).isEqualTo("使用 You.com 联网搜索获取实时信息");
    }

    @Test
    @DisplayName("应正确解析参数顺序与必填参数")
    void shouldResolveParameterOrderAndRequiredParameters() throws NoSuchMethodException {
        Method method = YouComSearchService.class.getDeclaredMethod("webSearch", String.class, Integer.class,
                String.class);
        Tool.Metadata metadata = Tool.Metadata.fromMethod(method);

        assertThat(metadata.parameterOrder()).containsExactly("query", "count", "freshness");
        assertThat(metadata.requiredParameters()).containsExactly("query");
        assertThat(metadata.parameterTypes()).containsExactly(String.class, Integer.class, String.class);
    }

    @Test
    @DisplayName("应正确解析返回值类型为字符串")
    void shouldResolveReturnTypeAsString() throws NoSuchMethodException {
        Method method = YouComSearchService.class.getDeclaredMethod("webSearch", String.class, Integer.class,
                String.class);
        assertThat(method.getReturnType()).isEqualTo(String.class);
    }
}
