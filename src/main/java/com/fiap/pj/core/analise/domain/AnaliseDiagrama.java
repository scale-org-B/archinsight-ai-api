package com.fiap.pj.core.analise.domain;


import com.fiap.pj.core.analise.domain.vo.Arquivo;
import com.fiap.pj.core.util.DateTimeUtils;
import lombok.Getter;

import java.time.ZonedDateTime;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Getter
public class AnaliseDiagrama {

    UUID id;
    Arquivo arquivo;
    StatusProcessamento status;
    String descricao;
    String motivo;
    String resultado;
    ZonedDateTime dataCriacao;
    ZonedDateTime dataAtualizacao;

    public AnaliseDiagrama(UUID id, String descricao, Arquivo arquivo, StatusProcessamento status) {
        this(id, descricao, arquivo, status, DateTimeUtils.getNow(), DateTimeUtils.getNow(), null, null);
    }

    public AnaliseDiagrama(UUID id, String descricao, Arquivo arquivo, StatusProcessamento status, ZonedDateTime dataCriacao,
                           ZonedDateTime dataAtualizacao, String motivo, String resultado) {
        this.id = requireNonNull(id);
        this.descricao = descricao;
        this.arquivo = requireNonNull(arquivo);
        this.status = requireNonNull(status);
        this.dataCriacao = requireNonNull(dataCriacao);
        this.dataAtualizacao = requireNonNull(dataAtualizacao);
        this.motivo = motivo;
        this.resultado = resultado;
    }

    public void atualizarStatus(StatusProcessamento status, String motivo, String resultado) {
        this.status = status;
        this.motivo = motivo;
        this.resultado = resultado;
    }
}
