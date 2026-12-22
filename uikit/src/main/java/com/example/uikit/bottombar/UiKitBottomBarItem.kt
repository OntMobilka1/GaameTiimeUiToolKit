package com.example.uikit.bottombar

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.UiKitTypography

@Composable
fun UiKitBottomBarItem(
    modifier: Modifier = Modifier,
    imgRes: Int,
    title: String,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(imgRes),
            contentDescription = null,
            tint = Color.White
        )
        Spacer(Modifier.height(5.dp))
        Text(
            text = title,
            fontSize = 10.sp,
            color = Color.White,
            fontFamily = UiKitTypography.poppinsReg
        )
    }
}