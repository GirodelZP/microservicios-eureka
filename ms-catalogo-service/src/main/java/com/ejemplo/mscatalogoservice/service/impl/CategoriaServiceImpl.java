package com.ejemplo.mscatalogoservice.service.impl;

import com.ejemplo.mscatalogoservice.entity.Categoria;
import com.ejemplo.mscatalogoservice.repository.CategoriaRepository;
import com.ejemplo.mscatalogoservice.service.CategoriaService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de categorías respaldada por JPA.
 */
@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaServiceImpl(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Categoria> listar() {
        return repository.findAll();
    }

    @Override
    public Optional<Categoria> buscarPorId(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }

    @Override
    public Optional<Categoria> actualizar(Integer id, Categoria categoria) {
        return repository.findById(id).map(existente -> {
            existente.setNombre(categoria.getNombre());
            return repository.save(existente);
        });
    }

    @Override
    public boolean eliminar(Integer id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
