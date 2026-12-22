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
//
//@Composable
//@Preview(showBackground = true)
//private fun prevasss() {
//    UiKitInputField(
//        textFieldState = "State",
//        textFiledOnValueChange = {},
//        placeholderText = "State"
//    )
//}


@Composable
fun UiKitInputField(
    modifier: Modifier = Modifier,
    textFieldState: String,
    textFiledOnValueChange: (String) -> Unit,
    placeholderText: String,
) {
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
            focusedIndicatorColor = UiKitColors.redMainFA5075
        ),
        modifier = modifier.fillMaxWidth(),
    )
}