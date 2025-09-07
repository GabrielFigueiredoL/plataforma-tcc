package br.com.gabrielfigueiredol.api_products.repository

import br.com.gabrielfigueiredol.api_products.domain.Product
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.RowMapper
import org.springframework.stereotype.Repository
import java.sql.ResultSet

@Repository
class ProductRepository (private val jdbcTemplate: JdbcTemplate) : IProductRepository {
    override fun create(product: Product) {
        jdbcTemplate.update(
            """
            INSERT INTO products 
            (id, name, description, price, quantity)
            VALUES (?, ?, ?, ?, ?)
            """.trimIndent(),
            product.id,
            product.name,
            product.description,
            product.price,
            product.quantity
        )
    }

    override fun getById(id: String): Product? {
        TODO("Not yet implemented")
    }

    override fun getAll(): List<Product> {
        TODO("Not yet implemented")
    }

    override fun update(product: Product) {
        TODO("Not yet implemented")
    }

    override fun delete(id: String) {
        TODO("Not yet implemented")
    }

    private val rowMapper = RowMapper { rs: ResultSet, _: Int ->
        Product(
            id = rs.getString("id"),
            name = rs.getString("name"),
            description = rs.getString("description"),
            price = rs.getBigDecimal("price"),
            quantity = rs.getInt("quantity"),
            createdAt = rs.getTimestamp("created_at")?.toLocalDateTime(),
            updatedAt = rs.getTimestamp("updated_at")?.toLocalDateTime()
        )
    }
}