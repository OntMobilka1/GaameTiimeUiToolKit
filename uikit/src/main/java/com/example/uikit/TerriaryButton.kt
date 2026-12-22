package com.example.uikit

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//
//@Composable
//@Preview(showBackground = true)
//private fun adspadsppdsa() {
//    TerriaryButton(
//        onClick = {},
//        imgRes = R.drawable.dropdown,
//        title = "Log Out"
//    )
//}


@Composable
fun TerriaryButton(
    onClick: () -> Unit,
    imgRes: Int,
    title: String
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        )
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(imgRes), contentDescription = null
            )
            Spacer(Modifier.width(18.dp))
            Text(
                text = title,
                fontFamily = UiKitTypography.poppinsReg,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}