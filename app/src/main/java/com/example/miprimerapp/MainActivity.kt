package com.example.miprimerapp

import android.os.Bundle
import androidx.compose.material3.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miprimerapp.ui.theme.MiPrimerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            miPrimerPractica()
        }
    }
}

@Composable
fun miPrimerPractica(){
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ){
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text= "Empezar ahora xd")
        }

        Text(text= "hola, soy un Dev")
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Estoy aprendiendo column")
        Row() {
            Text(text ="opcion A")
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "opcion B")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun vistaPrevia(){
    MiPrimerAppTheme {
        miPrimerPractica()
    }
}