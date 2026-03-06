package com.example.basculauniversal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BasculaApp()
        }
    }
}

@Composable
fun BasculaApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "inicio") {
        composable("inicio") {
            PantallaInicio(navController)
        }
        composable(
            "resultado/{peso}/{planeta}",
            arguments = listOf(
                navArgument("peso") { type = NavType.FloatType },
                navArgument("planeta") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val peso = backStackEntry.arguments?.getFloat("peso") ?: 0f
            val planeta = backStackEntry.arguments?.getString("planeta") ?: "Tierra"
            PantallaResultado(peso.toDouble(), planeta, navController)
        }
    }
}

@Composable
fun PantallaInicio(navController: NavController) {
    var peso by remember { mutableStateOf("60") }
    var planetaSeleccionado by remember { mutableStateOf("Jupiter") }
    val planetas = listOf(
        "Mercurio", "Venus", "Tierra", "Marte",
        "Jupiter", "Saturno", "Urano", "Neptuno"
    )
    var expanded by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo y título
            Card(
                modifier = Modifier.size(140.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.logop),
                        contentDescription = "Logo",
                        modifier = Modifier.size(100.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Báscula universal",
                fontSize = 28.sp,
                color = Color(0xFF1693A5),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Campo de peso
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Ingrese su peso",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = peso,
                        onValueChange = { peso = it },
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color(0xFF1693A5),
                            unfocusedIndicatorColor = Color.LightGray
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    Text(
                        text = "kg",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Selector de planeta
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Planeta :",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { expanded = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFE0E0E0),
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = planetaSeleccionado,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            planetas.forEach { planeta ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            planeta,
                                            fontSize = 18.sp
                                        )
                                    },
                                    onClick = {
                                        planetaSeleccionado = planeta
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = {
                    val pesoNumero = peso.toFloatOrNull() ?: 0f
                    navController.navigate("resultado/$pesoNumero/$planetaSeleccionado")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1693A5)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    "Convertir",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PantallaResultado(
    peso: Double,
    planeta: String,
    navController: NavController
) {
    val resultado = calcularPeso(peso, planeta)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Báscula universal",
                fontSize = 28.sp,
                color = Color(0xFF1693A5),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(30.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(30.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Card(
                        modifier = Modifier.size(180.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = obtenerImagenPlaneta(planeta)),
                                contentDescription = planeta,
                                modifier = Modifier.size(150.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Su peso en $planeta es de:",
                        fontSize = 18.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${resultado.toInt()} kg",
                        fontSize = 48.sp,
                        color = Color(0xFF1693A5),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Botón Inicio
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1693A5)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    "Inicio",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

fun calcularPeso(pesoTierra: Double, planeta: String): Double {
    val gravedad = when (planeta) {
        "Mercurio" -> 0.38
        "Venus" -> 0.91
        "Tierra" -> 1.0
        "Marte" -> 0.38
        "Jupiter" -> 2.53
        "Saturno" -> 1.07
        "Urano" -> 0.89
        "Neptuno" -> 1.14
        else -> 1.0
    }
    return pesoTierra * gravedad
}

fun obtenerImagenPlaneta(planeta: String): Int {
    return when (planeta) {
        "Mercurio" -> R.drawable.mercurio
        "Venus" -> R.drawable.venus
        "Tierra" -> R.drawable.tierra
        "Marte" -> R.drawable.marte
        "Jupiter" -> R.drawable.jupiter
        "Saturno" -> R.drawable.saturno
        "Urano" -> R.drawable.urano
        "Neptuno" -> R.drawable.neptuno
        else -> R.drawable.tierra
    }
}