package jc.dam.appbotoncambiaestados

import android.R
import androidx.compose.ui.graphics.Color
import org.w3c.dom.Text

enum class Estados(val colorBoton: Color, val textoBoton: String) {
    ESTADO1(colorBoton = Color.Green, textoBoton = "Estado 1"),
    ESTADO2(colorBoton = Color.Blue, textoBoton = "Estado 2"),
    ESTADO3(colorBoton = Color.Red, textoBoton = "Estado 3")
}