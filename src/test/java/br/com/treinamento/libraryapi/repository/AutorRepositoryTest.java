package br.com.treinamento.libraryapi.repository;

import br.com.treinamento.libraryapi.model.Autor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Test
    public void salvarTest() {
        Autor autor = new Autor();
        autor.setNome("Maria");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1960, 3, 15));

        var autorSalvo = repository.save(autor);
        System.out.println("autorSalvo = " + autorSalvo);
    }

    @Test
    public void atualizarTest(){
        var id = UUID.fromString("c870b7a0-2c21-47ee-b106-b29118f8065f");

        Optional<Autor> possivelAutor = repository.findById(id);

        if(possivelAutor.isPresent()){

            Autor autorEncontrado = possivelAutor.get();
            System.out.println("Dados do Autor:");
            System.out.println(autorEncontrado);

            autorEncontrado.setDataNascimento(LocalDate.of(1960, 1,30));
            repository.save(autorEncontrado);
        }
    }

    @Test
    public void listarTest() {
        List<Autor> lista = repository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countTest() {
        System.out.println("Contagem de autores = " + repository.count());
    }

    @Test
    public void deletePorIdTest() {
        var id =  UUID.fromString("c870b7a0-2c21-47ee-b106-b29118f8065f");
        repository.deleteById(id);
    }

    @Test
    public void deleteTest() {
        var id =  UUID.fromString("5927b2f3-8f10-467f-92d0-9452c7b84723");
        var maria = repository.findById(id).get();
        repository.delete(maria);
    }

}