package com.myproject.vked2026.presentation.screens.app_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.vked2026.domain.models.AppDetails
import com.myproject.vked2026.domain.usecases.GetAppDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppListViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase
): ViewModel() {

    private val _appItems = MutableStateFlow<List<AppDetails>>( emptyList())
    val appItems: StateFlow<List<AppDetails>> = _appItems.asStateFlow()

    init {
        loadAppItems()
    }

    private fun loadAppItems() {
        viewModelScope.launch {
            val list = getAppDetailsUseCase().first()
            _appItems.value = list
        }
    }
}