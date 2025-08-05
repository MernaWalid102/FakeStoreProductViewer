package com.example.fakestoreproductviewer.network

import retrofit2.http.GET
import com.example.fakestoreproductviewer.model.Product

interface FakeStoreApi {
    @GET("products")
    suspend fun getProducts(): List<Product>
}
