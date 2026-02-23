package gonzalez.moises.d3m2a2026

import PantallaPerfilCompleta
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import gonzalez.moises.d3m2a2026.composables.ContadorCafe
import gonzalez.moises.d3m2a2026.composables.Listacompra
import gonzalez.moises.d3m2a2026.ui.theme.D3M2A2026Theme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            D3M2A2026Theme() {
                AppPrincipal()
            }
        }
    }
}

@Composable
fun AppPrincipal() {

    var pantallaActual by rememberSaveable { mutableStateOf("contador") }

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // 👈 ESTO ES LO IMPORTANTE
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { pantallaActual = "contador" }) {
                    Text("Contador")
                }

                Button(onClick = { pantallaActual = "lista" }) {
                    Text("Lista")
                }

                Button(onClick = { pantallaActual = "perfil" }) {
                    Text("Perfil")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (pantallaActual) {
                "contador" -> ContadorCafe()
                "lista" -> Listacompra()
                "perfil" -> PantallaPerfilCompleta()
            }
        }
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Button(onClick = {} ) {
        Icon(imageVector = Icons.Filled.Call, contentDescription="");
        Text( text = "Hola $name!")
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    D3M2A2026Theme {
        Greeting("Android")
    }
}
