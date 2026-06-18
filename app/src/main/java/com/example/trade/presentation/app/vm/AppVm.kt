package com.example.trade.presentation.app.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trade.presentation.design.theme.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppVm @Inject constructor(
) : ViewModel() {
    private val _state = MutableStateFlow(AppState())
    val state = _state.asStateFlow()

    init {
        onIntent(AppIntent.InitApp)
    }

    fun onIntent(intent: AppIntent) {
        when (intent) {
            AppIntent.InitApp -> initApp()
            AppIntent.ToggleTheme -> toggleTheme()
        }
    }

    private fun initApp() {
        fetchAppSetting()
    }

    private fun fetchAppSetting() {
        viewModelScope.launch {
            //fetching appSettings simulation
            delay(3000)
            _state.value = _state.value.copy(isAppReady = true, themeMode = ThemeMode.LIGHT)
        }
    }

    private fun toggleTheme() {
        val newTheme =
            if (_state.value.themeMode == ThemeMode.DARK)
                ThemeMode.LIGHT
            else ThemeMode.DARK

        _state.update {
            it.copy(themeMode = newTheme)
        }
    }
}