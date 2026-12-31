package com.example.api_veriyonetimi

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
import com.example.api_veriyonetimi.ders2.D623_GonderiEkrani
import com.example.api_veriyonetimi.ders2.sirasende.D625_KullaniciApiService

import com.example.api_veriyonetimi.ui.theme.GR01_MYM_M6_API_VeriYonetimiTheme
import com.leadercoders.api_veriyonetimi.ders2.alistirma.D625_KullaniciKartiEkrani

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GR01_MYM_M6_API_VeriYonetimiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //Ders 2
                 //   D623_GonderiEkrani(modifier = Modifier.padding(innerPadding))
                    D625_KullaniciKartiEkrani(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
