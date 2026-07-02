package com.example.composable_calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composable_calculator.ui.theme.Composable_calculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Composable_calculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .background(Color(0xFF1C1C1E))
                    )
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    // Calculator Screen
    val state = remember { CalculatorState() }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = state.displayValue,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 32.dp, horizontal = 8.dp),
            fontSize = 64.sp,
            color = Color.White,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.End,
            maxLines = 1
        )

        val buttons = listOf(
            listOf("C", "", "", "/"),
            listOf("7", "8", "9", "*"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("0", "", "", "=")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { symbol ->
                    if (symbol.isNotEmpty()) {
                        val weight = if (symbol == "0") 2f else 1f

                        CalculatorButton(
                            symbol = symbol,
                            modifier = Modifier.weight(weight),
                            onClick = {
                                when (symbol) {
                                    "C" -> state.onClearPressed()
                                    "=", -> state.onCalculatePressed()
                                    "+", "-", "*", "/" -> state.onOperatorPressed(symbol)
                                    else -> state.onDigitPressed(symbol)
                                }
                            }
                        )
                    } else if (symbol == "" && row.contains("0").not()) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.CalculatorButton(
    symbol: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isOperator = symbol in listOf("/", "*", "-", "+", "=")
    val isClear = symbol == "C"

    val containerColor = when {
        isOperator -> Color(0xFFFF9F0A)
        isClear -> Color(0xFFA5A5A5)
        else -> Color(0xFF333333)
    }

    val contentColor = if (isClear) Color.Black else Color.White

    Button(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(if (symbol == "0") 2f else 1f)
            .padding(4.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(
            text = symbol,
            fontSize = 28.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    Composable_calculatorTheme {
        CalculatorScreen(modifier = Modifier.background(Color(0xFF1C1C1E)))
    }
}