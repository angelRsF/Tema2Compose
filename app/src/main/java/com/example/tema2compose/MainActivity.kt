package com.example.tema2compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tema2compose.ui.theme.Tema2ComposeTheme
import kotlin.inc
import kotlin.toString

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            tema2()
        }
    }
}

@Preview
@Composable
fun tema2() {
    var counter by rememberSaveable { mutableStateOf(0) }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue)
            .padding(top = 40.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(
                        id =
                            R.drawable.taberna_r
                    ),
                    contentDescription = "taberna",
                    modifier = Modifier.clickable { counter++ },
                )
            }
            Text(
                text = "$counter",
                fontSize = 28.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                text = "Nombre",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth().padding(top = 30.dp),
                textAlign = TextAlign.Center
            )
            Text(
                text = "1Apellido",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                text = "2Apellido",
                fontSize = 32.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center

            ) {
                Text(text = "Edad",fontSize = 32.sp,
                    color = Color.White,)
                Spacer(modifier = Modifier.width(20.dp))
                Text(text = "Ciudad",fontSize = 32.sp,
                    color = Color.White,)
                Spacer(modifier = Modifier.width(20.dp))
                Text(text = "Curso",fontSize = 32.sp,
                    color = Color.White,
                    )
            }
                Text(
                    text = "NIF",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Dirección",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "localidad",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "provincia",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "código postal",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "texto 1",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "texto 2",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "texto 3",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "texto 4",
                    fontSize = 32.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
        }
    }
}


//============OTROS=============

//        Image(
//            modifier = Modifier
//                .fillMaxSize()
//                .height(600.dp),
//            painter = painterResource(id = R.drawable.taberna_r), contentDescription = "Logo"
//        )


//@Preview
//@Composable
//fun imagen(){
//    Column {
//        Image(
//            modifier = Modifier
//                .fillMaxSize()
//                .height(600.dp),
//            painter = painterResource(id = R.drawable.taberna_r), contentDescription = "Logo"
//        )
//        Text(text="Nombre")
//        Text(text="Apellido1")
//        Text(text="Apellido2")
//        Text(text="CIF")
//    }
//}

//@Preview
//@Composable
//fun EjemploBasicoRow() {
//    Row(modifier = Modifier.padding(top = 40.dp)) {
//        Text(text = "Nombre")
//        Text(text = "Apellido")
//        Text(text = "Edad")
//    }
//}
//@Preview
//@Composable
//fun RowPantallaCompleta(){
//    Row(modifier = Modifier.fillMaxWidth().padding(top = 40.dp)) {
//        Text(text = "Nombre")
//        Text(text = "Apellido")
//        Text(text = "Edad")
//    }
//}
//
//@Composable
//fun RowCentrada() {
//    Row(
//        modifier = Modifier.fillMaxWidth().padding(top = 40.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text(text = "Texto centrado")
//        Button(onClick = {}) {
//            Text("Botón")
//        }
//    }
//}
//@Composable
//fun RowConEspacios() {
//    Row(modifier = Modifier.padding(top=40.dp)) {
//        Text(text = "Izquierda")
//        Spacer(modifier = Modifier.width(20.dp))
//        Text(text = "Derecha")
//    }
//}
//
//@Composable
//fun RowDistribuida() {
//    Row(
//        modifier = Modifier.fillMaxWidth().padding(top=40.dp),
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//        Text(text = "Inicio")
//        Text(text = "Centro")
//        Text(text = "Fin")
//    }
//}
//
//
//@Composable
//fun RowConPadding() {
//    Row(
//        modifier = Modifier.padding(16.dp).padding(top=40.dp)
//    ) {
//        Text(text = "Texto con margen")
//        Text(text = "Otro texto")
//    }
//}

//@Preview
//@Composable
//fun filas() {
//    LazyRow(horizontalArrangement = Arrangement.SpaceBetween,
//        modifier = Modifier
//            .padding(top = 40.dp)
//            .fillMaxWidth()
//            .background(Color.Red)
//            .padding(16.dp)
//    ) {
//        item {
//            Text(text = "columna 1", color = Color.White)
//            Text(text = "columna 2", color = Color.White)
//            Text(text = "columna 3", color = Color.White)
//            Text(text = "columna 4", color = Color.White)
//            Text(text = "columna 5", color = Color.White)
//            Text(text = "columna 6", color = Color.White)
//            Text(text = "columna 7", color = Color.White)
//            Text(text = "columna 8", color = Color.White)
//
//        }
//    }
//}