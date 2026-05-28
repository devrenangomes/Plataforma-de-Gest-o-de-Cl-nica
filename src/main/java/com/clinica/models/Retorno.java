package com.clinica.models;

import com.clinica.models.enums.TipoAtendimento;
import java.time.LocalDateTime;

public class Retorno extends Atendimento {

    private static final double DESCONTO_RETORNO = 0.5;

    public Retorno(Paciente paciente, Profissional profissional, LocalDateTime dataHora) {
        super(paciente, profissional, dataHora, TipoAtendimento.RETORNO);
    }

    @Override
    public double calcularValor() {
        return getProfissional().getValor_consulta() * DESCONTO_RETORNO;
    }
}
