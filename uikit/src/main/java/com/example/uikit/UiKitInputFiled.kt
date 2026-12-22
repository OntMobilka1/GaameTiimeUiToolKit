package com.example.uikit

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.uikit.common.UiKitLogger

/**
 * Функция вызова элемента юай поля ввода
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

@Composable
fun UiKitInputField(
    modifier: Modifier = Modifier,
    textFieldState: String,
    textFiledOnValueChange: (String) -> Unit,
    placeholderText: String,
) {

    UiKitLogger(
        message = "Input Field called"
    )

    TextField(
        value = textFieldState,
        onValueChange = textFiledOnValueChange,
        placeholder = {
            Text(
                text = placeholderText,
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 12.sp
            )
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = UiKitColors.redMainFA5075,
            unfocusedIndicatorColor = UiKitColors.redMainFA5075,
        ),
        modifier = modifier.fillMaxWidth(),
    )
}