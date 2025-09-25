package br.com.professorrodrigo.fiesccase.service;

import br.com.professorrodrigo.fiesccase.dto.ProductDTO;
import br.com.professorrodrigo.fiesccase.exception.ResourceNotFoundException;
import br.com.professorrodrigo.fiesccase.mapper.ProductMapper;
import br.com.professorrodrigo.fiesccase.model.Category;
import br.com.professorrodrigo.fiesccase.model.Product;
import br.com.professorrodrigo.fiesccase.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    public ProductDTO create(ProductDTO dto) {
        Category category = categoryService.findEntityById(dto.categoryId());
        Product p = ProductMapper.toEntity(dto, category);
        p.setId(null);
        Product saved = productRepository.save(p);
        return ProductMapper.toDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream().map(ProductMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public Product findEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        return ProductMapper.toDTO(findEntityById(id));
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = findEntityById(id);
        Category category = categoryService.findEntityById(dto.categoryId());
        ProductMapper.updateEntity(p, dto, category);
        return ProductMapper.toDTO(productRepository.save(p));
    }

    public void delete(Long id) {
        Product p = findEntityById(id);
        productRepository.delete(p);
    }

    @Transactional(readOnly = true)
    public List<ProductDTO> findByCategory(Long categoryId) {
        categoryService.findEntityById(categoryId);
        return productRepository.findByCategoryId(categoryId).stream().map(ProductMapper::toDTO).toList();
    }
}
