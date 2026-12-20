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
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class SubjectRecommendationFilterTest {
    private fun recommendation(
        name: String,
        subjectId: Long? = null,
        uri: String? = null,
        desc2: String = "",
    ) = AniSubjectRecommendation(
        subjectName = name,
        subjectNameCn = name,
        imageUrl = "https://example.com/$name.jpg",
        desc1 = "",
        desc2 = desc2,
        subjectId = subjectId,
        uri = uri,
    )

    @Test
    fun `subject without uri is kept`() {
        assertTrue(recommendation("subject", subjectId = 400602).isAniSubject)
    }

    @Test
    fun `ad with external uri is removed`() {
        assertFalse(recommendation("ad", uri = "https://example.com/landing", desc2 = "广告").isAniSubject)
    }

    @Test
    fun `ad with external uri is removed even if it has a subject id`() {
        assertFalse(recommendation("ad", subjectId = 1, uri = "https://example.com/landing").isAniSubject)
    }

    @Test
    fun `entry without positive subject id is removed`() {
        assertFalse(recommendation("no id").isAniSubject)
        assertFalse(recommendation("zero id", subjectId = 0).isAniSubject)
        assertFalse(recommendation("negative id", subjectId = -5).isAniSubject)
    }

    @Test
    fun `filter keeps subjects in order and drops ads`() {
        val list = listOf(
            recommendation("a", subjectId = 1),
            recommendation("ad", uri = "https://example.com/landing", desc2 = "广告"),
            recommendation("b", subjectId = 2),
            recommendation("external", subjectId = 3, uri = "https://example.com/other"),
            recommendation("c", subjectId = 4),
        )

        assertEquals(listOf("a", "b", "c"), list.filterAniSubjects().map { it.subjectName })
    }
}
