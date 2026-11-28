package com.myproject.vked2026.presentation.screens.app_details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.myproject.vked2026.domain.models.SimilarApp
import com.myproject.vked2026.ui.components.SimilarElement


@Composable
fun Showcase(
    pageSizeCount: Int,
    appItems: List<SimilarApp>,
    onShowcaseAppClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = remember { PagerState { 3 } }
    HorizontalPager(
        state = pagerState,
        modifier = modifier
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        ) {
            if (appItems.isNotEmpty()) {
                for (i in (pagerState.currentPage * pageSizeCount)..<(pagerState.currentPage * pageSizeCount + pageSizeCount))
                    SimilarElement(appItems[i]) { onShowcaseAppClick(appItems[i].id) }
            }
        }
    }
}