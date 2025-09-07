package br.com.gabrielfigueiredol.api_products.api

import br.com.gabrielfigueiredol.api_products.dto.CreateProductDTO
import br.com.gabrielfigueiredol.api_products.service.ProductService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody

@RestController
@RequestMapping("/products")
class ProductApi(private val productService: ProductService) {
    @PostMapping
    fun create(@RequestBody productDTO: CreateProductDTO): ResponseEntity<String> {
        val id = productService.create(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }
}