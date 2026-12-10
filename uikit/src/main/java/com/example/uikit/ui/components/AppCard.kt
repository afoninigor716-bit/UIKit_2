package com.example.uikit.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.ui.theme.Caption2Bold
import com.example.uikit.ui.theme.PinkGradient
import com.example.uikit.ui.theme.PoppinsFontFamily
import com.example.uikit.utils.AppLogger

/**
 * Универсальный компонент карточки из библиотеки UIKit.
 *
 * Дата создания: 07-12-2026
 * Автор создания: Участник №67
 */

@Preview(showBackground = true)
@Composable
fun PRAppCard(){
    AppCard(
        "Schedule",
        "Easily schedule event/games\n" +
                "then find like minded players for battle. You up for it?",
        R.drawable.image_5,
        route = {}
    )
}

@Composable
fun AppCard(
    header: String,
    description: String,
    image: Int,
    route: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = Modifier
            .then(modifier)
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
            .size(width = 315.dp, height = 169.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(
                brush = PinkGradient
            )
            .clickable {
                AppLogger.info(
                    "AppBottomBar",
                    "Нажатие",
                    "Нажитие на '$header'"
                )
                route() }
    ){
        Column(
            modifier = Modifier.padding(top = 30.dp, start = 24.dp, end = 126.dp)
        ) {
            Text(header,
                style = Caption2Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(description,
                fontSize = 10.sp,
                lineHeight = 15.sp,
                fontFamily = PoppinsFontFamily,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(33.dp))

            Icon(
                painter = painterResource(R.drawable.forward_arrow),
                contentDescription = null,
                tint = Color.White

            )


        }
        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier =  Modifier
                .padding(top = 43.dp, end = 22.dp)
                .size(width = 112.dp, height = 107.dp)
                .align(Alignment.CenterEnd)

        )


    }

}