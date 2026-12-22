package com.example.uikit.common

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect

/**
 * Функция вызова зписи лога для элементов юай
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

@Composable
fun UiKitLogger(
    message: String
) {
    SideEffect {
        Log.i("UiKit", message)
    }
}