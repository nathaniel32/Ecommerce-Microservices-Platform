
package com.ecommerce.product.dto;

public record CategoryRequest(
    String name,
    Long parentId,
    String status
) {}