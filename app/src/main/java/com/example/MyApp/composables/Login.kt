package com.example.MyApp.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun Login(){
    var username by remember ({ mutableStateOf("") })
    var password by remember ({ mutableStateOf("") })

    Column {
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("username") }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("password") },
            visualTransformation = PasswordVisualTransformation()
        )
        ElevatedButton(onClick = {}) {
            Text("submit")
        }
    }
}

@Composable
fun LoginwithPhone(){
    var username by remember ({ mutableStateOf("") })
    var password by remember ({ mutableStateOf("") })
    var phone by remember ({ mutableStateOf("") })


    Column {
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("username") }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("password") },
            visualTransformation = PasswordVisualTransformation()
        )
        OutlinedTextField(
            value = phone,
            onValueChange = { numbers ->
                if (numbers.all { it.isDigit() && numbers.length <= 12 })
                    phone = numbers

            },
            label = { Text("phone") },
        )
        ElevatedButton(onClick = {}) {
            Text("submit")
        }
    }
}


@Preview
@Composable
fun LoginPreview(){
    Login()
}

@Preview
@Composable
fun LoginwithPhonePreview(){
    LoginwithPhone()
}