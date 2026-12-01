
package com.ecommerce.product.dto;

public record ProductResponse(
    Long id,
    Long categoryId,
    String categoryName
) {}