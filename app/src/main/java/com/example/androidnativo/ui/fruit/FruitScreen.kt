import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

// Importe sua classe Fruit e FruitViewModel aqui

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FruitScreen(navController: NavController, viewModel: FruitViewModel = viewModel()) {
    val fruits by viewModel.fruits.collectAsState()
    val searchQuery = viewModel.searchQuery.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de itens") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.toggleTheme() }) {
                Text(text = "Tema")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).padding(16.dp)) {

            Button(
                onClick = { navController.navigate("states_screen") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver Estados (IBGE)")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChanged(it) },
                label = { Text("Pesquisar...") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("${fruits.size} itens")

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(fruits) { fruit ->
                    FruitListItem(fruit = fruit) {
                        // Navega para a tela de detalhes passando o ID da fruta
                        navController.navigate("fruit_detail/${fruit.Id}")
                    }
                }
            }
        }
    }
}

@Composable
fun FruitListItem(fruit: Fruit, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = fruit.Title, style = MaterialTheme.typography.titleLarge)
            Text(text = fruit.Subtitle, style = MaterialTheme.typography.bodyMedium)
        }
    }
}