package com.senai.carteirasenai

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.senai.carteirasenai.ui.theme.CarteiraSenaiTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarteiraSenaiTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(R.drawable.images),
                            contentDescription = "Logo Senai",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .size(150.dp)
                                .padding(top = 50.dp)
                                .wrapContentSize()
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Titulo("Pedro Henrique Dantas dos Santos")
                    }

                }
            }
        }
    }


    @Composable
    fun Titulo(texto: String = "Android", modifier: Modifier = Modifier) {
        Text(
            texto,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(16.dp)

        )
    }


        }

