package com.example.uikit.bottombar

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.R
import com.example.uikit.common.UiKitLogger

/**
 * Функция вызова элемента нижней панели
 *
 * Дата созздания: 22.12.2026
 *
 * Автор: Участник №1
 */

@Composable
fun UiKitBottomBar(
    modifier: Modifier = Modifier,
    onStatisticClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
    onScheduleClick: () -> Unit
) {

    UiKitLogger("BottomBar called")

    Box(modifier = modifier.fillMaxWidth().height(110.dp)) {
        Image(
            painter = painterResource(R.drawable.bottombarbackground),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
            UiKitBottomFab(
                onClick = onScheduleClick
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 45.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            UiKitBottomBarItem(
                imgRes = R.drawable.statistics_icon,
                title = "Statistics",
                onClick = onStatisticClick
            )
            UiKitBottomBarItem(
                imgRes = R.drawable.location_pin,
                title = "Discover",
                onClick = onDiscoverClick
            )
            Spacer(Modifier.width(60.dp))
            UiKitBottomBarItem(
                imgRes = R.drawable.chat,
                title = "Chat",
                onClick = onChatClick
            )
            UiKitBottomBarItem(
                imgRes = R.drawable.profile,
                title = "Profile",
                onClick = onProfileClick
            )

        }
    }
}