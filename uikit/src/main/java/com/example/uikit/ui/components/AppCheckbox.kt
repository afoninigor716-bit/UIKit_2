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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.example.uikit.ui.theme.GradientEnd
import com.example.uikit.ui.theme.White

/**
 * Универсальный компонент Checkbox из библиотеки UIKit.
 *
 * Дата создания: 07-12-2026
 * Автор создания: Участник №67
 */

@Preview(showBackground = true)
@Composable
fun PRAppCheckBox(){
    AppCheckbox(
        true,
        onCheckedChange = {}
    )
}

@Composable
fun AppCheckbox(

    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier

){

    Checkbox(
        checked = checked,
        onCheckedChange = { newValue ->
            AppLogger.info(
                tag = "UIKitCheckbox",
                event = "Переключение",
                details = "Состояние чекбокса изменено на $newValue"
            )
            onCheckedChange(newValue)
        },
        modifier = modifier,
        colors = CheckboxDefaults.colors(
            checkedColor = GradientEnd,
            checkmarkColor = White,
            uncheckedColor = GradientEnd
        ),

        )
}