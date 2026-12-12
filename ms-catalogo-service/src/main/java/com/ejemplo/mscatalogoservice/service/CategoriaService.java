package com.ejemplo.mscatalogoservice.service;

import com.ejemplo.mscatalogoservice.entity.Categoria;
import java.util.List;
import java.util.Optional;

/**
 * Contrato de servicio para la gestión de categorías del catálogo.
 */
public interface CategoriaService {

    List<Categoria> listar();

    Optional<Categoria> buscarPorId(Integer id);

    Categoria guardar(Categoria categoria);

    Optional<Categoria> actualizar(Integer id, Categoria categoria);

    boolean eliminar(Integer id);
}
