package br.com.treinamento.libraryapi.controller.dto;

import br.com.treinamento.libraryapi.model.Autor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record AutorDTO(
        UUID id,
        @NotBlank(message = "campo obrigatório")
        @Size(min = 3, max = 100, message = "Campo 'Nome' deve possuir de 3 até 100 caracteres")
        String nome,
        @NotNull(message = "campo obrigatório")
        @Past(message = "Data de Nascimento não pode ser uma data futura")
        LocalDate dataNascimento,
        @NotBlank(message = "campo obrigatório")
        @Size(min = 3, max = 50, message = "Campo 'Nacionalidade' deve possuir de 3 até 50 caracteres")
        String nacionalidade
) {

    public Autor mapearParaAutor() {
        Autor autor = new Autor();
        autor.setNome(this.nome);
        autor.setDataNascimento(this.dataNascimento);
        autor.setNacionalidade(this.nacionalidade);
        return autor;
    }
}