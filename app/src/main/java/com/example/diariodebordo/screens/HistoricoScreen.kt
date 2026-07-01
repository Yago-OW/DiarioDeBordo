package com.example.diariodebordo.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.diariodebordo.database.DatabaseHelper
import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.ui.platform.LocalContext
import com.example.diariodebordo.pdf.PdfGenerator
import com.example.diariodebordo.pdf.compartilharPdf
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import android.net.Uri
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun HistoricoScreen(
    dbHelper: DatabaseHelper,
    onEditarClick: (Int) -> Unit
){

    var relatorios by remember {
        mutableStateOf(dbHelper.listarRelatorios())
    }
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        items(relatorios) { relatorio ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = relatorio.obra,
                        style = MaterialTheme.typography.titleMedium
                    )

                    if (relatorio.fotoPath.isNotEmpty()) {

                        Spacer(modifier = Modifier.height(8.dp))

                        AsyncImage(
                            model = Uri.parse(relatorio.fotoPath),
                            contentDescription = "Foto da obra",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Data: ${relatorio.data}")
                    Text("Responsável: ${relatorio.responsavel}")
                    Text("Clima: ${relatorio.clima}")
                    Text("Colaboradores: ${relatorio.colaboradores}")

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Atividades:")
                    Text(relatorio.atividades)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Materiais:")
                    Text(relatorio.materiais)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Equipamentos:")
                    Text(relatorio.equipamentos)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Ocorrências:")
                    Text(relatorio.ocorrencias)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Observações:")
                    Text(relatorio.observacoes)

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Button(
                            onClick = {
                                onEditarClick(relatorio.id)
                            }
                        ) {
                            Text("Editar")
                        }
                        Button(
                            onClick = {

                                val ok = dbHelper.excluirRelatorio(
                                    relatorio.id
                                )

                                Toast.makeText(
                                    context,
                                    if (ok) "Relatório excluído!"
                                    else "Erro ao excluir",
                                    Toast.LENGTH_SHORT
                                ).show()

                                if (ok) {
                                    relatorios = dbHelper.listarRelatorios()
                                }

                            }
                        ) {
                            Text("Excluir Relatório")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {

                                val arquivo = PdfGenerator()
                                    .gerarPdf(
                                        context,
                                        relatorio
                                    )

                                if (arquivo != null) {

                                    compartilharPdf(
                                        context,
                                        arquivo
                                    )

                                } else {

                                    Toast.makeText(
                                        context,
                                        "Erro ao gerar PDF",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        ) {
                            Text("Gerar PDF")
                        }
                    }
                }
            }
        }
    }
}