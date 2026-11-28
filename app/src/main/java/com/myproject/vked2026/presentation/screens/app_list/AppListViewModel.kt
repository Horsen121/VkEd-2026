package com.myproject.vked2026.presentation.screens.app_list

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.usecases.GetAppDetailsUseCase
import com.myproject.vked2026.domain.usecases.LoadRatingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppListViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val loadRatingsUseCase: LoadRatingsUseCase
): ViewModel() {

    private val _appItems = MutableStateFlow<List<AppDetails>>( emptyList())
    val appItems: StateFlow<List<AppDetails>> = _appItems.asStateFlow()

    private val _appRatings = MutableStateFlow<Map<String, Float>>( emptyMap())
    val appRatings: StateFlow<Map<String, Float>> = _appRatings.asStateFlow()

    init {
        loadAppItems().invokeOnCompletion {
            loadRatings()
        }
    }

    private fun loadAppItems() =
        viewModelScope.launch {
            val list = getAppDetailsUseCase().first()
            _appItems.value = list
        }

    private fun loadRatings() =
        viewModelScope.launch {
            val ids = _appItems.value.map { app -> app.id }
            _appRatings.value = loadRatingsUseCase(ids)
        }
}