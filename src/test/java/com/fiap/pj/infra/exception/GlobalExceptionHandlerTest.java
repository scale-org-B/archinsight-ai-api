package com.fiap.pj.infra.exception;

import com.fiap.pj.core.analise.exception.AnaliseDiagramaExceptions.AnaliseDiagramaNaoEncontradoException;
import com.fiap.pj.core.analise.exception.AnaliseDiagramaExceptions.TipoArquivoInvalidoException;
import com.fiap.pj.core.usuario.exception.UsuarioExceptions.UsuarioNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class GlobalExceptionHandlerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(new StubController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void deveRetornar422QuandoTipoArquivoInvalido() throws Exception {
        mockMvc.perform(get("/stub/tipo-arquivo-invalido"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.code").value(422))
                .andExpect(jsonPath("$.status").value("UNPROCESSABLE_ENTITY"))
                .andExpect(jsonPath("$.errors[0]").value(org.hamcrest.Matchers.containsString("application/pdf")));
    }

    @Test
    void deveRetornar404QuandoUsuarioNaoEncontrado() throws Exception {
        mockMvc.perform(get("/stub/usuario-nao-encontrado"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.status").value("NOT_FOUND"));
    }

    @Test
    void deveRetornar404QuandoAnaliseDiagramaNaoEncontrada() throws Exception {
        mockMvc.perform(get("/stub/analise-nao-encontrada"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(404))
                .andExpect(jsonPath("$.status").value("NOT_FOUND"))
                .andExpect(jsonPath("$.errors[0]").value("Analise Diagrama não encontrado."));
    }

    @Test
    void deveRetornar500QuandoExcecaoGenerica() throws Exception {
        mockMvc.perform(get("/stub/generica"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.code").value(500))
                .andExpect(jsonPath("$.status").value("INTERNAL_SERVER_ERROR"));
    }

    @Test
    void deveRetornarMensagemComTipoInformadoNaExcecaoDeArquivoInvalido() throws Exception {
        mockMvc.perform(get("/stub/tipo-arquivo-invalido"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors.length()").value(1))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @RestController
    static class StubController {

        @GetMapping("/stub/tipo-arquivo-invalido")
        void tipoArquivoInvalido() {
            throw new TipoArquivoInvalidoException("application/pdf");
        }

        @GetMapping("/stub/usuario-nao-encontrado")
        void usuarioNaoEncontrado() {
            throw new UsuarioNaoEncontradoException();
        }

        @GetMapping("/stub/analise-nao-encontrada")
        void analiseNaoEncontrada() {
            throw new AnaliseDiagramaNaoEncontradoException();
        }

        @GetMapping("/stub/generica")
        void genericaException() {
            throw new RuntimeException("Erro inesperado");
        }
    }
}
