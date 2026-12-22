package com.example.uikit

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//
//@Composable
//@Preview(showBackground = true)
//private fun aadafds() {
//    UiKitSelect(
//        title = "FROM",
//        description = "MON 8 Jan",
//        onClick = {}
//    )
//}

@Composable
fun UiKitSelect(
    modifier: Modifier = Modifier,
    title: String = "",
    description: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {
        if (title.isNotBlank()) {
            Text(
                text = title,
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 8.sp,
                color = UiKitColors.redMainFA5075
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable(onClick = onClick)) {
            Text(
                text = description,
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 12.sp,
            )
            Spacer(Modifier.width(16.dp))
            Image(
                painter = painterResource(R.drawable.dropdown),
                contentDescription = null
            )
        }
    }
}