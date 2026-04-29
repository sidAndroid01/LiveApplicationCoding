package com.example.applicationlive.data.remote

import com.example.applicationlive.data.model.ProductResponse
import kotlinx.coroutines.flow.Flow
import retrofit2.http.GET
import retrofit2.http.Query

interface NetworkInterface {

    @GET("/products")
    suspend fun getProducts(@Query("limit") limit: Int,
                            @Query("skip") skip: Int,
                            ): ProductResponse
}