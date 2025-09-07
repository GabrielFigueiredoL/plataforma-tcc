package br.com.gabrielfigueiredol.api_products.service

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.repository.IProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProductService(private val productRepository: IProductRepository) {
    @Transactional
    fun create(productDTO: CreateProductDTO): String {
        val product = Product(
            name = productDTO.name,
            description = productDTO.description,
            price = productDTO.price,
            quantity = productDTO.quantity
        )

        productRepository.create(product)
        return product.id
    }
}