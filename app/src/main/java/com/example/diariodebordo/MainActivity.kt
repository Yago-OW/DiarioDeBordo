package com.example.diariodebordo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.diariodebordo.database.DatabaseHelper
import com.example.diariodebordo.screens.HistoricoScreen
import com.example.diariodebordo.screens.HomeScreen
import com.example.diariodebordo.screens.NovoRelatorioScreen
import com.example.diariodebordo.ui.theme.DiarioDeBordoTheme
import com.example.diariodebordo.screens.EditarRelatorioScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dbHelper = DatabaseHelper(this)
        dbHelper.writableDatabase

        enableEdgeToEdge()

        setContent {

            val navController = rememberNavController()

            DiarioDeBordoTheme {

                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {

                    composable("home") {

                        HomeScreen(
                            onNovoRelatorioClick = {
                                navController.navigate("novo_relatorio")
                            },
                            onHistoricoClick = {
                                navController.navigate("historico")
                            }
                        )
                    }

                    composable("novo_relatorio") {
                        NovoRelatorioScreen(dbHelper)
                    }

                    composable("historico") {
                        HistoricoScreen(
                            dbHelper = dbHelper,
                            onEditarClick = { id ->
                                navController.navigate("editar_relatorio/$id")
                            }
                        )
                    }

                    composable("editar_relatorio/{id}") { backStackEntry ->

                        val id = backStackEntry.arguments
                            ?.getString("id")
                            ?.toIntOrNull() ?: 0

                        EditarRelatorioScreen(
                            dbHelper = dbHelper,
                            relatorioId = id
                        )
                    }
                }
            }
        }
    }
}