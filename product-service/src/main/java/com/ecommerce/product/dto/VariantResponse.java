
package com.ecommerce.product.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Map;

import com.ecommerce.product.entity.ProductVariant.VariantStatus;

public record VariantResponse(
    Long id,
    Long productId,
    String sku,
    String name,
    String description,
    BigDecimal price,
    Integer stock,
    Integer weightGram,
    Integer lengthCm,
    Integer widthCm,
    Integer heightCm,
    String[] productImages,
    Map<String, Object> attributes,
    VariantStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}