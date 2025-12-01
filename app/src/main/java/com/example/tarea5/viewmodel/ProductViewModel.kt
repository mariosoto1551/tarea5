package com.example.tarea5.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products
    private val _selectedProduct = MutableLiveData<Product?>()
    val selectedProduct: LiveData<Product?> = _selectedProduct
    init {
        loadProducts()
    }
    private fun loadProducts() {
        _products.value = listOf(
            Product(
                name = "Laptop HP Pavilion",
                price = 899.99,
                description = "Laptop de alto rendimiento con procesador Intel Core i7, 16GB RAM, SSD de 512GB. Ideal para trabajo y entretenimiento."
            ),
            Product(
                name = "Mouse Logitech MX Master 3",
                price = 99.99,
                description = "Mouse ergonómico inalámbrico con precisión avanzada, botones personalizables y batería de larga duración."
            ),
            Product(
                name = "Teclado Mecánico Corsair K95",
                price = 179.99,
                description = "Teclado mecánico RGB con switches Cherry MX, reposamuñecas acolchado y teclas macro programables."
            ),
            Product(
                name = "Monitor LG UltraWide 34''",
                price = 449.99,
                description = "Monitor curvo ultrawide de 34 pulgadas, resolución 2K, panel IPS con HDR10 y 144Hz de frecuencia de actualización."
            ),
            Product(
                name = "Audífonos Sony WH-1000XM5",
                price = 399.99,
                description = "Audífonos inalámbricos con cancelación de ruido líder en la industria, 30 horas de batería y audio de alta resolución."
            ),
            Product(
                name = "Webcam Logitech C920",
                price = 79.99,
                description = "Webcam Full HD 1080p con enfoque automático, corrección de luz HD y micrófono estéreo integrado."
            ),
            Product(
                name = "SSD Samsung 970 EVO 1TB",
                price = 129.99,
                description = "Unidad de estado sólido NVMe M.2 con velocidades de lectura de hasta 3,500 MB/s, ideal para gaming y edición."
            ),
            Product(
                name = "Silla Gaming DXRacer",
                price = 299.99,
                description = "Silla ergonómica para gaming con soporte lumbar ajustable, reposabrazos 4D y reclinación de hasta 135 grados."
            )
        )
    }
    fun onProductSelected(product: Product) {
        _selectedProduct.value = product
    }

    fun clearSelection() {
        _selectedProduct.value = null
    }
    override fun onCleared() {
        super.onCleared()
    }
}