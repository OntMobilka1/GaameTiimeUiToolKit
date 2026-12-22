package com.example.uikit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//@Preview(showBackground = true)
//@Composable
//private fun preprpe() {
//    UiKitCard(
//        title = "Schedule",
//        description = "Easily schedule event/games then find like minded players for battle. You up for it?",
//        imgRes = R.drawable.e0eede2c998db45f76c40f1c4cc113d1f64011e0
//    )
//}


@Composable
fun UiKitCard(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    imgRes: Int,
    imgWidth: Int = 120,
    imgHeight: Int = 100
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(169.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(brush = UiKitColors.redGradient, shape = RoundedCornerShape(10.dp))
            .padding(horizontal = 24.dp, vertical = 30.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,

        ) {
            Column(modifier = Modifier.fillMaxHeight().weight(0.6f), horizontalAlignment = Alignment.Start) {
                Text(
                    text = title,
                    fontFamily = FontFamily(Font(R.font.public_sans_var)),
                    fontSize = 12.sp,
                    fontWeight = FontWeight(700),
                    color = Color.White
                )
                Spacer(Modifier.height(14.dp))
                Text(
                    text = description,
                    fontSize = 10.sp,
                    color = Color.White,
                    fontFamily = FontFamily(Font(R.font.public_sans_var)),
                    fontWeight = FontWeight(400),
                    overflow = TextOverflow.Ellipsis
                )
                Image(
                    painter = painterResource(R.drawable.forward_arrow),
                    contentDescription = null,
                    modifier = Modifier.weight(1f)
                )
            }

            Image(
                painter = painterResource(imgRes),
                contentDescription = null,
                modifier = Modifier
                    .size(imgWidth.dp, imgHeight.dp)
//                    .weight(1f)
            )
        }
    }
}