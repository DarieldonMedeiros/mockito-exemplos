package me.dio.mockito.exemplos;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;


import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
public class CadastrarPessoaTest {

    @Mock
    private ApiDosCorreios apiDosCorreios;

    @InjectMocks
    private CadastrarPessoa cadastrarPessoa;

    @Test
    void cadastrarPessoa(){
        DadosLocalizacao dadosLocalizacao = new DadosLocalizacao("PI", "Piripiri", "Rua João Damasceno", "Mercadinho Santa Luzia", "Centro");

        Mockito.when(apiDosCorreios.buscaDadosComBaseNoCep(anyString())).thenReturn(dadosLocalizacao);

        Pessoa pessoa = cadastrarPessoa.cadastrarPessoa("Darieldon", "3632-509", LocalDate.of(1994, 11, 9), "64260-000");

        assertEquals("Darieldon", pessoa.getNome());
        assertEquals("3632-509", pessoa.getDocumento());
        assertEquals("PI", pessoa.getEndereco().getUf());
        assertEquals("Mercadinho Santa Luzia", pessoa.getEndereco().getComplemento());

    }

    @Test
    void lancarExceptionQuandoChamarApiDosCorreios(){

//        Mockito.when(apiDosCorreios.buscaDadosComBaseNoCep(anyString())).thenThrow(IllegalArgumentException.class);
        Mockito.doThrow(IllegalArgumentException.class)
                        .when(apiDosCorreios)
                                .buscaDadosComBaseNoCep(anyString());


        assertThrows(IllegalArgumentException.class, () -> cadastrarPessoa.cadastrarPessoa("Darieldon", "3632-509", LocalDate.of(1994, 11, 9), "64260-000"));

    }
}
