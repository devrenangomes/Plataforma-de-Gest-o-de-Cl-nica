package com.clinica.models;

import java.time.LocalDateTime;

import com.clinica.models.enums.TipoAtendimento;

public class Consulta extends Atendimento{

    public Consulta(Paciente paciente, Profissional profissional, LocalDateTime dataHora, TipoAtendimento tipo) {
        super(paciente, profissional, dataHora, tipo);
    }

    @Override
    public double calcularValor() {
        double base = getProfissional().getValor_consulta();

        if (getPaciente().isConvenio() != true) {
            return base * 0.7; // convênio paga 70%
        }

        return base;
    }
    
}
