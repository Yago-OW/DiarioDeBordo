package com.example.diariodebordo.pdf

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import com.example.diariodebordo.model.Relatorio
import java.io.File
import java.io.FileOutputStream
import android.graphics.BitmapFactory
import android.net.Uri
import android.graphics.Bitmap

class PdfGenerator {

    fun gerarPdf(
        context: Context,
        relatorio: Relatorio
    ): File? {

        return try {

            val document = PdfDocument()

            val pageInfo = PdfDocument.PageInfo.Builder(
                595,
                842,
                1
            ).create()

            val page = document.startPage(pageInfo)

            val canvas = page.canvas

            val titulo = Paint()
            titulo.textSize = 20f

            val texto = Paint()
            texto.textSize = 12f

            var y = 50f

            canvas.drawText(
                "RELATÓRIO DE DIÁRIO DE BORDO",
                50f,
                y,
                titulo
            )

            y += 40

            canvas.drawText("Data: ${relatorio.data}", 50f, y, texto)
            y += 25

            canvas.drawText("Obra: ${relatorio.obra}", 50f, y, texto)
            y += 25

            canvas.drawText("Responsável: ${relatorio.responsavel}", 50f, y, texto)
            y += 25

            canvas.drawText("Clima: ${relatorio.clima}", 50f, y, texto)
            y += 25

            canvas.drawText("Colaboradores: ${relatorio.colaboradores}", 50f, y, texto)
            y += 40

            if (relatorio.fotoPath.isNotEmpty()) {

                try {

                    val inputStream = context.contentResolver.openInputStream(
                        Uri.parse(relatorio.fotoPath)
                    )

                    val bitmap = BitmapFactory.decodeStream(inputStream)

                    val fotoRedimensionada = Bitmap.createScaledBitmap(
                        bitmap,
                        400,
                        250,
                        true
                    )

                    canvas.drawBitmap(
                        fotoRedimensionada,
                        50f,
                        y,
                        null
                    )

                    y += 280

                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            canvas.drawText("ATIVIDADES", 50f, y, titulo)
            y += 25
            canvas.drawText(relatorio.atividades, 50f, y, texto)

            y += 50

            canvas.drawText("MATERIAIS", 50f, y, titulo)
            y += 25
            canvas.drawText(relatorio.materiais, 50f, y, texto)

            y += 50

            canvas.drawText("EQUIPAMENTOS", 50f, y, titulo)
            y += 25
            canvas.drawText(relatorio.equipamentos, 50f, y, texto)

            y += 50

            canvas.drawText("OCORRÊNCIAS", 50f, y, titulo)
            y += 25
            canvas.drawText(relatorio.ocorrencias, 50f, y, texto)

            y += 50

            canvas.drawText("OBSERVAÇÕES", 50f, y, titulo)
            y += 25
            canvas.drawText(relatorio.observacoes, 50f, y, texto)

            document.finishPage(page)

            val file = File(
                context.getExternalFilesDir(null),
                "Relatorio_${relatorio.id}.pdf"
            )

            document.writeTo(
                FileOutputStream(file)
            )

            document.close()

            file

        } catch (e: Exception) {

            e.printStackTrace()
            null
        }
    }
}