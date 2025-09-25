package br.com.professorrodrigo.fiesccase.mapper;

import br.com.professorrodrigo.fiesccase.dto.CategoryDTO;
import br.com.professorrodrigo.fiesccase.model.Category;

public class CategoryMapper {
    public static CategoryDTO toDTO(Category c) {
        if (c == null) return null;
        return new CategoryDTO(c.getId(), c.getName(), c.getDescription());
    }

    public static Category toEntity(CategoryDTO dto) {
        if (dto == null) return null;
        return Category.builder()
                .id(dto.id())
                .name(dto.name())
                .description(dto.description())
                .build();
    }
}
