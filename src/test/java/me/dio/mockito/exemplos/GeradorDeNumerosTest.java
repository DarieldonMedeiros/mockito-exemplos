package me.dio.mockito.exemplos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.Mockito.anyInt;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class GeradorDeNumerosTest {

    @Test
    void testaGeracaoComTamanhoDefinido(){

        List<Integer> integers;
        try (MockedStatic<GeradorDeNumeros> gerador = Mockito.mockStatic(GeradorDeNumeros.class)) {

            integers = List.of(1, 2, 3, 4, 5, 6, 7, 8);

            gerador.when(() -> GeradorDeNumeros.geraNumerosAleatorios(anyInt()))
                    .thenReturn(integers);
           assertEquals(integers, GeradorDeNumeros.geraNumerosAleatorios(8));
        }
    }

    @Test
    void testaGeracaoComTamanhoIndefinido(){

        List<Integer> integers;
        try (MockedStatic<GeradorDeNumeros> gerador = Mockito.mockStatic(GeradorDeNumeros.class)){

            integers = List.of(10, 9, 8, 6);

            gerador.when(GeradorDeNumeros::geraNumerosAleatorios).thenReturn(integers);

            assertEquals(integers, GeradorDeNumeros.geraNumerosAleatorios());
        }
    }

}
