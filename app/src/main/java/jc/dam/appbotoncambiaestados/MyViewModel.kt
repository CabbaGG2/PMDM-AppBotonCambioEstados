package jc.dam.appbotoncambiaestados

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class MyViewModel: ViewModel() {
    //Etiqueta para depurar en el log cat
    private val TAG_LOG = "miDebug"

    //Vigilamos el estado con MutableStateFlow
    //Inicializamos en Estado 1
    val estado = MutableStateFlow(Estados.ESTADO1)

    init {
        Log.d(TAG_LOG, "Inicializamos el ViewModel - Estado: ${estado.value}")
    }


}