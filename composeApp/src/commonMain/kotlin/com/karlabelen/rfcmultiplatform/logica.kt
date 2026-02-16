package com.karlabelen.rfcmultiplatform

import androidx.compose.runtime.*
import java.text.SimpleDateFormat
import java.util.*

class EstadoRFC {
    var nombre = mutableStateOf("")
    var paterno = mutableStateOf("")
    var materno = mutableStateOf("")
    var fechaMS = mutableStateOf<Long?>(null)
    var fecha = mutableStateOf("")

    val rfcCalculadoState= derivedStateOf { calcularLogica() }

    private fun calcularLogica(): String {
        val nombre = normalizar(nombre.value.trim().uppercase())
        val paterno = normalizar(paterno.value.trim().uppercase())
        val materno = normalizar(materno.value.trim().uppercase())

        var letra1='X'
        var letra2='X'
        var letra3='X'
        var letra4='X'
        if(paterno.isNotEmpty())
            letra1=paterno.first()
        if(paterno.length>1)
        {
            for(i in 1 until paterno.length)
            {
                if(paterno[i] == 'A' || paterno[i] == 'E' || paterno[i] == 'I' || paterno[i] == 'O' || paterno[i] == 'U')
                {
                    letra2=paterno[i];
                    break;
                }
            }
        }
        if(materno.isNotEmpty())
            letra3=materno.first()

        val palabras = nombre.split(" ")
        var nuevoNombre=palabras[0]
        if(palabras.size>1 && (palabras[0]=="JOSE" || palabras[0]=="MARIA"))
        {
            nuevoNombre=palabras[1]
        }

        if(nuevoNombre.isNotEmpty())
            letra4=nuevoNombre.first()

        var base="$letra1$letra2$letra3$letra4"

        val palabrasProhibidas = setOf("BUEI","BUEY","CACA","CACO","CAGA","CAGO","CAKA","CAKO","COGE","COJA","COJE","COJI","COJO","CULO","FETO","GUEY","JOTO","KACA","KACO","KAGA","KAGO","KOGE","KOJO","KAKA","KULO","MAME","MAMO","MEAR","MEAS","MEON","MION","MOCO","MULA","PEDA","PEDO","PENE","PUTA","PUTO","QULO","RATA","RUIN")
        if (base in palabrasProhibidas) {
            base = base.take(3) + "X"
        }

        return base + convertirFechaSat()
    }

    private fun convertirFechaSat(): String {
        val millis = fechaMS.value ?: return "000000"
        val date = Date(millis)
        val sdf = SimpleDateFormat("yyMMdd")
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(date)
    }

    fun actualizarFecha(millis: Long?) {
        fechaMS.value = millis
        millis?.let {
            val date = Date(it)
            val sdf = SimpleDateFormat("dd/MM/yyyy")
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            fecha.value = sdf.format(date)
        }
    }

    private fun normalizar(texto: String): String {
        return texto.uppercase()
            .replace('Á', 'A')
            .replace('É', 'E')
            .replace('Í', 'I')
            .replace('Ó', 'O')
            .replace('Ú', 'U')
            .replace('Ü', 'U')
            .replace('Ñ', 'X')
            .replace(Regex("[^A-Z ]"), "")
    }
}