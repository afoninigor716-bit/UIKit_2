package com.example.uikit.ui.components

import android.R.attr.maxWidth
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.ui.theme.PoppinsFontFamily
import com.example.uikit.utils.AppLogger
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import com.example.uikit.ui.theme.BottomBarText

/**
 * Универсальный компонент BottomBar из библиотеки UIKit.
 *
 * Дата создания: 07-12-2026
 * Автор создания: Участник №00
 */

//СОЗДАТЬ ОТДЕЛЬНУЮ ПРИВАТНУЮ ФУНКЦИЮ ДЛЯ ЭЛЕМЕНТОВ BOTTOMBAR

@Preview(showBackground = true)
@Composable
fun PRAppBottomBar() {
    AppBottomBar(
        onStatisticsClick = {},
        onDiscoverClick = {},
        onScheduleClick = {},
        onChatClick = {},
        onProfileClick = {}
    )
}


@Composable
fun AppBottomBar(
    onStatisticsClick: () -> Unit,
    onDiscoverClick: () -> Unit,
    onScheduleClick: () -> Unit,
    onChatClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(114.dp)
    ) {

        Image(
            painter = painterResource(R.drawable.task_bar),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            contentScale = ContentScale.FillWidth
        )


        Row(

            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier.size(82.dp), contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.base_ellipse),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize()
                )

                Icon(
                    painter = painterResource(R.drawable.schedule),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp, 29.dp)

                )
            }

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 21.dp)
                .padding(top = 45.dp),
            horizontalArrangement = Arrangement.SpaceBetween,

            ) {
            BottomBarElement(
                R.drawable.statistics_icon,
                "Statistics",
                route = {}
            )

            BottomBarElement(
                R.drawable.location_pin,
                "Discover",
                route = {}
            )

            Spacer(modifier = Modifier.width(64.dp))

            BottomBarElement(
                R.drawable.chat,
                "Chat",
                route = {}
            )

            BottomBarElement(
                R.drawable.profile,
                "Profile",
                route = {}
            )


        }


    }
}


@Composable
fun BottomBarElement(
    icon: Int,
    description: String,
    route: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = Modifier.fillMaxHeight().clickable{route()},
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = Color.White
        )
        Text(
            description,
            style = BottomBarText,
            color = Color.White
        )
    }
}
