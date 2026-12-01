
package com.ecommerce.product.dto;

public record CategoryResponse(
    Long id,
    String name,
    Long parentId,
    String status
) {}