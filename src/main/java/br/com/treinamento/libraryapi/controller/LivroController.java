package br.com.treinamento.libraryapi.controller;

import br.com.treinamento.libraryapi.controller.dto.CadastroLivroDTO;
import br.com.treinamento.libraryapi.controller.dto.ErroResposta;
import br.com.treinamento.libraryapi.controller.mappers.LivroMapper;
import br.com.treinamento.libraryapi.exceptions.RegistroDuplicadoException;
import br.com.treinamento.libraryapi.model.Livro;
import br.com.treinamento.libraryapi.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
public class LivroController implements GenericController {

    private final LivroService service;
    private final LivroMapper mapper;

    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid CadastroLivroDTO dto){
        try {
            // mapear dto para entidade
            Livro livro = mapper.toEntity(dto);

            // enviar a entidade para o serviço validar e salvar na base
            service.salvar(livro);

            // criar url para acesso aos dados do livro
            var url = gerarHeaderLocation(livro.getId());

            // retornar codigo created com header location
            return ResponseEntity.created(url).build();
        } catch (RegistroDuplicadoException e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }

}
