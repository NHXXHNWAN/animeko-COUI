/*
 * Copyright (C) 2024-2025 OpenAni and contributors.
 *
 * 此源代码的使用受 GNU AFFERO GENERAL PUBLIC LICENSE version 3 许可证的约束, 可以在以下链接找到该许可证.
 * Use of this source code is governed by the GNU AGPLv3 license, which can be found at the following link.
 *
 * https://github.com/open-ani/ani/blob/main/LICENSE
 */

package me.him188.ani.app.ui.adaptive.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import io.github.suqi8.coui.kmp.blur.Backdrop
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.ViewBlurStyle
import io.github.suqi8.coui.kmp.blur.couiViewBlur
import io.github.suqi8.coui.kmp.blur.isRuntimeShaderSupported
import io.github.suqi8.coui.kmp.blur.rememberLayerBackdrop
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.effect.MaterialBackdropSpec
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * 记录主页面内容的 backdrop, 供 COUI 17 浮动导航栏的底栏材质模糊.
 * 不支持 RuntimeShader 时返回 `null`, 导航栏使用 COUI 自带的不透明填充.
 *
 * 与 COUI 示例 app 的 `rememberBlurBackdrop` 相同: 以 `backgroundWithCard` 作为截取时的底色.
 */
@Composable
fun rememberCouiPageBackdrop(): LayerBackdrop? {
    if (!isRuntimeShaderSupported()) return null
    return rememberLayerBackdrop(backgroundColor = COUITheme.colorScheme.backgroundWithCard)
}

/**
 * 把 coui-blur 的 [Backdrop] 接到 coui-ui 的材质模糊上, 用于 `LocalMaterialBackdrop`.
 * 与 COUI 示例 app 的 `rememberMaterialBackdropProvider` 相同.
 */
@Composable
fun rememberCouiMaterialBackdropProvider(backdrop: Backdrop?): MaterialBackdropProvider? {
    return remember(backdrop) {
        if (backdrop != null) {
            object : MaterialBackdropProvider {
                override fun materialBackdrop(spec: MaterialBackdropSpec, shape: Shape): Modifier =
                    Modifier.couiViewBlur(backdrop = backdrop, style = spec.toViewBlurStyle(), shape = shape)

                override fun animatedMaterialBackdrop(spec: () -> MaterialBackdropSpec, shape: Shape): Modifier =
                    Modifier.couiViewBlur(backdrop = backdrop, style = { spec().toViewBlurStyle() }, shape = shape)
            }
        } else {
            null
        }
    }
}

private fun MaterialBackdropSpec.toViewBlurStyle(): ViewBlurStyle = ViewBlurStyle(
    blurRadiusPx = blurRadiusPx,
    layer1 = layer1,
    mode1 = mode1,
    layer2 = layer2,
    mode2 = mode2,
)
