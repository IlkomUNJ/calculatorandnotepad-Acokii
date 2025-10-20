package com.example.MyApp.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun CalculatorDisplay(
    displayText: String,
    modifier: Modifier = Modifier,
    navController: NavController
) {
    Box (
        modifier = Modifier
            .fillMaxWidth()
            .height(277.dp)
            .padding(10.dp),

        contentAlignment = Alignment.BottomEnd
//
    ) {
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.TopStart)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back to Home",
                tint = Color.White
            )
        }
        BasicText(
            text = displayText,
            style = TextStyle(
                color = Color.White,
                textAlign = TextAlign.End
            ),
            autoSize = TextAutoSize.StepBased(
                minFontSize = 37.sp,
                maxFontSize = 73.sp,
                stepSize = 3.sp,
            ),
            maxLines = 3,
            softWrap = true,

        )
    }
}

//@Composable
//@Preview
//fun CalculatorDisplayPreview() {
//    CalculatorDisplay(displayText = "123")
//}