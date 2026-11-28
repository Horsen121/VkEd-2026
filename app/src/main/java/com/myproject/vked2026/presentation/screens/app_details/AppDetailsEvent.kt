package com.myproject.vked2026.presentation.screens.app_details

sealed interface AppDetailsEvent {
    data object UnderDevelopment : AppDetailsEvent
}