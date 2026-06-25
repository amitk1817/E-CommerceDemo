package com.amit.ecommerceDemo.viewmodels

import androidx.lifecycle.ViewModel
import com.amit.ecommerceDemo.models.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        val offers = listOf(
            "https://picsum.photos/id/1/800/400",
            "https://picsum.photos/id/10/800/400",
            "https://picsum.photos/id/20/800/400",
            "https://picsum.photos/id/30/800/400",
            "https://picsum.photos/id/40/800/400"
        )

        val products = listOf(
            Product(1, "Wireless Headphones", "$99.99", "https://picsum.photos/id/26/200/200"),
            Product(2, "Apple Laptop", "$149.50", "https://picsum.photos/id/48/200/200"),
            Product(3, "Leather Wallet", "$25.00", "https://picsum.photos/id/60/200/200"),
            Product(4, "Bluetooth Speaker", "$59.99", "https://picsum.photos/id/80/200/200"),
            Product(5, "Running Shoes", "$120.00", "https://picsum.photos/id/103/200/200"),
            Product(6, "Laptop Bag", "$45.00", "https://picsum.photos/id/119/200/200"),
            Product(7, "Coffee Mug", "$12.99", "https://picsum.photos/id/160/200/200"),
            Product(8, "Desk Lamp", "$34.50", "https://picsum.photos/id/201/200/200"),
            Product(9, "Backpack", "$75.00", "https://picsum.photos/id/250/200/200"),
            Product(10, "Sunglasses", "$55.00", "https://picsum.photos/id/280/200/200")
        )

        _uiState.value = HomeUiState(offers = offers, recommendedProducts = products)
    }

    fun selectProduct(product: Product?) {
        _uiState.value = _uiState.value.copy(selectedProduct = product)
    }
}

data class HomeUiState(
    val offers: List<String> = emptyList(),
    val recommendedProducts: List<Product> = emptyList(),
    val selectedProduct: Product? = null,
    val isLoading: Boolean = false
)
