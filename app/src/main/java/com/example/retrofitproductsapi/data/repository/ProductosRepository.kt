package com.example.retrofitproductsapi.data.repository

import com.example.retrofitproductsapi.data.model.ProductoDto
import com.example.retrofitproductsapi.data.remote.ProductosApi

class ProductosRepository(private val api: ProductosApi) {
    suspend fun getProducts(): List<ProductoDto> =
        api.getProducts().results
}