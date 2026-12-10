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
import com.example.uikit.ui.theme.CaptionBold
import com.example.uikit.ui.theme.CaptionSemiBold
import com.example.uikit.ui.theme.PinkGradient
import com.example.uikit.ui.theme.PoppinsFontFamily
import com.example.uikit.utils.AppLogger

/**
 * Универсальный компонент кнопки из библиотеки UIKit.
 *
 * Дата создания: 07-12-2026
 * Автор создания: Участник №67
 */

@Preview(showBackground = true)
@Composable
fun PRAppButton(){
    AppButton(
        "Let's Combat!",
        onClick = {}
    )
}


@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backgroundBrush: Brush = PinkGradient
    ){
    Box(
        modifier = Modifier
            .size(210.dp, 58.dp)
            .then(modifier)
            .clip(RoundedCornerShape(100))
            .clickable {
                AppLogger.info(
                    "AppButton",
                    "Нажатие",
                    "Нажитие на '$text'"
                )
                onClick()
            }
            .background(brush = backgroundBrush),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = text,
            color = Color.White,
            style = CaptionBold
        )
    }
}

