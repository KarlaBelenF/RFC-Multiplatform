package com.karlabelen.rfcmultiplatform
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.rememberDatePickerState

@OptIn(ExperimentalMaterial3Api::class) //el calendario es experimental
@Composable //indica que es una funcion que transforma datos en UI
fun App() {
    val estado = remember { EstadoRFC() }
    var mostrarCalendario by remember { mutableStateOf(false) }
    val estadoFecha = rememberDatePickerState()

    LaunchedEffect(estadoFecha.selectedDateMillis) { //cuando seleccione le mandamos los milisegundos de la fecha a la logica
        estado.actualizarFecha(estadoFecha.selectedDateMillis)
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFFFF0F5)) {
            Column( //para el titulo de la app
                modifier = Modifier.fillMaxSize().padding(24.dp), //bordes
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "Generador RFC",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold, color = Color(0xFF9C27B0)
                    )
                )

                Card( //zona donde va a aparecer el RFC
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE1BEE7)),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier.fillMaxWidth().height(100.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = estado.rfcCalculadoState.value, //reactividad
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 4.sp,
                                color = Color(0xFF4A148C)
                            )
                        )
                    }
                }
                
                //campos para que el usuario ponga nombre y apellidos
                CampoTexto(estado.nombre, "Nombre(s)")
                CampoTexto(estado.paterno, "Apellido Paterno")
                CampoTexto(estado.materno, "Apellido Materno")

                Box(
                    modifier = Modifier.fillMaxWidth().clickable { mostrarCalendario = true }
                ) {
                    OutlinedTextField(
                        value = estado.fecha.value,
                        onValueChange = {}, //no deja que el usuario escriba
                        enabled = false, //para que no reaccione al click y lo deje pasar
                        label = { Text("Fecha de Nacimiento") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            disabledTextColor = Color(0xFF1C1B1F),
                            disabledBorderColor = Color(0xFF79747E),
                            disabledLabelColor = Color(0xFF49454F),
                            disabledContainerColor = Color.White,
                        )
                    )
                }

                if (mostrarCalendario) {
                    DatePickerDialog(
                        onDismissRequest = { mostrarCalendario = false },
                        confirmButton = { TextButton(onClick = { mostrarCalendario = false }) { Text("OK") } }
                    ) { DatePicker(state = estadoFecha) }
                }
            }
        }
    }
}

@Composable
fun CampoTexto(
    estado: MutableState<String>,
    etiqueta: String,
) {
    OutlinedTextField(
        value = estado.value,
        onValueChange = { estado.value = it.uppercase() }, //actualiza el valor del estado a lo que acaba de escribir
        label = { Text(etiqueta) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(0xFFAB47BC),
            unfocusedContainerColor = Color.White
        )
    )
}