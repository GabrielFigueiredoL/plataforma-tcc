package br.com.gabrielfigueiredol.api_products.repository

import br.com.gabrielfigueiredol.api_products.domain.Product
import br.com.gabrielfigueiredol.api_products.dto.BuyDTO
import br.com.gabrielfigueiredol.util.ProductMapper
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository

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
        val sql = """
            SELECT id, name, description, price, quantity, created_at, updated_at, is_active
            FROM products
            WHERE id = ?
    """.trimIndent()

        return jdbcTemplate.query(sql, { ps ->
            ps.setString(1, id)
        }) { rs, _ ->
            ProductMapper.fromResultSet(rs)
        }.firstOrNull()
    }
    override fun getAll(): List<Product> {
        val sql = """
            SELECT id, name, description, price, quantity, created_at, updated_at, is_active
            FROM products
    """.trimIndent()

        return jdbcTemplate.query(sql) { rs, _ ->
            ProductMapper.fromResultSet(rs)
        }
    }

    override fun update(product: Product): Product {
        val sql = """
            UPDATE products
            SET name = ?, description = ?, price = ?, quantity = ? WHERE id = ?
        """.trimIndent()

        jdbcTemplate.update(sql, product.name, product.description, product.price, product.quantity, product.id)

        return this.getById(product.id)!!
    }


    override fun delete(id: String): Boolean {
        val sql = """
            UPDATE products
            SET is_active = false, updated_at = NOW()
            WHERE id = ?
    """.trimIndent()

        return jdbcTemplate.update(sql, id) > 0
    }

    override fun buy(product: BuyDTO): Boolean {
        val sql = """
            UPDATE products
            SET quantity = quantity - ?
            WHERE id = ? AND quantity >= ?
        """.trimIndent()

        return jdbcTemplate.update(sql, product.quantity, product.id, product.quantity) > 0
    }

    override fun addQuantity(productId: String, quantity: Int): Boolean {
        val sql = """
            UPDATE products
            set quantity = quantity + ?
            WHERE id = ?
        """.trimIndent()

        return jdbcTemplate.update(sql, quantity, productId) > 0
    }
}