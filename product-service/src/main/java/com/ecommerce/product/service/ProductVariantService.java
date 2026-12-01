
package com.ecommerce.product.service;

import com.ecommerce.product.dto.*;
import com.ecommerce.product.entity.*;
import com.ecommerce.product.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductVariantService {

    private final ProductVariantRepository variantRepository;
    private final ProductRepository productRepository;

    public ProductVariantService(
        ProductVariantRepository variantRepository,
        ProductRepository productRepository
    ) {
        this.variantRepository = variantRepository;
        this.productRepository = productRepository;
    }

    public List<VariantResponse> findAll() {
        return variantRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public List<VariantResponse> findByProductId(Long productId) {
        return variantRepository.findByProductId(productId)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public VariantResponse findById(Long id) {
        return toResponse(getVariant(id));
    }

    public VariantResponse create(VariantRequest request) {
        ProductVariant variant = new ProductVariant();

        updateEntity(variant, request);

        return toResponse(variantRepository.save(variant));
    }

    public VariantResponse update(Long id, VariantRequest request) {
        ProductVariant variant = getVariant(id);

        updateEntity(variant, request);

        return toResponse(variantRepository.save(variant));
    }

    public void delete(Long id) {
        variantRepository.delete(getVariant(id));
    }

    private ProductVariant getVariant(Long id) {
        return variantRepository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Variant not found: " + id)
            );
    }

    private void updateEntity(
        ProductVariant variant,
        VariantRequest request
    ) {
        if (request.productId() == null ||
            request.sku() == null || request.sku().isBlank() ||
            request.name() == null || request.name().isBlank() ||
            request.price() == null ||
            request.price().signum() < 0) {
            throw new IllegalArgumentException(
                "Product, SKU, name and valid price are required"
            );
        }

        Product product = productRepository
            .findById(request.productId())
            .orElseThrow(() ->
                new RuntimeException("Product not found")
            );

        variant.setProduct(product);
        variant.setSku(request.sku());
        variant.setName(request.name());
        variant.setDescription(request.description());
        variant.setPrice(request.price());

        variant.setStock(request.stock() != null ? request.stock() : 0);
        variant.setWeightGram(
            request.weightGram() != null ? request.weightGram() : 0
        );
        variant.setLengthCm(
            request.lengthCm() != null ? request.lengthCm() : 0
        );
        variant.setWidthCm(
            request.widthCm() != null ? request.widthCm() : 0
        );
        variant.setHeightCm(
            request.heightCm() != null ? request.heightCm() : 0
        );

        variant.setProductImages(
            request.productImages() != null
                ? request.productImages() : new String[0]
        );

        variant.setAttributes(
            request.attributes() != null
                ? request.attributes() : java.util.Map.of()
        );

        if (request.status() != null) {
            variant.setStatus(
                ProductVariant.VariantStatus.valueOf(
                    request.status().toUpperCase()
                )
            );
        }
    }

    private VariantResponse toResponse(ProductVariant variant) {
        return new VariantResponse(
            variant.getId(),
            variant.getProduct().getId(),
            variant.getSku(),
            variant.getName(),
            variant.getDescription(),
            variant.getPrice(),
            variant.getStock(),
            variant.getWeightGram(),
            variant.getLengthCm(),
            variant.getWidthCm(),
            variant.getHeightCm(),
            variant.getProductImages(),
            variant.getAttributes(),
            variant.getStatus().name(),
            variant.getCreatedAt(),
            variant.getUpdatedAt()
        );
    }
}