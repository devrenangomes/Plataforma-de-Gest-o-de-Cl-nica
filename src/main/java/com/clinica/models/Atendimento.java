package com.clinica.models;

import com.clinica.interfaces.Faturavel;
import com.clinica.models.enums.StatusAgendamento;
import com.clinica.models.enums.TipoAtendimento;
import java.time.LocalDateTime;

public abstract class Atendimento implements Faturavel {

    private static int contadorId = 1;

    private int id;
    private Paciente paciente;
    private Profissional profissional;
    private LocalDateTime dataHora;
    private StatusAgendamento status;
    private TipoAtendimento tipo;

    public Atendimento(Paciente paciente, Profissional profissional, LocalDateTime dataHora, TipoAtendimento tipo) {
        this.id = contadorId++;
        this.paciente = paciente;
        this.profissional = profissional;
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.status = StatusAgendamento.AGENDADO;
    }

    // Cada subclasse define sua regra de cobrança
    @Override
    public abstract double calcularValor();
}
