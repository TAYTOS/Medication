package com.example.medication

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

// ─── Paleta de colores ───────────────────────────────────────────────────────
val PurplePrimary    = Color(0xFF6B3FA0)
val PurpleLight      = Color(0xFFE8DEF8)
val PurpleMedium     = Color(0xFFD0BCFF)
val BackgroundColor  = Color(0xFFF4F0FA)
val TextDark         = Color(0xFF1C1B1F)
val TextMuted        = Color(0xFF49454F)



// ─── Pantalla principal ───────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMedicationScreen() {

    // Estados del formulario
    var medicationName  by remember { mutableStateOf("") }
    var dosage          by remember { mutableStateOf("") }
    var recurrence      by remember { mutableStateOf("Diario") }
    var endDate         by remember { mutableStateOf("") }
    var morningSelected   by remember { mutableStateOf(false) }
    var afternoonSelected by remember { mutableStateOf(false) }
    var eveningSelected   by remember { mutableStateOf(false) }
    var nightSelected     by remember { mutableStateOf(false) }

    // Opciones del combo
    val recurrenceOptions = listOf("Diario", "Semanal", "Mensual", "Cada 8 horas", "Cada 12 horas")
    var expandedDropdown  by remember { mutableStateOf(false) }

    // Selector de fecha
    val context = LocalContext.current
    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, day ->
            endDate = String.format("%02d/%02d/%04d", day, month + 1, year)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    // ─── Layout ──────────────────────────────────────────────────────────────
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {

        // Título
        Text(
            text = "Agregar Medicamento",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Nombre del medicamento ────────────────────────────────────────────
        Text("Nombre del Medicamento", fontSize = 14.sp, color = TextMuted)
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = medicationName,
            onValueChange = { medicationName = it },
            placeholder = { Text("Ej. Hexamine", color = TextMuted) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor   = PurpleLight,
                unfocusedContainerColor = PurpleLight,
                focusedBorderColor      = PurplePrimary,
                unfocusedBorderColor    = PurpleMedium
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ── Dosis + Recurrencia (fila) ────────────────────────────────────────
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            // Dosis
            Column(modifier = Modifier.weight(1f)) {
                Text("Dosis", fontSize = 14.sp, color = TextMuted)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = dosage,
                    onValueChange = { dosage = it },
                    placeholder = { Text("0", color = TextMuted) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor   = PurpleLight,
                        unfocusedContainerColor = PurpleLight,
                        focusedBorderColor      = PurplePrimary,
                        unfocusedBorderColor    = PurpleMedium
                    ),
                    singleLine = true
                )
            }

            // Recurrencia (DropdownMenu)
            Column(modifier = Modifier.weight(1f)) {
                Text("Recurrencia", fontSize = 14.sp, color = TextMuted)
                Spacer(modifier = Modifier.height(6.dp))
                ExposedDropdownMenuBox(
                    expanded = expandedDropdown,
                    onExpandedChange = { expandedDropdown = !expandedDropdown }
                ) {
                    OutlinedTextField(
                        value = recurrence,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = PurplePrimary)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor   = PurpleLight,
                            unfocusedContainerColor = PurpleLight,
                            focusedBorderColor      = PurplePrimary,
                            unfocusedBorderColor    = PurpleMedium
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = expandedDropdown,
                        onDismissRequest = { expandedDropdown = false }
                    ) {
                        recurrenceOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    recurrence = option
                                    expandedDropdown = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ── Fecha de fin ──────────────────────────────────────────────────────
        Text("Fecha de Fin", fontSize = 14.sp, color = TextMuted)
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = endDate,
            onValueChange = {},
            readOnly = true,
            placeholder = { Text("Seleccionar fecha", color = TextMuted) },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { datePickerDialog.show() }, // abre el calendario al tocar
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor   = PurpleLight,
                unfocusedContainerColor = PurpleLight,
                focusedBorderColor      = PurplePrimary,
                unfocusedBorderColor    = PurpleMedium,
                disabledContainerColor  = PurpleLight,
                disabledBorderColor     = PurpleMedium
            ),
            enabled = false   // deshabilitado para forzar el uso del DatePicker
        )

        Spacer(modifier = Modifier.height(20.dp))

        // ── Horario del día ───────────────────────────────────────────────────
        Text("Horario del Día", fontSize = 14.sp, color = TextMuted)
        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TimeChip(
                label    = "Mañana",
                selected = morningSelected,
                onClick  = { morningSelected = !morningSelected }, //invierte el estado al tocar
                modifier = Modifier.weight(1f)                      //cada chip ocupa el 50% del ancho
            )
            TimeChip(
                label    = "Tarde",
                selected = afternoonSelected,
                onClick  = { afternoonSelected = !afternoonSelected },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TimeChip(
                label    = "Noche temprana",
                selected = eveningSelected,
                onClick  = { eveningSelected = !eveningSelected },
                modifier = Modifier.weight(1f)
            )
            TimeChip(
                label    = "Noche",
                selected = nightSelected,
                onClick  = { nightSelected = !nightSelected },
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(36.dp))

        // ── Botón Guardar ─────────────────────────────────────────────────────
        Button(
            onClick = { /* lógica de guardado */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary)
        ) {
            Text("Guardar", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
        }
    }
}

// ─── Chip reutilizable para horario ──────────────────────────────────────────
@Composable
fun TimeChip(
    label: String,// texto que muestra el chip (ej. "Mañana")
    selected: Boolean,// true = chip activo, false = chip inactivo
    onClick: () -> Unit,//acción al presionar (invierte el estado en el padre)
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick  = onClick,
        modifier = modifier.height(48.dp),
        shape    = RoundedCornerShape(8.dp),
        border   = BorderStroke(1.dp, if (selected) PurplePrimary else Color.LightGray),//borde morado si activo
        colors   = ButtonDefaults.outlinedButtonColors(
            containerColor = if (selected) PurpleMedium else Color.White//fondo condicional
        )
    ) {
        if (selected) { //solo muestra el ícono si está activo
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = PurplePrimary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp)) //separación entre ícono y texto
        }
        Text(
            text       = label,
            color      = if (selected) PurplePrimary else TextMuted, //color de texto condicional
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,//negrita si activo
            fontSize   = 13.sp
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AddMedicationScreenPreview() {
    MaterialTheme {
        AddMedicationScreen()
    }
}