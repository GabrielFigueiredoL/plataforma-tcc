package br.com.gabrielfigueiredol.api_products.service

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.AddProductsQuantityDTO
import br.com.gabrielfigueiredol.api_products.dto.BuyDTO
import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.dto.UpdateProductDTO
import br.com.gabrielfigueiredol.api_products.exceptions.FailedBuyException
import br.com.gabrielfigueiredol.api_products.exceptions.FailedToAddQuantityException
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
            throw ProductNotFoundException("Produto não encontrado com id $productId")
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
            )

            val updatedProduct = productRepository.update(updateProductCopy)
            updatedProduct
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        logger.info("[TRANSACTIONAL] Updated product in time $time with id: $productId")
        return updatedProduct
    }

    @Transactional
    fun buy(productList: List<BuyDTO>) {
        val timeTaken = measureTime {
            for (product in productList) {
                val buyProduct = this.getById(product.id)
                if (!buyProduct.isActive) {
                    throw FailedBuyException("Produto com id ${product.id} não está disponivel para compra")
                }

                if (!productRepository.buy(product)) {
                    throw FailedBuyException("Falha ao comprar produto com id ${product.id}, estoque insuficiente")
                }
            }
        }

        val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

        logger.info("[TRANSACTIONAL] Buy product(s) in time $time with products [${productList.joinToString { "id: ${it.id} qtd: ${it.quantity}" }}]")
    }

    @Transactional
    fun addProductsQuantity(dto: AddProductsQuantityDTO): Product {
        val (isUpdated, timeTaken) = measureTimedValue {
            this.getById(dto.id)
            val isUpdated = productRepository.addQuantity(dto.id, dto.quantity)
            isUpdated
        }

        if (isUpdated) {
            val product = this.getById(dto.id)
            val time = timeTaken.toString(DurationUnit.MILLISECONDS, 2)

            logger.info("[TRANSACTIONAL] Add ${dto.quantity} to product in time $time with id: ${dto.id}")
            return product
        } else {
            throw FailedToAddQuantityException("Erro ao adicionar estoque")
        }
    }
}