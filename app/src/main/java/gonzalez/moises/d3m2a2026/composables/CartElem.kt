package gonzalez.moises.d3m2a2026.composables

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.R
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gonzalez.moises.d3m2a2026.data.Articulo

@Composable
fun TarjetaElemento(articulo: Articulo) {
    Card(
        modifier = Modifier
            .fillMaxWidth()   // ✅ SOLO ancho
            .padding(16.dp)
            .height(80.dp)    // puedes ajustar altura
    ) {
        Text(
            text = articulo.Nombre,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )
    }
}