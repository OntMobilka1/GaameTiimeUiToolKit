package com.example.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.common.UiKitLogger

/**
 * Функция вызова элемента юай таймера
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

@Composable
fun UiKitTimer(
    modifier: Modifier = Modifier,
    minutes: String,
    secundes: String
) {
    UiKitLogger("Timer called")

    Box(
        modifier = modifier
            .size(265.dp, 100.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(brush = UiKitColors.redGradient, shape = RoundedCornerShape(10.dp))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(7.dp))
            Text(
                text = "Timer",
                fontSize = 12.sp,
                fontFamily = UiKitTypography.poppinsReg,
                color = Color.White
            )
            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = minutes,
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 30.sp,
                    color = Color.White
                )
                Text(
                    text = ":",
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 30.sp,
                    color = Color.White
                )
                Text(
                    text = secundes,
                    fontFamily = UiKitTypography.poppinsBold,
                    fontSize = 30.sp,
                    color = Color.White
                )
            }
        }
    }
}