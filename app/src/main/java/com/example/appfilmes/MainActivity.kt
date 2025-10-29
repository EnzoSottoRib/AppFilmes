package com.example.appfilmes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appfilmes.ui.view.ListaFilmesScreen
import com.example.appfilmes.ui.viewmodel.FilmeViewModel
import com.example.appfilmes.ui.theme.AppFilmesTheme


//ponto de entrada que carrega a interface do usuário
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppFilmesTheme {
                val vm: FilmeViewModel = viewModel()
                ListaFilmesScreen(vm)
            }
        }
    }
}
