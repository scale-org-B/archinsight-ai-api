package com.fiap.pj.core.analise.domain.event;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.UUID;

public record AnaliseDiagramaConcluidaEvent(ResultadoAnalise resultado) {

    public record ResultadoAnalise(
            UUID id,
            List<Componente> components,
            List<Conexao> connections,
            List<Risco> risks,
            List<Recomendacao> recommendations
    ) {}

    public record Componente(
            String name,
            String type,
            String description
    ) {}

    public record Conexao(
            String from,
            String to,
            String protocol,
            String description
    ) {}

    public record Risco(
            String severity,
            String description,
            @JsonProperty("affected_components") List<String> affectedComponents
    ) {}

    public record Recomendacao(
            String priority,
            String description,
            @JsonProperty("related_risk") String relatedRisk
    ) {}
}
