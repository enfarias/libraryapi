package br.com.treinamento.libraryapi.controller.mappers;

import br.com.treinamento.libraryapi.controller.dto.UsuarioDTO;
import br.com.treinamento.libraryapi.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    Usuario toEntity(UsuarioDTO dto);
}
