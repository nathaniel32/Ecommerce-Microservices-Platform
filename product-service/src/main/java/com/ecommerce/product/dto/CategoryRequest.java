
package com.ecommerce.product.dto;

import com.ecommerce.product.entity.Category.CategoryStatus;

public record CategoryRequest(
    String name,
    Long parentId,
    CategoryStatus status
) {}