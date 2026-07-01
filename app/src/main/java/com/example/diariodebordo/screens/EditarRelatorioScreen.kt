package com.example.diariodebordo.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.diariodebordo.database.DatabaseHelper

@Composable
fun EditarRelatorioScreen(
    dbHelper: DatabaseHelper,
    relatorioId: Int
) {

    val context = LocalContext.current

    val relatorio = dbHelper.buscarRelatorioPorId(relatorioId)

    if (relatorio == null) {

        Text("Relatório não encontrado")

        return
    }

    var data by remember { mutableStateOf(relatorio.data) }
    var obra by remember { mutableStateOf(relatorio.obra) }
    var responsavel by remember { mutableStateOf(relatorio.responsavel) }
    var clima by remember { mutableStateOf(relatorio.clima) }
    var colaboradores by remember {
        mutableStateOf(relatorio.colaboradores.toString())
    }
    var atividades by remember {
        mutableStateOf(relatorio.atividades)
    }
    var materiais by remember {
        mutableStateOf(relatorio.materiais)
    }
    var equipamentos by remember {
        mutableStateOf(relatorio.equipamentos)
    }
    var ocorrencias by remember {
        mutableStateOf(relatorio.ocorrencias)
    }
    var observacoes by remember {
        mutableStateOf(relatorio.observacoes)
    }
    var fotoPath by remember {
        mutableStateOf(relatorio.fotoPath)
    }

    var imagemUri by remember {
        mutableStateOf<Uri?>(
            if (fotoPath.isNotEmpty())
                Uri.parse(fotoPath)
            else
                null
        )
    }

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
    ) {

        Text(
            text = "Editar Relatório",
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedTextField(
            value = data,
            onValueChange = { data = it },
            label = { Text("Data") },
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
            Text("Alterar Foto")
        }

        if (fotoPath.isNotEmpty()) {
            Text("Foto selecionada com sucesso")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                val ok = dbHelper.atualizarRelatorio(

                    relatorio.copy(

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
                )

                if (ok) {

                    Toast.makeText(
                        context,
                        "Relatório atualizado com sucesso!",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    Toast.makeText(
                        context,
                        "Erro ao atualizar relatório!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {

            Text("Salvar Alterações")
        }
    }
}