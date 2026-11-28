package com.myproject.vked2026.presentation.screens.app_details

import androidx.compose.runtime.Immutable
import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.models.SimilarApp

@Immutable
sealed interface AppDetailsState {
    data object Error : AppDetailsState
    data object Loading : AppDetailsState
    data class Content(
        val appDetails: AppDetails,
        val installState: InstallState,
        val similarApps: List<SimilarApp>,
        val descriptionCollapsed: Boolean,
        val showcaseApps: List<SimilarApp>,
        val pageSizeCount: Int
    ) : AppDetailsState
}