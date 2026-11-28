package com.myproject.vked2026.presentation.screens.app_details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.myproject.vked2026.domain.usecases.GetAppUseCase
import com.myproject.vked2026.domain.usecases.GetSimilarAppsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppUseCase: GetAppUseCase,
    private val getSimilarAppsUseCase: GetSimilarAppsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    private var loadingJob: Job? = null
    private var installJob: Job? = null

    init {
        getAppDetails()
    }

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppDetailsEvent.UnderDevelopment)
        }
    }

    fun collapseDescription() {
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(descriptionCollapsed = true)
            } else {
                currentState
            }
        }
    }

    fun getAppDetails() {
        loadingJob?.cancel()
        loadingJob = viewModelScope.launch {
            _state.value = AppDetailsState.Loading

            try {
                val similarApps = getSimilarAppsUseCase()
                getAppUseCase("fa2e31b8-1234-4cf7-9914-108a170a1b01").collect { appDetails ->
                    val currentState = _state.value
                    _state.value = AppDetailsState.Content(
                        appDetails = appDetails,
                        installState = InstallState.NotInstalled,
                        similarApps = similarApps,
                        descriptionCollapsed = (currentState as? AppDetailsState.Content)
                            ?.descriptionCollapsed ?: false,
                        showcaseApps = similarApps,
                        pageSizeCount = 3,
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _state.value = AppDetailsState.Error
                Log.e("AppDetailsViewModel", "Failed to load app details", e)
            }
        }
    }

    fun onInstallClick() {
        val current = _state.value
        if (current !is AppDetailsState.Content) return

        installJob?.cancel()
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                when (current.installState) {
                    InstallState.Installed -> {
                        // TODO delete
                        currentState.copy(installState = InstallState.NotInstalled)
                    }
                    is InstallState.Installing -> {
                        installJob?.cancel()
                        currentState.copy(installState = InstallState.NotInstalled)
                    }
                    InstallState.NotInstalled -> {
                        installJob = viewModelScope.launch {
                            emulateInstall()
                        }
                        currentState.copy(installState = InstallState.Installing(0))
                    }
                }
            } else {
                currentState
            }
        }
    }

    private suspend fun emulateInstall() {
        for (progress in 0..20) {
            delay(150.milliseconds)
            _state.update { currentState ->
                if (currentState is AppDetailsState.Content) {
                    currentState.copy(installState = InstallState.Installing(progress*5))
                } else {
                    currentState
                }
            }
        }
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(installState = InstallState.Installed)
            } else {
                currentState
            }
        }
    }
}
