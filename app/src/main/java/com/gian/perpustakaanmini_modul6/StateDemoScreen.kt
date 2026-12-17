package com.gian.perpustakaanmini_modul6.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gian.perpustakaanmini_modul6.data.sampleBooks
import com.gian.perpustakaanmini_modul6.model.Book

@Composable
fun StateDemoScreen(
    books: List<Book>,
    modifier: Modifier = Modifier
) {
    var keyword by rememberSaveable { mutableStateOf("") }
    var namaPeminjam by rememberSaveable { mutableStateOf("") }

    val jumlahBukuCocok = books.count {
        it.title.contains(keyword, ignoreCase = true)
    }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "PENCARIAN BUKU",
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.titleLarge
        )

        OutlinedTextField(
            value = namaPeminjam,
            onValueChange = { namaPeminjam = it },
            label = { Text("Nama Peminjam") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("Ketik judul buku") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Halo $namaPeminjam, Anda mencari $keyword")

        if (keyword.isNotEmpty()) {
            Text("Ditemukan $jumlahBukuCocok buku yang cocok.")
        }

        Button(
            onClick = {
                keyword = ""
                namaPeminjam = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset Semua")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StateDemoScreenPreview() {
    PerpustakaanMiniTheme {
        StateDemoScreen(books = sampleBooks)
    }
}
