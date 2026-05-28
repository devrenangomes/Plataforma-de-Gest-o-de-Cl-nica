package com.clinica.models;

import com.clinica.interfaces.Faturavel;
import com.clinica.models.enums.StatusAgendamento;
import com.clinica.models.enums.TipoAtendimento;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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


    @Override
    public abstract double calcularValor();

    @Override
    public void emitirResumoCobranca() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("=== RESUMO DE COBRANÇA ===");
        System.out.println("ATENDIMENTO: " + id);
        System.out.println("PACIENTE: " + paciente.getNome());
        System.out.println("ESPECIALIDADE: " + profissional.getEspecialidade());
        System.out.println("TIPO: " + tipo);
        System.out.println("DATA E HORA: " + dataHora.format(fmt));
    }

    public static int getContadorId() {
        return contadorId;
    }

    public static void setContadorId(int contadorId) {
        Atendimento.contadorId = contadorId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public StatusAgendamento getStatus() {
        return status;
    }

    public void setStatus(StatusAgendamento status) {
        this.status = status;
    }

    public TipoAtendimento getTipo() {
        return tipo;
    }

    public void setTipo(TipoAtendimento tipo) {
        this.tipo = tipo;
    };

}
