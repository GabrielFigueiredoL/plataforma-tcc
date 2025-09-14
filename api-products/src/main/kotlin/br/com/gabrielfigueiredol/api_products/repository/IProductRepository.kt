package br.com.gabrielfigueiredol.api_products.repository

import br.com.gabrielfigueiredol.api_products.domain.Product

interface IProductRepository {
    fun create(product: Product)
    fun getById(id: String): Product?
    fun getAll(): List<Product>
    fun update(product: Product): Product
    fun delete(id: String): Boolean
}