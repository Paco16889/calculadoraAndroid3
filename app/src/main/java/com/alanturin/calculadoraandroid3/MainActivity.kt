package com.alanturin.calculadoraandroid3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alanturin.calculadoraandroid3.ui.theme.CalculadoraAndroid3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraAndroid3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .padding(16.dp)
                    )  {
                        Row {
                            Button(
                                onClick = { /* acción */ },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("C")

                            }
                            Button(
                                onClick = {/*accion*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("<-")
                            }
                            Button(
                                onClick = {/*action*/} ,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("%")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("/")
                            }

                        }
                        Row {
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("7")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("8")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("9")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("*")
                            }

                        }
                        Row {
                            Button(
                                onClick = {/*acction*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("4")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("5")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("6")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("-")
                            }

                        }
                        Row {
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("1")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("2")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("3")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("+")
                            }


                        }
                        Row {
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(2f)
                            ) {
                                Text("0")
                            }
                            Button(
                                onClick = {/*action*/},
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(".")
                            }
                            Button(
                                onClick = {/**/},
                                modifier = Modifier.weight(2f)
                            ) {
                                Text("=")
                            }


                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraAndroid3Theme {
        Greeting("Android")
    }
}