package com.galaxy.panictimer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PanicTimerTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color(0xFF000428), Color(0xFF004e92))
                            )
                        )
                ) {
                    PanicScreen()
                }
            }
        }
    }
}

@Composable
fun PanicScreen() {
    // Instância do calendário para o momento atual
    val calendar = Calendar.getInstance()

    // Pega a semana atual
    val semanaAtual = calendar.get(Calendar.WEEK_OF_YEAR)

    // CÁLCULO DINÂMICO: Descobre o total de semanas do ano corrente
    val totalSemanasNoAno = calendar.getActualMaximum(Calendar.WEEK_OF_YEAR)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "PANIC TIMER",
            color = Color.Yellow,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "SEMANA ATUAL",
                    color = Color.LightGray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = semanaAtual.toString(),
                    color = Color.White,
                    fontSize = 100.sp,
                    fontWeight = FontWeight.Black
                )

                // Barra de progresso dinâmica
                LinearProgressIndicator(
                    progress = { semanaAtual.toFloat() / totalSemanasNoAno },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = Color.Cyan,
                    trackColor = Color.Gray.copy(alpha = 0.3f)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Faltam ${totalSemanasNoAno - semanaAtual} semanas para o próximo ano",
                    color = Color.Cyan,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun PanicTimerTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}