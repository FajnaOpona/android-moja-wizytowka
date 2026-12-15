package com.example.mojezainteresowania

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mojezainteresowania.ui.theme.MojeZainteresowaniaTheme
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MojeZainteresowaniaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Moje zainteresowania",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(){
        Text(
            text = "$name:",
            modifier = modifier
        )
        Text(
            text = "lubie grac w gre o nazwie deadlock i grac na gitarce",
            modifier = modifier
        )
        val image = painterResource(R.drawable.tlo)
        Image(
            painter = image,
            contentDescription = null
        )

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MojeZainteresowaniaTheme {
        Greeting("Moje zainteresowania")
    }
}
