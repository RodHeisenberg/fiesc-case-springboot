package br.com.professorrodrigo.fiesccase.mapper;

import br.com.professorrodrigo.fiesccase.dto.ProductDTO;
import br.com.professorrodrigo.fiesccase.model.Category;
import br.com.professorrodrigo.fiesccase.model.Product;

public class ProductMapper {
    public static ProductDTO toDTO(Product p) {
        if (p == null) return null;
        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getCreatedAt(),
                p.getCategory() != null ? p.getCategory().getId() : null
        );
    }

    public static Product toEntity(ProductDTO dto, Category category) {
        if (dto == null) return null;
        return Product.builder()
                .id(dto.id())
                .name(dto.name())
                .description(dto.description())
                .price(dto.price())
                .category(category)
                .build();
    }

    public static void updateEntity(Product p, ProductDTO dto, Category category) {
        p.setName(dto.name());
        p.setDescription(dto.description());
        p.setPrice(dto.price());
        p.setCategory(category);
    }
}
