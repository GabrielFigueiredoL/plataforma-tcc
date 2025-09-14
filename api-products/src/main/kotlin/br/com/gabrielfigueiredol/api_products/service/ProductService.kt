package br.com.gabrielfigueiredol.api_products.service

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.dto.UpdateProductDTO
import br.com.gabrielfigueiredol.api_products.exceptions.ProductNotFoundException
import br.com.gabrielfigueiredol.api_products.repository.IProductRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import kotlin.time.DurationUnit
import kotlin.time.measureTime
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

    fun getAll(): List<Product> {
        val (productsList, timeTaken) = measureTimedValue {
            val productsList = productRepository.getAll()
            productsList
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        logger.info("Get all products in $time")

        return productsList
    }

    fun getById(productId: String): Product {
        val (product, timeTaken) = measureTimedValue {
            val product = productRepository.getById(productId)
            product
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        if (product == null) {
            logger.info("Get product in $time with id: $productId not found")
            throw ProductNotFoundException("Produto não encontrado")
        }

        logger.info("Get product in $time with id: $productId")
        return product
    }

    @Transactional
    fun deleteById(productId: String) {
        val timeTaken = measureTime {
            this.getById(productId)
            productRepository.delete(productId)
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        logger.info("[TRANSACTIONAL] Deleted product in time $time with id: $productId")
    }

    @Transactional
    fun update(productId: String, productDTO: UpdateProductDTO): Product {
        val (updatedProduct, timeTaken) = measureTimedValue {
            val product = this.getById(productId)
            val updateProductCopy = product.copy(
                name = productDTO.name?: product.name,
                description = productDTO.description?: product.description,
                price = productDTO.price?.takeIf { it > BigDecimal.ZERO } ?: product.price,
                quantity = productDTO.quantity?.takeIf { it > 0 } ?: product.quantity,
            )

            val updatedProduct = productRepository.update(updateProductCopy)
            updatedProduct
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        logger.info("[TRANSACTIONAL] Updated product in time $time with id: $productId")
        return updatedProduct
    }
}