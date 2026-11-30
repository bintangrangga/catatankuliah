package com.example.catatankuliah.data

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.catatankuliah.data.ui.CatatanScreen
import com.example.catatankuliah.data.ui.theme.CatatankuliahdataTheme

/**
 * MainActivity adalah entry point utama aplikasi.
 * Merender antarmuka antarmuka pengguna [CatatanScreen] dengan tema modern [CatatankuliahdataTheme].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatatankuliahdataTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatatanScreen()
                }
            }
        }
    }
}

/**
 * Preview untuk MainActivity pada Compose Preview.
 */
@Preview(showBackground = true)
@Composable
private fun MainActivityPreview() {
    CatatankuliahdataTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            CatatanScreen()
        }
    }
}
