package com.example.appfilmes.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.appfilmes.data.model.Filme
import com.example.appfilmes.ui.viewmodel.FilmeViewModel


//Define a tela principal que exibe a lista de filmes
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaFilmesScreen(viewModel: FilmeViewModel) {
    val filmes by viewModel.filmes.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var filmeEditando by remember { mutableStateOf<Filme?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    filmeEditando = null
                    showDialog = true
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Filme", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Lista de Filmes",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filmes) { filme ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                        ) {
                            Text(filme.titulo, style = MaterialTheme.typography.titleMedium)
                            Text("Diretor: ${filme.diretor}")
                            Text("Ano: ${filme.ano}")
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = {
                                    filmeEditando = filme
                                    showDialog = true
                                }) {
                                    Text("Editar")
                                }
                                Spacer(Modifier.width(8.dp))
                                TextButton(onClick = {
                                    viewModel.excluirFilme(filme)
                                }) {
                                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Popup de  adicionar/editar filme
        if (showDialog) {
            FilmeDialog(
                filme = filmeEditando,
                onSalvar = { novoOuEditado ->
                    if (filmeEditando == null) {
                        viewModel.salvarFilme(
                            novoOuEditado.titulo,
                            novoOuEditado.diretor,
                            novoOuEditado.ano
                        )
                    } else {
                        viewModel.atualizarFilme(novoOuEditado)
                    }
                    showDialog = false
                },
                onCancelar = { showDialog = false }
            )
        }
    }
}

@Composable
fun FilmeDialog(
    filme: Filme?,
    onSalvar: (Filme) -> Unit,
    onCancelar: () -> Unit
) {
    var titulo by remember { mutableStateOf(filme?.titulo ?: "") }
    var diretor by remember { mutableStateOf(filme?.diretor ?: "") }
    var ano by remember { mutableStateOf(filme?.ano ?: "") }

    AlertDialog(
        onDismissRequest = onCancelar,
        title = { Text(if (filme == null) "Novo Filme" else "Editar Filme") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = diretor,
                    onValueChange = { diretor = it },
                    label = { Text("Diretor") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = ano,
                    onValueChange = { ano = it },
                    label = { Text("Ano") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                if (titulo.isNotBlank()) {
                    val novoFilme = filme?.copy(
                        titulo = titulo,
                        diretor = diretor,
                        ano = ano
                    ) ?: Filme(titulo = titulo, diretor = diretor, ano = ano)
                    onSalvar(novoFilme)
                }
            }) {
                Text(if (filme == null) "Salvar" else "Atualizar")
            }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) {
                Text("Cancelar")
            }
        }
    )
}
