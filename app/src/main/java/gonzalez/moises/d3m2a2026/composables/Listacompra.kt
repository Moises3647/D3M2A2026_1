package gonzalez.moises.d3m2a2026.composables


import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import gonzalez.moises.d3m2a2026.data.Articulo
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Listacompra() {
    val articulos = rememberSaveable { mutableStateListOf<Articulo>() }
    var mostrardialogo by remember { mutableStateOf(false) }
    var temptext by remember { mutableStateOf("") }
    if (mostrardialogo) {
        AlertDialog(
            onDismissRequest = { mostrardialogo = false },
            title = { Text("Texto de arriba") },
            text = {
                TextField(
                    value = temptext,
                    onValueChange = { temptext = it }
                )
            },
            confirmButton = {
                Button(onClick = {
                    articulos.add(Articulo(Nombre = temptext))
                    mostrardialogo = false
                    temptext = ""
                }) {
                    Text("Aceptar")
                }
            }
        )
    }
    Scaffold(
        topBar = {
            TopAppBar(title = {Text("Lista de la compra")})
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrardialogo = true }) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Añadir")
            }
        }
    ){padding->
        LazyColumn(modifier = Modifier.fillMaxSize(),contentPadding = padding) {
            items(articulos.size) {Articulo->
                TarjetaElemento(articulos[Articulo])
            }
        }
    }
}

