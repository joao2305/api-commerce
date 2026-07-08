package com.ecommerce.api_commerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.api_commerce.entity.Categoria;
import com.ecommerce.api_commerce.exception.RecursoNaoEncontradoException;
import com.ecommerce.api_commerce.repository.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public Categoria salvar(Categoria categoria){
        return categoriaRepository.save(categoria);
    }
    public Categoria update(Long id, Categoria categoria){
        Categoria categoriaExistente = listarPorId(id);

        categoriaExistente.setNome(categoria.getNome());
        categoriaExistente.setDescricao(categoria.getDescricao());

        return categoriaRepository.save(categoriaExistente);
    }
    
    public void deletar(Long id){
        categoriaRepository.deleteById(id);
    }

    public List<Categoria> listar(){
        return categoriaRepository.findAll();
    }

    public Categoria listarPorId(Long id) {
        return categoriaRepository.findById(id)
            .orElseThrow(()-> new RecursoNaoEncontradoException("Categoria não encontrada."));
    }
}
