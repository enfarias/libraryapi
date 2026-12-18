package br.com.treinamento.libraryapi.controller.mappers;

import br.com.treinamento.libraryapi.controller.dto.AutorDTO;
import br.com.treinamento.libraryapi.model.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    // O @Mapping é opcional quando os campos têm o mesmo nome em origem e destino,
    // mas obrigatório quando source e target diferem (ex.: @Mapping(source = "campoOrigem", target = "campoDestino")).
    // Estas anotações abaixo são redundantes e podem ser removidas sem alterar o mapeamento:
    // @Mapping(source = "nome", target = "nome")
    // @Mapping(source = "dataNascimento", target = "dataNascimento")
    // @Mapping(source = "nacionalidade", target = "nacionalidade")
    Autor toEntity(AutorDTO dto);

    AutorDTO toDto(Autor autor);
}
