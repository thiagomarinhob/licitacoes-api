package com.api.licitacoes.model.entity;

public class TenderEnums {

    public enum Modality {
        PREGAO,
        CONCORRENCIA,
        TOMADA_PRECOS,
        DISPENSA,
        INEXIGIBILIDADE
    }

    public enum Status {
        PROSPECCAO,
        ANALISE,
        PARTICIPANDO,
        HABILITADO,
        INABILITADO,
        RECURSO,
        ADJUDICADO,
        HOMOLOGADO,
        CONTRATADO,
        ENCERRADO
    }
}