package com.example.MyApp.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.composables.icons.lucide.AArrowDown
import com.composables.icons.lucide.AArrowUp
import com.composables.icons.lucide.ArrowLeft
import com.composables.icons.lucide.Bold
import com.composables.icons.lucide.Italic
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Type
import com.example.MyApp.viewmodel.NotepadModelView
import kotlin.math.sin

@Composable
fun NotepadDisplay(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    val viewModel = NotepadModelView()
    var text by remember { mutableStateOf("") }

    Surface(modifier = Modifier
        .fillMaxSize()
        .padding(top = 30.dp)) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Lucide.ArrowLeft,
                    contentDescription = "Back to Home"
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp)
            ) {
                IconButton(onClick = { viewModel.fontSizeUp() }) {
                    Icon(
                        imageVector = Lucide.AArrowUp,
                        contentDescription = "Increase font size"
                    )
                }
                IconButton(onClick = { viewModel.fontSizeDown() }) {
                    Icon(
                        imageVector = Lucide.AArrowDown,
                        contentDescription = "Decrease font size"
                    )
                }
                IconButton(onClick = { viewModel.changeItalic() }) {
                    Icon(
                        imageVector = Lucide.Italic,
                        contentDescription = "Make the text italic",
                    )
                }
                IconButton(
                    onClick = { viewModel.changeBold() }
                ) {
                    Icon(
                        imageVector = Lucide.Bold,
                        contentDescription = "Make the text Bold"
                    )
                }
                IconButton(
                    onClick = { viewModel.changeNormal() }
                ) {
                    Icon(
                        imageVector = Lucide.Type,
                        contentDescription = "Change to normal text",
                    )
                }
            }
            SelectionContainer(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            ) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { newText ->
                        text = newText
                    },
                    label = { Text("Notepad") },
                    textStyle = TextStyle(
                        fontWeight = if (viewModel.bold) FontWeight.Bold else FontWeight.Normal,
                        fontStyle = if (viewModel.italic) FontStyle.Italic else FontStyle.Normal,
                        fontSize = viewModel.fontSize.sp
                    ),
                    singleLine = false
                )
            }
        }
    }
}

@Preview
@Composable
fun NotepadDisplayPreview() {
    NotepadDisplay(
        modifier = Modifier.padding(16.dp),
        navController = rememberNavController()
    )
}