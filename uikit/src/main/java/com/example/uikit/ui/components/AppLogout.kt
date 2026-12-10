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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.ui.theme.Caption2Bold
import com.example.uikit.ui.theme.PinkGradient
import com.example.uikit.ui.theme.PoppinsFontFamily
import com.example.uikit.utils.AppLogger
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.ui.theme.Pink
import com.example.uikit.ui.theme.Title3Medium

/**
 * Универсальный компонент кнопки выхода из библиотеки UIKit.
 *
 * Дата создания: 07-12-2026
 * Автор создания: Участник №67
 */

@Preview(showBackground = true)
@Composable
fun PRAppLogout(){
    Logout(
        onLogoutClick = {}
    )
}

@Composable
fun Logout(
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .size(89.dp, 24.dp)
            .clickable{
                AppLogger.info(
                    "AppBottomBar",
                    "Нажатие",
                    "Нажитие на 'Logout'"
                )
                onLogoutClick()
            },
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 143.dp).then(modifier),
            verticalAlignment = Alignment.CenterVertically
        ){


            Icon(
                painter = painterResource(R.drawable.logout_icon),
                contentDescription = null,
                tint = Pink,
                modifier = Modifier.size(width =  18.dp, height = 18.dp)
            )

            Spacer(modifier = Modifier.width(18.dp))

            Text("Logout",
                style = Title3Medium,
            )

        }
    }

}