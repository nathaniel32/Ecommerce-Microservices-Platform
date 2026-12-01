
package com.ecommerce.product.dto;

import java.time.OffsetDateTime;

import com.ecommerce.product.entity.Product.ProductStatus;

public record ProductResponse(
    Long id,
    Long categoryId,
    String categoryName,
    String name,
    String description,
    ProductStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}