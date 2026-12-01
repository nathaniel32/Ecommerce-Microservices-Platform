
package com.ecommerce.product.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Map;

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
    String status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}