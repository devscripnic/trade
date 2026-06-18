package com.example.trade.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.trade.presentation.app.vm.AppVm
import com.example.trade.presentation.locals.LocalAppVm

@Composable
fun AppContextProvider(
    vm: AppVm,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalAppVm provides vm
    ) {
        content()
    }
}