
package com.ecommerce.product.dto;

import com.ecommerce.product.entity.Product.ProductStatus;

public record ProductRequest(
    Long categoryId,
    String name,
    String description,
    ProductStatus status
) {}