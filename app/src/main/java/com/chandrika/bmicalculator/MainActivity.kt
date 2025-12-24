package com.chandrika.bmicalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BMIApp()
        }
    }
}

@Composable
fun BMIApp() {

    val context = LocalContext.current

    var page by remember { mutableStateOf(1) }

    var gender by remember { mutableStateOf("Male") }
    var height by remember { mutableStateOf("") } // cm
    var weight by remember { mutableStateOf("") } // kg

    var bmi by remember { mutableStateOf(0f) }
    var category by remember { mutableStateOf("") }
    var tip by remember { mutableStateOf("") }

    if (page == 1) {

        // ---------- PAGE 1 ----------
        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.bg_img),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    "BMI Calculator",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(28.dp))

                Row {
                    listOf("Male", "Female", "Other").forEach {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(end = 10.dp)
                        ) {
                            RadioButton(
                                selected = gender == it,
                                onClick = { gender = it }
                            )
                            Text(it, fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Height (cm)", fontWeight = FontWeight.Bold) }
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Weight (kg)", fontWeight = FontWeight.Bold) }
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(onClick = {

                    val hCm = height.toFloatOrNull()
                    val wKg = weight.toFloatOrNull()

                    if (hCm == null || wKg == null || hCm <= 0 || wKg <= 0) {
                        Toast.makeText(
                            context,
                            "Invalid height or weight",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }

                    val hMeter = hCm / 100
                    bmi = wKg / (hMeter * hMeter)

                    category = if (bmi < 18.5f) {
                        "Underweight"
                    } else if (bmi <= 24.9f) {
                        "Normal weight"
                    } else if (bmi <= 29.9f) {
                        "Overweight"
                    } else {
                        "Obese"
                    }

                    val normalWeight = 24.9f * hMeter * hMeter
                    val diff = wKg - normalWeight

                    tip = when (category) {
                        "Underweight" -> "Gain ${"%.1f".format(-diff)} kg to reach normal weight"
                        "Normal weight" -> "You are healthy 👍 Maintain your lifestyle"
                        "Overweight" -> "Lose ${"%.1f".format(diff)} kg to reach normal weight"
                        "Obese" -> "You are obese, lose ${"%.1f".format(diff)} kg to be normal"
                        else -> ""
                    }

                    page = 2
                }) {
                    Text("BMI", fontWeight = FontWeight.Bold)
                }
            }
        }

    } else {

        // ---------- PAGE 2 (BACKGROUND IMAGE bgm_2) ----------
        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(id = R.drawable.bgm_2),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text("BMI Result", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(20.dp))

                Text("Gender: $gender", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))

                Text("BMI: ${"%.2f".format(bmi)}", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))

                Text("Category: $category", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(10.dp))

                Text(tip, fontSize = 18.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(30.dp))

                Button(onClick = { page = 1 }) {
                    Text("Back", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
