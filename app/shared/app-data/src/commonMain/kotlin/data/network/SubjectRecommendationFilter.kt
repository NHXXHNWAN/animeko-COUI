/*
 * Copyright (C) 2024-2025 OpenAni and contributors.
 *
 * 此源代码的使用受 GNU AFFERO GENERAL PUBLIC LICENSE version 3 许可证的约束, 可以在以下链接找到该许可证.
 * Use of this source code is governed by the GNU AGPLv3 license, which can be found at the following link.
 *
 * https://github.com/open-ani/ani/blob/main/LICENSE
 */

package me.him188.ani.app.data.network

import me.him188.ani.client.models.AniSubjectRecommendation

/**
 * 服务端推荐列表里的条目是否为站内番剧.
 *
 * 番剧条目带正的 [AniSubjectRecommendation.subjectId] 且没有 [AniSubjectRecommendation.uri].
 * 带外部 `uri` 的条目是广告或外链, 没有有效 `subjectId` 的条目无法打开, 两者都不是番剧.
 */
val AniSubjectRecommendation.isAniSubject: Boolean
    get() = uri == null && (subjectId ?: 0L) > 0L

/**
 * 只保留站内番剧条目, 去掉服务端下发的广告和外链. 所有使用服务端推荐的地方都经过这里.
 */
fun List<AniSubjectRecommendation>.filterAniSubjects(): List<AniSubjectRecommendation> =
    filter { it.isAniSubject }
