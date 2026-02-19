package com.example.retrofitproductsapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.material3.Surface

import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofitproductsapi.presentation.viewmodel.ProductosViewModel
import com.example.retrofitproductsapi.ui.screens.ProductosScreen
import com.example.retrofitproductsapi.ui.theme.RetrofitProductsApiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitProductsApiTheme {
                Surface() {
                    val vm: ProductosViewModel = viewModel()
                    ProductosScreen(vm)
                }
            }
        }
    }
}
