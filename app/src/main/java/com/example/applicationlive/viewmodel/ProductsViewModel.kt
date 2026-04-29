package com.example.applicationlive.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applicationlive.data.model.Product
import com.example.applicationlive.data.remote.ProductsRepo
import com.example.applicationlive.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


@HiltViewModel
class ProductsViewModel @Inject constructor(val repo: ProductsRepo) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repo.getProducts().catch { e ->
                    _uiState.value = UiState.Error(e.message.toString())
                }.collect {
                    _uiState.value = UiState.Success(it)
                }
            }
        }
    }

    fun sort() {
        val prods = (uiState.value as UiState.Success<List<Product>>)
        val sortedProds = prods.data.sortedByDescending { it.discount }
        _uiState.value = UiState.Success(sortedProds)
    }
}