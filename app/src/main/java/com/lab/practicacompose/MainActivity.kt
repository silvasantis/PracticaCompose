package com.lab.practicacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPerfil()
                }
            }
        }
    }
}

@Composable
fun Saludo(nombre: String) {
    Text(text = "Hola, $nombre")
}

@Composable
fun TextoEstilizado() {
    Text(
        text = "Mi primera app con Compose",
        fontSize = 32.sp,
        fontStyle = FontStyle.Italic,
        fontWeight = FontWeight.Bold,
        color = Color(0xFF08C053)
    )
}

@Composable
fun Distribucion() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1")
        Text("Elemento 2")

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("A")
            Text("B")
            Text("C")
        }

        Box(contentAlignment = Alignment.Center) {
            Text("Fondo", fontSize = 40.sp)
            Text("Frente")
        }
    }
}

@Composable
fun ConModifier() {
    Text(
        text = "Texto con fondo",
        modifier = Modifier
            .padding(12.dp)
            .padding(16.dp)
            .background(Color.LightGray)
    )
}

@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Has pulsado $cuenta veces", fontSize = 20.sp)
        Button(onClick = { cuenta++ }) {
            Text("Pulsar")
        }
        Button(onClick = { cuenta = cuenta - cuenta}) {
            Text("Reiniciar")
        }
    }
}

@Composable
fun FormularioNombre() {
    var nombre by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu nombre") }
        )
        if( nombre.isNotBlank()) {
            Text("Hola, $nombre", modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.imagen),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(10.dp)
            .clip(CircleShape)
    )
}

@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(descripcion)
        }
    }
}

@Composable
fun ListaMaterias() {
    val materias = listOf("Programación", "Bases de datos", "Redes", "Matemáticas", "Inglés", "Español", "Ciencias", "Quimica", "Fisica", "Programacion Orientada a objetos")
    LazyColumn {
        items(materias) { materia ->
            TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
        }
    }
}

@Composable fun PantallaPerfil() {
    var comentario by remember { mutableStateOf("") }
    var meGusta by remember { mutableIntStateOf(0) }
    val materias = listOf(
        "Programación",
        "Bases de datos",
        "Redes",
        "Matemáticas",
        "Inglés",
        "Programación Orientada a Objetos"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                FotoPerfil()
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Luis Alonzo",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = comentario,
                    onValueChange = { comentario = it },
                    label = { Text("Escribe un comentario o estado") },
                    modifier = Modifier.fillMaxWidth()
                )
                if (comentario.isNotBlank()) {
                    Text(
                        text = "Estado: $comentario",
                        fontSize = 14.sp,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(onClick = { meGusta++ }) {
                    Text("Me gusta ($meGusta)")
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Materias / Intereses",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        items(materias) { materia ->
            TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewPerfil() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            PantallaPerfil()
        }
    }
}