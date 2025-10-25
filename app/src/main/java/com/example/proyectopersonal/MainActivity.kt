package com.example.proyectopersonal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectopersonal.ui.theme.ProyectoPersonalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProyectoPersonalTheme {
                RuletaApp()
            }

        }
    }
}

@Preview
@Composable
fun RuletaApp() {
    Ruleta(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)

    )




}

@Composable
fun Ruleta(modifier: Modifier = Modifier) {
    var numero by remember { mutableStateOf(-1) }
    var color by remember { mutableStateOf("") }

    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            painter = painterResource(id = R.drawable.rueda_ruleta_png_rueda_casino_aislada_fondo_transparente_generativo_ai_667511_6745),
            contentDescription = "Ruleta de Casino",
            modifier = Modifier
                .size(250.dp)
                .clickable {
                    numero = (0..36).random()
                    color = if (numero == 0) "Verde" else if ((1..36).random() % 2 == 0) "Rojo" else "Negro"
                }

        )

        Spacer(modifier = Modifier.height(16.dp))

        if (numero >= 0) {
            Text(
                text = "Numero: $numero",
                fontSize = 28.sp
            )

            Text(
                text = "Color: $color",
                fontSize = 24.sp
            )
        } else {
            Text(
                text = "Toca la ruleta para jugar",
                fontSize = 24.sp
            )
        }

    }
}