package ion.carpintero.animacionsjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import ion.carpintero.animacionsjetpackcompose.ui.theme.AnimacionsJetpackComposeTheme

class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContent {
            AnimacionsJetpackComposeTheme {
                Column() {
                        AnimatedVisibilityExample()
                }
            }
        }
    }
}

// BOTÓ QUE REPLEGA EL CONTINGUT DE FORMA ANIMADA
@Composable
fun AnimatedVisibilityExample() {
    var visible by remember { mutableStateOf(true) }

    Column {

        //CANVIA EL TEXT SI EL CONTINGUT ES VISIBLE O NO
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Amagar Contingut" else "Mostrar Contingut")
        }

        AnimatedVisibility(visible) {
            Column(modifier = Modifier.padding(1.dp), verticalArrangement = Arrangement.spacedBy(18.dp) )
            {
                //CONTINGUTS
                Text("TEXT D'EXEMPLE")
                CercleRotatiuAnimat("Ion Carpintero")
                QuadratAnimatAmbTranslacio()
            }

        }
    }
}

@Composable
fun CercleRotatiuAnimat(name: String) {
    val transition = rememberInfiniteTransition()
    // Rotació
    val angle by transition.animateFloat(0f, 360f, infiniteRepeatable(tween(1000, easing = LinearEasing)))
    // Color de fons (de Blanc a Negre)
    val color by transition.animateColor(Color.White, Color.Black, infiniteRepeatable(tween(2000), RepeatMode.Reverse))
    Box(
        Modifier.size(120.dp).graphicsLayer(rotationZ = angle).background(color, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        // Text amb color invers per visibilitat
        Text(name, color = if (color.red > 0.5f) Color.Black else Color.White)
    }
}
@Composable
fun QuadratAnimatAmbTranslacio() {
    val transition = rememberInfiniteTransition()
    val offsetX by transition.animateFloat(-100f, 100f, infiniteRepeatable(tween(1000), RepeatMode.Reverse))
    Box(Modifier.offset(x = offsetX.dp).size(40.dp).background(Color.Red))
}