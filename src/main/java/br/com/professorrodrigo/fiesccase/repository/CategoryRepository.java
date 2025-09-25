package br.com.professorrodrigo.fiesccase.repository;

import br.com.professorrodrigo.fiesccase.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByNameIgnoreCase(String name);
}
