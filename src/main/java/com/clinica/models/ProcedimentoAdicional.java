// src/main/java/com/clinica/model/ProcedimentoAdicional.java
package com.clinica.models;

import com.clinica.models.enums.TipoAtendimento;
import java.time.LocalDateTime;

public class ProcedimentoAdicional extends Atendimento {

    private String descricaoProcedimento;
    private double valorProcedimento;

    public ProcedimentoAdicional(Paciente paciente, Profissional profissional, LocalDateTime dataHora, String descricao, double valor){
        super(paciente, profissional, dataHora, TipoAtendimento.PROCEDIMENTO_ADICIONAL);
        this.descricaoProcedimento = descricao;
        this.valorProcedimento = valor;
    }

    @Override
    public double calcularValor() {
        return getProfissional().getValor_consulta() + valorProcedimento;
    }

    @Override
    public void emitirResumoCobranca() {
        super.emitirResumoCobranca();
        System.out.println("DESCRIÇÃO: " +  descricaoProcedimento);
    }

    public String getDescricaoProcedimento() { return descricaoProcedimento; }
    public double getValorProcedimento() { return valorProcedimento; }
}
