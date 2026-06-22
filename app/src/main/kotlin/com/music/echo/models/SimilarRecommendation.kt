

package com.sonara.music.models

import com.music.innertube.models.YTItem
import com.sonara.music.db.entities.LocalItem

data class SimilarRecommendation(
    val title: LocalItem,
    val items: List<YTItem>,
)
