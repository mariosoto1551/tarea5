package com.example.tarea5.View

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tarea5.viewmodel.ProductViewModel
import com.example.tarea5.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding


    private val viewModel: ProductViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.recyclerViewProducts.layoutManager = LinearLayoutManager(this)
        setupObservers()
    }


    private fun setupObservers() {

        viewModel.products.observe(this) { productList ->
            productList?.let { products ->
                binding.recyclerViewProducts.adapter = ProductAdapter(products) { selectedProduct ->
                    viewModel.onProductSelected(selectedProduct)
                }
            }
        }


        viewModel.selectedProduct.observe(this) { product ->
            if (product != null) {
                binding.etProductDescription.setText(product.description)
            } else {
                binding.etProductDescription.setText("")
                binding.etProductDescription.hint = "Selecciona un producto para ver su descripción"
            }
        }


    }


}