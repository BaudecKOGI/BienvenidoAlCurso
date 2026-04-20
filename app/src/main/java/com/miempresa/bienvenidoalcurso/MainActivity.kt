package com.miempresa.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ExplorationScreen()
                }
            }
        }
    }
}

@Composable
fun ExplorationScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item { Text("Exploración de Componentes", fontSize = 24.sp, fontWeight = FontWeight.Bold) }
        
        // Contenedores
        item { LazyColumnExample() }
        item { LazyRowExample() }
        item { GridExample() }
        item { SurfaceExample() }
        item { ChipExample() }
        
        // Controles
        item { ButtonExample() }
        item { CardExample() }
        item { CheckboxExample() }
        item { FloatingActionButtonExample() }
        item { IconExample() }
        item { ImageExample() }
        item { ProgressBarExample() }
        item { RadioButtonExample() }
        item { SliderExample() }
        item { SwitchExample() }
        item { TextFieldExample() }
        item { DialogExample() }
        item { SnackbarExample() }
    }
}

@Composable
fun LazyColumnExample() {
    Column {
        Text("1. LazyColumn", fontWeight = FontWeight.Bold)
        Text("Muestra una lista de desplazamiento vertical que solo compone los elementos visibles.")
        Box(modifier = Modifier.height(100.dp)) {
            LazyColumn {
                items(5) { Text("Elemento de lista $it", modifier = Modifier.padding(4.dp)) }
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Column {
        Text("2. LazyRow", fontWeight = FontWeight.Bold)
        Text("Similar a LazyColumn pero con desplazamiento horizontal.")
        LazyRow {
            items(5) { Text("Item $it", modifier = Modifier.padding(8.dp)) }
        }
    }
}

@Composable
fun GridExample() {
    Column {
        Text("3. Grid (LazyVerticalGrid)", fontWeight = FontWeight.Bold)
        Text("Muestra elementos en una cuadrícula.")
        Box(modifier = Modifier.height(100.dp)) {
            LazyVerticalGrid(columns = GridCells.Fixed(3)) {
                items(6) { Text("Celda $it", modifier = Modifier.padding(4.dp)) }
            }
        }
    }
}

@Composable
fun SurfaceExample() {
    Column {
        Text("4. Surface", fontWeight = FontWeight.Bold)
        Surface(
            modifier = Modifier.size(100.dp, 50.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            shadowElevation = 4.dp,
            shape = MaterialTheme.shapes.medium
        ) {
            Box(contentAlignment = Alignment.Center) { Text("Superficie") }
        }
    }
}

@Composable
fun ChipExample() {
    Column {
        Text("5. Chip (AssistChip)", fontWeight = FontWeight.Bold)
        AssistChip(
            onClick = { },
            label = { Text("Etiqueta") },
            leadingIcon = { Icon(Icons.Default.Settings, contentDescription = null, Modifier.size(AssistChipDefaults.IconSize)) }
        )
    }
}

@Composable
fun ButtonExample() {
    Column {
        Text("6. Button", fontWeight = FontWeight.Bold)
        Button(onClick = { }) { Text("Botón") }
    }
}

@Composable
fun CardExample() {
    Column {
        Text("7. Card", fontWeight = FontWeight.Bold)
        Card(modifier = Modifier.fillMaxWidth()) {
            Text("Esto es una tarjeta", modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(true) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text("Checkbox")
    }
}

@Composable
fun FloatingActionButtonExample() {
    Column {
        Text("8. FAB", fontWeight = FontWeight.Bold)
        FloatingActionButton(onClick = { }) { Icon(Icons.Default.Add, contentDescription = null) }
    }
}

@Composable
fun IconExample() {
    Row {
        Icon(Icons.Default.Favorite, contentDescription = null, tint = Color.Red)
        Spacer(Modifier.width(8.dp))
        Text("Icono")
    }
}

@Composable
fun ImageExample() {
    Column {
        Text("9. Image", fontWeight = FontWeight.Bold)
        Image(
            painter = painterResource(id = R.drawable.imagen_moviles),
            contentDescription = null,
            modifier = Modifier.size(50.dp)
        )
    }
}

@Composable
fun ProgressBarExample() {
    Column {
        Text("10. ProgressBar", fontWeight = FontWeight.Bold)
        // Usamos la versión de lambda para evitar la advertencia de depreciación
        LinearProgressIndicator(progress = { 0.7f })
        Spacer(Modifier.height(8.dp))
        CircularProgressIndicator()
    }
}

@Composable
fun RadioButtonExample() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected = true, onClick = { })
        Text("Radio Button")
    }
}

@Composable
fun SliderExample() {
    var sliderPosition by remember { mutableStateOf(0.5f) }
    Column {
        Text("11. Slider: ${ (sliderPosition * 100).toInt() }%")
        Slider(value = sliderPosition, onValueChange = { sliderPosition = it })
    }
}

@Composable
fun SwitchExample() {
    var isChecked by remember { mutableStateOf(true) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Switch(checked = isChecked, onCheckedChange = { isChecked = it })
        Text("Switch: ${if (isChecked) "ON" else "OFF"}")
    }
}

@Composable
fun TextFieldExample() {
    Column {
        Text("12. OutlinedTextField", fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = "",
            onValueChange = { },
            label = { Text("Escribe algo") }
        )
    }
}

@Composable
fun DialogExample() {
    var showDialog by remember { mutableStateOf(false) }
    Button(onClick = { showDialog = true }) { Text("Ver Diálogo") }
    if (showDialog) {
        Dialog(onDismissRequest = { showDialog = false }) {
            Card {
                Column(Modifier.padding(16.dp)) {
                    Text("¡Hola! Soy un diálogo.")
                    Button(onClick = { showDialog = false }) { Text("Cerrar") }
                }
            }
        }
    }
}

@Composable
fun SnackbarExample() {
    val snackbarHostState = remember { SnackbarHostState() }
    
    Column {
        Button(onClick = { 
            /* En un entorno real se activaría con un scope de corrutina */
        }) { Text("Ver Snackbar (Concepto)") }
        SnackbarHost(hostState = snackbarHostState)
    }
}

@Preview(showBackground = true)
@Composable
fun ExplorationPreview() {
    MaterialTheme {
        ExplorationScreen()
    }
}