package br.com.gabrielfigueiredol.api_products.api

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.AddProductsQuantityDTO
import br.com.gabrielfigueiredol.api_products.dto.BuyDTO
import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.dto.UpdateProductDTO
import br.com.gabrielfigueiredol.api_products.service.ProductService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody

@RestController
@RequestMapping("/products")
class ProductApi(private val productService: ProductService) {
    @PostMapping
    fun create(@RequestBody @Valid productDTO: CreateProductDTO): ResponseEntity<String> {
        val id = productService.create(productDTO)
        return ResponseEntity.status(HttpStatus.CREATED).body(id)
    }

    @GetMapping
    fun getAll(): ResponseEntity<List<Product>> {
        val productsList = productService.getAll()
        return ResponseEntity.status(HttpStatus.OK).body(productsList)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: String): ResponseEntity<Product> {
        val product = productService.getById(id)
        return ResponseEntity.status(HttpStatus.OK).body(product)
    }

    @DeleteMapping("/{id}")
    fun deleteById(@PathVariable id: String): ResponseEntity<Void> {
        productService.deleteById(id)
        return ResponseEntity.noContent().build()
    }

    @PatchMapping("/{id}")
    fun update(@PathVariable id: String, @Valid @RequestBody productDTO: UpdateProductDTO): ResponseEntity<Product> {
        val product = productService.update(id, productDTO)
        return ResponseEntity.status(HttpStatus.OK).body(product)
    }

    @PatchMapping("/buy")
    fun buy(@RequestBody buyList: List<BuyDTO>): ResponseEntity<Void> {
        productService.buy(buyList)
        return ResponseEntity.noContent().build()
    }

    @PatchMapping("/add")
    fun addProductQuantity(@Valid @RequestBody productDTO: AddProductsQuantityDTO): ResponseEntity<Product> {
        val product = productService.addProductsQuantity(productDTO)
        return ResponseEntity.status(HttpStatus.OK).body(product)
    }
}