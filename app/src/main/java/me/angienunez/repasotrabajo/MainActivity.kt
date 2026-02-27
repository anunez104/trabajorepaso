package me.angienunez.repasotrabajo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import me.angienunez.repasotrabajo.ui.theme.RepasotrabajoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Producto()
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun Producto() {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Row(
                modifier = Modifier
                    .padding(end = 16.dp, top = 16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                val painter = painterResource(R.drawable.fav)
                Image(
                    painter = painter,
                    contentDescription = "Favorito",
                    modifier = Modifier
                        .size(18.dp)
                        .padding(
                            top = 1.dp
                        )
                )
            }
            val painter = painterResource(R.drawable.car)
            Image(
                painter = painter,
                contentDescription = "producto",
                modifier = Modifier
                    .height(250.dp)
                    .width(250.dp),


                )
        }


        Text(
            text = "Nombre del producto",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp

        )
        Text(
            text = "$160.000 cop",
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            color = Color.Green,

            )
        Divider(
            color = Color.LightGray,
            modifier = Modifier.padding(1.dp)
        )
        Text(
            text = "Carro de Fórmula 1 a control remoto, rápido y fácil de manejar. Ideal para niños y amantes de la velocidad, con diseño deportivo y gran estabilidad en diferentes superficies."
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {

            Button(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {
                Text("Editar")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {},
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text("Eliminar")
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun Tutorial() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 25.dp)
    ) {
        val painter = painterResource(R.drawable.compouse)
        Image(
            painter = painter,
            contentDescription = "compuse",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        Text(
            text = "Tutorial Compouse",
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = "Jetpack Compose is a modern toolkit for building native Android UI. Compose simplifies and accelerates UI development on Android with less code, powerful tools, and intuitive Kotlin APIs.",
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Text(
            text = "In this tutorial, you build a simple UI component with declarative functions. You call Compose functions to say what elements you want and the Compose compiler does the rest. Compose is built around Composable functions. These functions let you define your app's UI programmatically because they let you describe how it should look and provide data dependencies, rather than focus on the process of the UI's construction, such as initializing an element and then attaching it to a parent. To create a Composable function, you add the @Composable annotation to the function name.",
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun Perfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val painter = painterResource(R.drawable.maxito)
        Image(
            painter = painter,
            contentDescription = "foto",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(120.dp)
                .width(width = 200.dp)
                .height(200.dp)
                .align(Alignment.CenterHorizontally)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Max Vertappen",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Piloto de Fórmula 1",
            fontSize = 18.sp,

            )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column() {
                Text(
                    text = "150",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "post",
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )

            }
            Column() {
                Text(
                    text = "1.5M",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "followers",
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
            }
            Column() {
                Text(
                    text = "5M",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "likes",
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray
                )
            }

        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth().
        padding(horizontal = 16.dp)) {
            Button(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {Text("SEGUIR")}
            Button(
                onClick = {},
                modifier = Modifier.weight(1f)
            ) {Text("MENSAJE")}
        }
        Spacer(modifier = Modifier.height(16.dp))
        Column() {
            Text(
                text = "Intereses",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween)
                 {
                     Text("Ciclismo",
                         modifier =     Modifier.background(Color.LightGray),
                         fontSize = 18.sp,)

                     Text("Programación",
                         modifier =     Modifier.background(Color.LightGray),
                         fontSize = 18.sp,)
                     Text("UI/UX",
                         modifier =     Modifier.background(Color.LightGray),
                         fontSize = 18.sp,)

                 }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween){
                Text("Música",
                    modifier =     Modifier.background(Color.LightGray),
                    fontSize = 18.sp)
                Text("Viajes",
                    modifier =     Modifier.background(Color.LightGray),
                    fontSize = 18.sp)
                Text("Gaming",
                    modifier =     Modifier.background(Color.LightGray),
                    fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Column() {
                Text(
                    text = "Proyectos Recientes",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Start
                )
            }
            Column(modifier = Modifier.fillMaxWidth(),) {
                Row(modifier = Modifier.fillMaxWidth()
                    .background(Color.Gray)
                    .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    val painter = painterResource(R.drawable.max)
                    Image(
                        painter = painter,
                        contentDescription = "oracle",
                        modifier = Modifier.size(150.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {

                        Text(
                            text = "Telemetry Analyzer",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        Text(
                            text = "Sistema que analiza datos de carrera en tiempo real."
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {},
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Ver Proyecto")
                        }
                    }
                }
            }
        }
    }
}



