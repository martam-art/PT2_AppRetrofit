package com.example.retrofitproductsapi.data.remote

import com.example.retrofitproductsapi.data.model.PagedResponse
import com.example.retrofitproductsapi.data.model.ProductoDto
import retrofit2.http.GET

interface ProductosApi {

    @GET("products")
    suspend fun getProducts(): PagedResponse<ProductoDto>
}