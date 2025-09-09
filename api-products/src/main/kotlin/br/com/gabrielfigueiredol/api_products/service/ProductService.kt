package br.com.gabrielfigueiredol.api_products.service

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.repository.IProductRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import kotlin.time.DurationUnit
import kotlin.time.measureTimedValue

@Service
class ProductService(private val productRepository: IProductRepository) {
    companion object {
        private val logger: Logger = LoggerFactory.getLogger(ProductService::class.java)
    }

    @Transactional
    fun create(productDTO: CreateProductDTO): String {
        val (product, timeTaken) = measureTimedValue {
            val product = Product(
                name = productDTO.name,
                description = productDTO.description,
                price = productDTO.price,
                quantity = productDTO.quantity
            )

            productRepository.create(product)

            product
        }
        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)
        logger.info("[TRANSACTIONAL] Product created in $time with id: ${product.id}")
        return product.id
    }
}