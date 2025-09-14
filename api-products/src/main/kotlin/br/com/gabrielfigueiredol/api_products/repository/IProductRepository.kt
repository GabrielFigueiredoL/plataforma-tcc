package br.com.gabrielfigueiredol.api_products.repository

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.BuyDTO

interface IProductRepository {
    fun create(product: Product)
    fun getById(id: String): Product?
    fun getAll(): List<Product>
    fun update(product: Product): Product
    fun delete(id: String): Boolean
    fun buy(product: BuyDTO): Boolean
    fun addQuantity(productId: String, quantity: Int): Boolean
}