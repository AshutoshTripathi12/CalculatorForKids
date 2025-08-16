package com.example.generatedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.generatedapp.ui.theme.GeneratedAppTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeneratedAppTheme {
                KidCalcApp()
            }
        }
    }
}

@Composable
fun KidCalcApp() {
    var calculation by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var soundEnabled by remember { mutableStateOf(true) } // Add sound effects toggle

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.LightGray),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "$calculation = $result",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        NumberPad(onButtonPressed = { button ->
            calculation += button
        })
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            try {
                result = calculate(calculation).toString()
            } catch (e: ArithmeticException) {
                result = "Oops!"
            }
        }) {
            Text("=")
        }
        //Settings
        SettingsSection(soundEnabled, {soundEnabled = it})
    }
}

@Composable
fun SettingsSection(soundEnabled: Boolean, onSoundChanged: (Boolean)-> Unit){
    Row(verticalAlignment = Alignment.CenterVertically){
        Text("Sound Effects:")
        Switch(checked = soundEnabled, onCheckedChange = onSoundChanged)
    }
}


@Composable
fun NumberPad(onButtonPressed: (String) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        for (i in 0..9) {
            NumberButton(number = i.toString()) {
                onButtonPressed(it)
            }
        }
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OperatorButton("+"){onButtonPressed(it)}
        OperatorButton("-"){onButtonPressed(it)}
        OperatorButton("×"){onButtonPressed(it)}
        OperatorButton("÷"){onButtonPressed(it)}
    }

}

@Composable
fun NumberButton(number: String, onClick: (String) -> Unit) {
    Button(onClick = { onClick(number); playSoundEffect() }, modifier = Modifier.weight(1f)) {
        Text(number, fontSize = 24.sp)
    }
}

@Composable
fun OperatorButton(operator: String, onClick: (String) -> Unit) {
    Button(onClick = { onClick(operator); playSoundEffect() }, modifier = Modifier.weight(1f)) {
        Text(operator, fontSize = 24.sp)
    }
}

fun calculate(expression: String): Int {
    val parts = expression.split(" ")
    if (parts.size < 3 || parts.size % 2 == 0) return 0


    var result = parts[0].toInt()
    for (i in 1 until parts.size step 2) {
        val operator = parts[i]
        val operand = parts[i + 1].toInt()
        when (operator) {
            "+" -> result += operand
            "-" -> result -= operand
            "×" -> result *= operand
            "÷" -> if (operand == 0) throw ArithmeticException() else result /= operand
        }
    }
    return result
}

fun playSoundEffect() {
    // Implement sound effect logic here (optional)
}