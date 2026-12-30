package com.fiap.pj.core.analise.exception;

public class AnaliseDiagramaExceptions {
    private AnaliseDiagramaExceptions() {
    }

    public static class AnaliseDiagramaNaoEncontradoException extends RuntimeException {
        public AnaliseDiagramaNaoEncontradoException() {
            super("Analise Diagrama não encontrado.");
        }
    }

    public static class TipoArquivoInvalidoException extends RuntimeException {
        public TipoArquivoInvalidoException(String tipoConteudo) {
            super("Tipo de arquivo não suportado: '%s'. São aceitos apenas imagens (PNG, JPG, GIF, WEBP, SVG) ou arquivos draw.io (.drawio, .xml).".formatted(tipoConteudo));
        }
    }

}

