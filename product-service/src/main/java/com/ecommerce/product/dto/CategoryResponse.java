
package com.ecommerce.product.dto;

import com.ecommerce.product.entity.Category.CategoryStatus;

public record CategoryResponse(
    Long id,
    String name,
    Long parentId,
    CategoryStatus status
) {}