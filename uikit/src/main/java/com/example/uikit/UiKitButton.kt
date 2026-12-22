package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//
//@Composable
//@Preview(showBackground = true)
//private fun papsapsap() {
//    UiKitButton(
//        onClick = {},
//        text = "Let’s Combat!"
//    )
//}

@Composable
fun UiKitButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = UiKitColors.redMainFA5075,
            contentColor = Color.White
        ),
        modifier = Modifier.size(224.dp, 58.dp)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontFamily = UiKitTypography.poppinsBold,
        )
    }
}