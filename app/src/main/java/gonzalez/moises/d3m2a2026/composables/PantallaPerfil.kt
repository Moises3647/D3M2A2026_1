import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import gonzalez.moises.d3m2a2026.R

@Composable
fun PantallaPerfilCompleta() {
    var generoSeleccionado by remember { mutableStateOf("Boy") }
    var edad by remember { mutableStateOf(5) }
    val imagenId = if (generoSeleccionado == "Boy") {
        R.drawable.bobesponja
    } else {
        R.drawable.irel
    }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Botones de género
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            GeneroBoton("Boy", generoSeleccionado == "Boy") {
                generoSeleccionado = "Boy"
            }
            Spacer(modifier = Modifier.width(16.dp))
            GeneroBoton("Girl", generoSeleccionado == "Girl") {
                generoSeleccionado = "Girl"
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imagenId),
                contentDescription = "Imagen de perfil",
                modifier = Modifier.size(200.dp),
                contentScale = ContentScale.Crop
            )
        }

        // Selector de edad
        EdadSelector(
            edad = edad,
            onEdadCambiada = { nuevaEdad -> edad = nuevaEdad }
        )

        // Botón Guardar
        Button(
            onClick = { /* Acción de guardar */ },
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            Text("Save", fontSize = 18.sp)
        }
    }
}

@Composable
fun GeneroBoton(texto: String, seleccionado: Boolean, onClick: () -> Unit) {
    val colorFondo = if (seleccionado) Color(0xFF00C853) else Color.LightGray
    val colorTexto = if (seleccionado) Color.White else Color.DarkGray

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(colorFondo)
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = texto, color = colorTexto, fontSize = 16.sp)
    }
}

@Composable
fun EdadSelector(
    edad: Int,
    onEdadCambiada: (Int) -> Unit
) {
    val edades = (1..100).toList()

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 40.dp)
    ) {
        items(edades) { numero ->

            val seleccionado = numero == edad

            Text(
                text = numero.toString(),
                fontSize = if (seleccionado) 32.sp else 20.sp,
                fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal,
                color = if (seleccionado)
                    MaterialTheme.colorScheme.primary
                else
                    Color.Gray,
                modifier = Modifier.clickable {
                    onEdadCambiada(numero)
                }
            )
        }
    }
}