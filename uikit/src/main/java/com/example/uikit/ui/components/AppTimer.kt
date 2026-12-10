package com.example.uikit.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.uikit.ui.theme.BigTittle
import com.example.uikit.ui.theme.Caption2Regular
import com.example.uikit.ui.theme.CaptionBold
import com.example.uikit.ui.theme.PinkGradient
import com.example.uikit.utils.AppLogger

@Preview(showBackground = true)
@Composable
fun PRAppTimer(){
    AppTimer()
}

@Composable
fun AppTimer(
    modifier: Modifier = Modifier
){
    Box(
        modifier = Modifier
            .size(295.dp, 100.dp)
            .then(modifier)
            .clip(RoundedCornerShape(10))
            .background(brush = PinkGradient),
        contentAlignment = Alignment.Center
    ){
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Timer",
                color = Color.White,
                style = Caption2Regular
            )

            Spacer(modifier.height(14.dp))

            Text(
                text = "00:00",
                color = Color.White,
                style = BigTittle
            )
        }

    }
}