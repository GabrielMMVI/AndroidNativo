import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import java.io.InputStream

// Importe sua classe Fruit aqui
// import com.example.yourapp.data.model.Fruit

class FruitViewModel(application: Application) : AndroidViewModel(application) {

    private val _fruits = MutableStateFlow<List<Fruit>>(emptyList())
    val fruits = _fruits.asStateFlow()

    private val _searchQuery = mutableStateOf("")
    val searchQuery = _searchQuery

    private val _isDarkTheme = MutableStateFlow(true) // Começa com tema escuro
    val isDarkTheme = _isDarkTheme.asStateFlow()

    private var allFruits: List<Fruit> = emptyList()

    init {
        loadFruitsFromJson()
    }

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            val filteredList = if (query.isBlank()) {
                allFruits
            } else {
                allFruits.filter {
                    it.Title.contains(query, ignoreCase = true) ||
                            it.Subtitle.contains(query, ignoreCase = true)
                }
            }
            _fruits.value = filteredList
        }
    }

    private fun loadFruitsFromJson() {
        viewModelScope.launch {
            try {
                val context = getApplication<Application>().applicationContext
                val inputStream: InputStream = context.assets.open("frutas.json")
                val jsonString = inputStream.bufferedReader().use { it.readText() }
                val fruitList = Json.decodeFromString<List<Fruit>>(jsonString)
                allFruits = fruitList
                _fruits.value = fruitList
            } catch (e: Exception) {
                // Trate o erro (ex: log, mensagem para o usuário)
                e.printStackTrace()
            }
        }
    }
}