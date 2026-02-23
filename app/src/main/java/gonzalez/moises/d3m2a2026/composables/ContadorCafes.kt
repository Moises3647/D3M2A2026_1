package gonzalez.moises.d3m2a2026.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

@Composable
fun ContadorCafe(){
    var cont by remember { mutableStateOf(0) }
    Column(modifier = Modifier.fillMaxWidth().height(300.dp)) {
        Text("Te has tomado ${cont} tazas de café")
        Button(onClick = { cont++ }) {
            Text("Tomar café")
        }
    }
}
@Preview
@Composable
fun ContadorCafe_preview()
{
    ContadorCafe()
}