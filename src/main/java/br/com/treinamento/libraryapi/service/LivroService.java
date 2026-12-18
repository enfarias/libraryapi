package br.com.treinamento.libraryapi.service;

import br.com.treinamento.libraryapi.model.Livro;
import br.com.treinamento.libraryapi.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository repository;

    public Livro salvar(Livro livro) {
        return repository.save(livro);
    }
    
}
