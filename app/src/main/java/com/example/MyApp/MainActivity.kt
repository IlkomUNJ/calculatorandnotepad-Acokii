package com.example.MyApp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.MyApp.composables.CalculatorDisplay
import com.example.MyApp.composables.CalculatorGrid
import com.example.MyApp.theme.CalculatorTheme
import com.example.MyApp.theme.DeepSpace
import com.example.MyApp.viewmodel.CalculatorViewModel
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.MyApp.composables.NotepadDisplay

// ... (imports)

class MainActivity : ComponentActivity() {

//    private val viewModel by viewModels<CalculatorViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyAppNav()
        }
    }
}

@Composable
fun MyAppNav() {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text(
                    text = "My Super App",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    modifier = Modifier.padding(bottom = 100.dp)
                )

                val buttonItems = listOf(
                    "calculator" to Icons.Default.Star,
                    "notepad" to Icons.Default.Create,
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(buttonItems.size) { index ->
                        val (route, icon) = buttonItems[index]
                        val buttonText = route.replaceFirstChar { it.titlecase() }

                        ElevatedButton(
                            onClick = {navController.navigate(route)},
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(10F)
                                .fillMaxHeight()
                        ) {
                            Column (
                                horizontalAlignment = Alignment.CenterHorizontally
                            ){
                                Icon(
                                    imageVector = icon,
                                    contentDescription = "Go to $buttonText"
                                )
                                Text(buttonText)
                            }
                        }
                    }
                }
            }
        }

        composable(route = "calculator") {
            val calcViewModel: CalculatorViewModel = viewModel()

            CalculatorTheme {
                val state by calcViewModel.state.collectAsState()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(DeepSpace)
                ) {
                    CalculatorDisplay(
                        displayText = state.displayValue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        navController = navController
                    )
                    CalculatorGrid(
                        onAction = calcViewModel::onAction,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(2f)
                    )
                }
            }
        }

        composable ("notepad") {
            NotepadDisplay(
                modifier = Modifier.fillMaxSize(),
                navController = navController
            )
        }
    }
}
