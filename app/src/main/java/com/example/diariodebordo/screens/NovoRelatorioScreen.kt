package com.example.diariodebordo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.diariodebordo.database.DatabaseHelper
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

@Composable
fun NovoRelatorioScreen(
    dbHelper: DatabaseHelper
) {

    var data by remember { mutableStateOf("") }
    var obra by remember { mutableStateOf("") }
    var responsavel by remember { mutableStateOf("") }
    var clima by remember { mutableStateOf("") }
    var colaboradores by remember { mutableStateOf("") }
    var atividades by remember { mutableStateOf("") }
    var materiais by remember { mutableStateOf("") }
    var equipamentos by remember { mutableStateOf("") }
    var ocorrencias by remember { mutableStateOf("") }
    var observacoes by remember { mutableStateOf("") }
    var fotoPath by remember { mutableStateOf("") }
    var imagemUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val context = LocalContext.current

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->

        if (uri != null) {
            imagemUri = uri
            fotoPath = uri.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    )
    {

        Text(
            text = "Novo Relatório",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = data,
            onValueChange = { data = it },
            label = { Text("Data (ex: 11/07/2026)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = obra,
            onValueChange = { obra = it },
            label = { Text("Nome da Obra") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = responsavel,
            onValueChange = { responsavel = it },
            label = { Text("Responsável") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = atividades,
            onValueChange = { atividades = it },
            label = { Text("Atividades Executadas") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = materiais,
            onValueChange = { materiais = it },
            label = { Text("Materiais Utilizados") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = equipamentos,
            onValueChange = { equipamentos = it },
            label = { Text("Equipamentos Utilizados") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ocorrencias,
            onValueChange = { ocorrencias = it },
            label = { Text("Ocorrências") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = observacoes,
            onValueChange = { observacoes = it },
            label = { Text("Observações") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = clima,
            onValueChange = { clima = it },
            label = { Text("Clima") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = colaboradores,
            onValueChange = { colaboradores = it },
            label = { Text("Quantidade de Colaboradores") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                imagePicker.launch("image/*")

            }
        ) {
            Text("Selecionar Foto")
        }
        if (fotoPath.isNotEmpty()) {

            Text(
                text = "Foto selecionada com sucesso"
            )
        }

        Button(
            onClick = {

                val ok = dbHelper.inserirRelatorio(
                    data = data,
                    obra = obra,
                    responsavel = responsavel,
                    clima = clima,
                    colaboradores = colaboradores.toIntOrNull() ?: 0,
                    atividades = atividades,
                    materiais = materiais,
                    equipamentos = equipamentos,
                    ocorrencias = ocorrencias,
                    observacoes = observacoes,
                    fotoPath = fotoPath
                )

                Toast.makeText(
                    context,
                    "Resultado: $ok",
                    Toast.LENGTH_LONG
                ).show()

                if (ok) {

                    Toast.makeText(
                        context,
                        "Relatório salvo com sucesso!",
                        Toast.LENGTH_SHORT
                    ).show()

                    data = ""
                    obra = ""
                    clima = ""
                    colaboradores = ""
                    responsavel = ""
                    atividades = ""
                    materiais = ""
                    equipamentos = ""
                    ocorrencias = ""
                    observacoes = ""
                }
            }
        ) {
            Text("Salvar Relatório")
        }
    }
}