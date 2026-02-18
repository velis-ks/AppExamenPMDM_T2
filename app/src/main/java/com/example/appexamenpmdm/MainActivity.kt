package com.example.appexamenpmdm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appexamenpmdm.presentation.viewmodel.ProductViewModel
import com.example.appexamenpmdm.ui.screen.ProductScreen
import com.example.appexamenpmdm.ui.theme.AppExamenPMDMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppExamenPMDMTheme {
                Surface(modifier = Modifier.fillMaxSize()) {

                    val productVm: ProductViewModel = viewModel()
                    ProductScreen(productVm)

                    // volver a Users: descomentar esto y comentar lo de arriba:
                    // val userVm: UserViewModel = viewModel()
                    // UserScreen(userVm)
                }
            }
        }
    }
}

