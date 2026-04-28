package amaro.br.teste;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PessoaServiceTest {

    @Test
    void deveFiltrarApenasMulheres() {
        PessoaService service = new PessoaService();

        List<Pessoa> pessoas = Arrays.asList(
                new Pessoa("Maria", "F"),
                new Pessoa("João", "M"),
                new Pessoa("Ana", "F"),
                new Pessoa("Carlos", "M")
        );

        List<Pessoa> resultado = service.filtrarMulheres(pessoas);

        // garante que só tem mulheres
        assertTrue(
                resultado.stream().allMatch(p -> p.getSexo().equalsIgnoreCase("F"))
        );

        // garante quantidade correta
        assertEquals(2, resultado.size());
    }
}