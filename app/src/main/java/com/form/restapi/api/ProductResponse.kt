package com.form.restapi.api

import com.form.restapi.model.Product

data class ProductResponse (
    val products: List<Product>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
