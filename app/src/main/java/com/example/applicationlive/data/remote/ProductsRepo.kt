package com.example.applicationlive.data.remote

import com.example.applicationlive.data.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductsRepo @Inject constructor(val networkInterface: NetworkInterface) {

    fun getProducts(limit: Int = 20, skip: Int = 0): Flow<List<Product>> {
        return flow {
            emit(networkInterface.getProducts(limit, skip).products)
        }
    }
}