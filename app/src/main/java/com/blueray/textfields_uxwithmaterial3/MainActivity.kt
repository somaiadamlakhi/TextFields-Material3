package com.blueray.textfields_uxwithmaterial3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.blueray.textfields_uxwithmaterial3.ui.theme.TextFieldsUXWithMaterial3Theme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TextFieldsUXWithMaterial3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        var filledText by remember { mutableStateOf("") }
                        TextField(
                            value = filledText, onValueChange = {
                                filledText = it
                            }, textStyle = LocalTextStyle.current.copy(
                                textAlign = TextAlign.Right
                            ), label = {
                                Text("Enter your weight")
                            },
                            placeholder = {
                                Text("Weight")
                            },
                            leadingIcon = {
                                //we can use any image that fit (width should be 26 dp)
                                Icon(imageVector = Icons.Outlined.MonitorWeight, "weight")

                            },
                            trailingIcon = {
                                //we can use any image that fit (width should be 26 dp)
                                Icon(imageVector = Icons.Outlined.Person, "weight")

                            },
                            suffix = { Text("KG") },
                            supportingText = {
                                Text("*Required")
                            },
                            isError = false,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = {
                                    println("Hello Sumaia ! ")
                                }
                            )

                        )

                        Spacer(modifier = Modifier.height(16.dp))


                        var outlinedText by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = outlinedText, onValueChange = {
                                outlinedText = it
                            }, textStyle = LocalTextStyle.current.copy(
                                textAlign = TextAlign.Right
                            ), label = {
                                Text("Enter your weight")
                            },
                            placeholder = {
                                Text("Weight")
                            },
                            leadingIcon = {
                                //we can use any image that fit (width should be 26 dp)
                                Icon(imageVector = Icons.Outlined.MonitorWeight, "weight")

                            },
                            trailingIcon = {
                                //we can use any image that fit (width should be 26 dp)
                                Icon(imageVector = Icons.Outlined.Person, "weight")

                            },
                            suffix = { Text("KG") },
                            supportingText = {
                                Text("*Required")
                            },
                            isError = false,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = {
                                    println("Hello Sumaia ! ")
                                }
                            )

                        )

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }
}

