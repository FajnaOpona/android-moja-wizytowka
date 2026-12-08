package com.example.mojaklasa
import androidx.compose.foundation.layout.Column
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mojaklasa.ui.theme.MojaKlasaTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MojaKlasaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Szkola(
                        name = "Technikum Technologii Cyfrowych",
                        klasa = "5Ta",
                        opis = "Technik infomratyk. Technikum Technologii Cyfrowych to nowoczesna szkoła, która kształci młodych ludzi w kierunkach związanych z informatyką i nowymi technologiami. Uczniowie zdobywają wiedzę teoretyczną oraz praktyczne umiejętności potrzebne w przyszłej pracy zawodowej. Podczas zajęć uczą się programowania, tworzenia stron internetowych, obsługi systemów komputerowych oraz diagnozowania i naprawiania sprzętu. Szkoła zapewnia przyjazną atmosferę, rozwija kreatywność i zachęca do samodzielnego rozwiązywania problemów. Uczniowie mają możliwość rozwijania swoich zainteresowań, pracy nad projektami oraz przygotowania się do egzaminów zawodowych. Dzięki zdobytej wiedzy mogą kontynuować naukę na studiach lub rozpocząć pracę w branży informatycznej.",

                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Szkola(name: String, klasa: String,opis: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(
            text = "Nazwa szkoly: $name",
            fontSize = 24.sp,
            color = Color.Green
        )
        Text(
            text = "klasa: $klasa",
            fontSize = 15.sp
        )
        Text(
            text = "$opis",
            color = Color.Red
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SzkolaPreview() {
    MojaKlasaTheme {
        Szkola(
            name = "Technikum Technologii Cyfrowych",
            klasa = "5Ta",
            opis = "Technik informatyk"
        )
    }
}
