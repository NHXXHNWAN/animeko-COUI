/*
 * Copyright (C) 2024-2025 OpenAni and contributors.
 *
 * 此源代码的使用受 GNU AFFERO GENERAL PUBLIC LICENSE version 3 许可证的约束, 可以在以下链接找到该许可证.
 * Use of this source code is governed by the GNU AGPLv3 license, which can be found at the following link.
 *
 * https://github.com/open-ani/ani/blob/main/LICENSE
 */

package me.him188.ani.app.ui.settings.framework.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.suqi8.coui.kmp.basic.BasicComponent
import io.github.suqi8.coui.kmp.basic.BasicComponentDefaults
import io.github.suqi8.coui.kmp.basic.Card
import io.github.suqi8.coui.kmp.basic.HorizontalDivider
import io.github.suqi8.coui.kmp.preference.PreferenceCategoryDefaults
import io.github.suqi8.coui.kmp.preference.PreferenceCategoryMarginStartType
import io.github.suqi8.coui.kmp.preference.PreferenceCategoryTitleType
import io.github.suqi8.coui.kmp.theme.COUITheme
import me.him188.ani.app.ui.foundation.layout.cardVerticalPadding
import me.him188.ani.app.ui.foundation.layout.currentWindowAdaptiveInfo1
import me.him188.ani.app.ui.foundation.text.ProvideTextStyleContentColor

object SettingsDefaults {
    val groupBackgroundColor
        @Composable
        get() = Color.Transparent

    @Composable
    fun listItemColors() = ListItemDefaults.colors(containerColor = groupBackgroundColor)

    /**
     * 设置页的页面背景: COUI 的 `backgroundWithCard`, 卡片在其上显示为圆角白卡 (深色模式为深灰卡).
     */
    val pageBackgroundColor: Color
        @Composable
        get() = COUITheme.colorScheme.backgroundWithCard

    @Composable
    fun ItemIcon(
        modifier: Modifier = Modifier,
        content: @Composable () -> Unit,
    ) {
        Box(
            modifier.defaultMinSize(minWidth = 28.dp, minHeight = 28.dp),
            contentAlignment = Alignment.Center,
        ) {
            CompositionLocalProvider(LocalContentColor provides COUITheme.colorScheme.labelPrimary) {
                content()
            }
        }
    }
}

/**
 * 设置项的 DSL. 分组为 COUI 的分类标题加圆角卡片, 设置项为 COUI 行 ([BasicComponent]),
 * 与 ColorOS 17 系统设置一致.
 *
 * 设置项的标题和描述是调用方提供的 Material [androidx.compose.material3.Text],
 * 这里通过 Material 的 `LocalTextStyle` / `LocalContentColor` 给它们套上 COUI 的字号和颜色.
 */
@SettingsDsl
abstract class SettingsScope {
    companion object {
        @Stable
        val itemHorizontalPadding = 16.dp

        @Stable
        val itemExtraHorizontalPadding = 8.dp

        @Stable
        val itemVerticalSpacing: Dp
            @Composable
            get() = currentWindowAdaptiveInfo1().windowSizeClass.cardVerticalPadding
    }

    @Stable
    @PublishedApi
    internal inline val labelAlpha get() = 0.8f

    @SettingsDsl
    @Composable
    fun Group(
        title: @Composable () -> Unit,
        modifier: Modifier = Modifier,
        description: (@Composable () -> Unit)? = null,
        useThinHeader: Boolean = false,
        actions: (@Composable RowScope.() -> Unit)? = null,
        content: @Composable ColumnScope.() -> Unit,
    ) {
        val categoryTitleType = PreferenceCategoryTitleType.Small
        val categoryMargin = PreferenceCategoryDefaults.insideMargin(PreferenceCategoryMarginStartType.Large)
        val layoutDirection = LocalLayoutDirection.current
        val categoryStart = categoryMargin.calculateStartPadding(layoutDirection)
        Column(modifier.fillMaxWidth()) {
            // 分类标题 (COUIPreferenceCategory)
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(
                        PaddingValues(
                            start = categoryStart,
                            top = if (useThinHeader) 0.dp else categoryMargin.calculateTopPadding(),
                            end = if (actions != null) 16.dp else maxOf(categoryStart, categoryMargin.calculateEndPadding(layoutDirection)),
                            bottom = categoryMargin.calculateBottomPadding(),
                        ),
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    Modifier
                        .weight(1f)
                        .padding(vertical = PreferenceCategoryDefaults.titleVerticalMargin(categoryTitleType))
                        .heightIn(min = PreferenceCategoryDefaults.titleMinHeight(categoryTitleType)),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    ProvideTextStyleContentColor(
                        PreferenceCategoryDefaults.titleTextStyle(categoryTitleType),
                        color = PreferenceCategoryDefaults.titleColor(titleType = categoryTitleType, hasTitleIcon = false),
                    ) {
                        Row { title() }
                    }
                }

                actions?.let {
                    CompositionLocalProvider(LocalContentColor provides COUITheme.colorScheme.primary) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            it()
                        }
                    }
                }
            }

            description?.let {
                Box(Modifier.padding(start = categoryStart, end = categoryStart, bottom = 8.dp)) {
                    ProvideTextStyleContentColor(
                        COUITheme.textStyles.bodyS,
                        COUITheme.colorScheme.labelSecondary,
                    ) {
                        it()
                    }
                }
            }

            Card(
                Modifier
                    .padding(horizontal = itemHorizontalPadding)
                    .padding(bottom = itemHorizontalPadding),
            ) {
                content()
            }
        }
    }

    @Composable
    inline fun SubGroup(
        content: () -> Unit,
    ) {
        Column(Modifier.padding(start = itemHorizontalPadding)) {
            content()
        }
    }

    /**
     * COUI 设置行. 有 [onClick] 时整行可点并使用 COUI 的按压反馈.
     */
    @Composable
    fun Item(
        headlineContent: @Composable () -> Unit,
        modifier: Modifier = Modifier,
        overlineContent: @Composable (() -> Unit)? = null,
        supportingContent: @Composable (() -> Unit)? = null,
        leadingContent: @Composable (() -> Unit)? = null,
        trailingContent: @Composable (() -> Unit)? = null,
        onClick: (() -> Unit)? = null,
        enabled: Boolean = true,
    ) {
        val colors = COUITheme.colorScheme
        val textStyles = COUITheme.textStyles
        val endActions: (@Composable RowScope.() -> Unit)? = if (trailingContent != null) {
            {
                ProvideTextStyleContentColor(textStyles.bodyM, colors.labelSecondary) {
                    trailingContent()
                }
            }
        } else {
            null
        }
        BasicComponent(
            modifier = modifier,
            startAction = leadingContent,
            endActions = endActions,
            onClick = onClick,
            enabled = enabled,
        ) {
            overlineContent?.let {
                ProvideTextStyleContentColor(textStyles.bodyS, colors.labelSecondary) { it() }
            }
            ProvideTextStyleContentColor(
                textStyles.headlineXS,
                if (enabled) colors.labelPrimary else colors.labelPrimary.copy(alpha = 0.3f),
            ) {
                headlineContent()
            }
            supportingContent?.let {
                ProvideTextStyleContentColor(
                    textStyles.bodyS,
                    if (enabled) colors.labelSecondary else colors.labelSecondary.copy(alpha = 0.3f),
                ) {
                    it()
                }
            }
        }
    }

    /**
     * 卡片内两行之间的分隔线, 与 COUI 卡片列表的分隔线一致: 从行的文字起点画到行的末端边距.
     */
    @SettingsDsl
    @Composable
    fun HorizontalDividerItem(
        modifier: Modifier = Modifier,
        color: Color = COUITheme.colorScheme.divider,
    ) {
        val margin = BasicComponentDefaults.InsideMargin
        val layoutDirection = LocalLayoutDirection.current
        HorizontalDivider(
            modifier
                .padding(
                    start = margin.calculateStartPadding(layoutDirection),
                    end = margin.calculateEndPadding(layoutDirection),
                )
                .fillMaxWidth(),
            color = color,
        )
    }
}

@DslMarker
annotation class SettingsDsl
