package br.com.professorrodrigo.fiesccase.service;

import br.com.professorrodrigo.fiesccase.dto.CategoryDTO;
import br.com.professorrodrigo.fiesccase.exception.ResourceNotFoundException;
import br.com.professorrodrigo.fiesccase.mapper.CategoryMapper;
import br.com.professorrodrigo.fiesccase.model.Category;
import br.com.professorrodrigo.fiesccase.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryDTO create(CategoryDTO dto) {
        Category c = CategoryMapper.toEntity(dto);
        c.setId(null);
        Category saved = categoryRepository.save(c);
        return CategoryMapper.toDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll().stream().map(CategoryMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public Category findEntityById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: " + id));
    }

    @Transactional(readOnly = true)
    public CategoryDTO findById(Long id) {
        return CategoryMapper.toDTO(findEntityById(id));
    }

    public CategoryDTO update(Long id, CategoryDTO dto) {
        Category c = findEntityById(id);
        c.setName(dto.name());
        c.setDescription(dto.description());
        return CategoryMapper.toDTO(categoryRepository.save(c));
    }

    public void delete(Long id) {
        Category c = findEntityById(id);
        categoryRepository.delete(c);
    }
}
