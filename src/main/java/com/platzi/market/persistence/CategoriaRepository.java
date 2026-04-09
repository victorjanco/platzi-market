package com.platzi.market.persistence;

import com.platzi.market.application.port.out.CategoryPersistencePort;
import com.platzi.market.domain.Category;
import com.platzi.market.persistence.crud.CategoriaCrudRepository;
import com.platzi.market.persistence.entity.Categoria;
import com.platzi.market.persistence.mapper.CategoryMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class CategoriaRepository implements CategoryPersistencePort {
    private final CategoriaCrudRepository categoriaCrudRepository;
    private final CategoryMapper mapper;

    public CategoriaRepository(CategoriaCrudRepository categoriaCrudRepository, CategoryMapper mapper) {
        this.categoriaCrudRepository = categoriaCrudRepository;
        this.mapper = mapper;
    }
    @Override
    public List<Category> getAll() {
        List<Categoria> categorias = (List<Categoria>) categoriaCrudRepository.findAll();
        return mapper.toCategorys(categorias);
    }

    @Override
    public Optional<Category> getCategory(int categoryId) {
        Optional<Categoria> opteionalCategoria = categoriaCrudRepository.findById(categoryId);
        return opteionalCategoria.map(categoria -> mapper.toCategory(categoria));
    }

    @Override
    public Category save(Category category) {
        Categoria categoria = categoriaCrudRepository.save(mapper.toCategoria(category));
        return mapper.toCategory(categoria);
    }

    @Override
    public void delete(int categoryId) {
        categoriaCrudRepository.deleteById(categoryId);
    }
}
