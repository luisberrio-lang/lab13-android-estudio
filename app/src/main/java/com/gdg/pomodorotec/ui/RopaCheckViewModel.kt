package com.gdg.pomodorotec.ui

import androidx.lifecycle.ViewModel
import com.gdg.pomodorotec.data.RopaCheckDataSource
import com.gdg.pomodorotec.model.ClothingItem
import com.gdg.pomodorotec.model.Store
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class RopaCheckUiState(
    val query: String = "",
    val selectedCategory: String? = null,
    val products: List<ClothingItem> = RopaCheckDataSource.products,
    val stores: List<Store> = RopaCheckDataSource.stores,
    val favoriteIds: Set<Int> = emptySet()
) {
    val visibleProducts: List<ClothingItem>
        get() = products.filter { item ->
            val matchesText = query.isBlank() ||
                item.name.contains(query, ignoreCase = true) ||
                item.category.contains(query, ignoreCase = true) ||
                item.storeName.contains(query, ignoreCase = true)
            val matchesCategory = selectedCategory == null || item.category == selectedCategory
            matchesText && matchesCategory
        }

    val bestVisibleProductId: Int?
        get() = visibleProducts.minByOrNull { it.price }?.id

    val favoriteProducts: List<ClothingItem>
        get() = products.filter { it.id in favoriteIds }
}

class RopaCheckViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RopaCheckUiState())
    val uiState: StateFlow<RopaCheckUiState> = _uiState.asStateFlow()

    fun updateQuery(query: String) {
        _uiState.update { it.copy(query = query) }
    }

    fun selectCategory(category: String?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun toggleFavorite(itemId: Int) {
        _uiState.update { state ->
            val favorites = if (itemId in state.favoriteIds) {
                state.favoriteIds - itemId
            } else {
                state.favoriteIds + itemId
            }
            state.copy(favoriteIds = favorites)
        }
    }

    fun getProduct(itemId: Int): ClothingItem? {
        return _uiState.value.products.firstOrNull { it.id == itemId }
    }
}
