package model;

import util.Validacoes;

public class Aluno {

    private String nome;
    private int idade;
    private float notaFinal;

    public Aluno() {
    }

    public Aluno(String nome, int idade, float notaFinal) {
        setNome(nome);
        setIdade(idade);
        setNotaFinal(notaFinal);
    }

    public String verificarAprovacao() {
        return notaFinal >= 6.0f ? "Aluno aprovado" : "Aluno reprovado";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (Validacoes.nomeValido(nome)) {
            this.nome = nome;
        } else {
            throw new IllegalArgumentException(Validacoes.mensagemErroNome(nome));
        }
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (Validacoes.idadeValida(idade)) {
            this.idade = idade;
        } else {
            throw new IllegalArgumentException(Validacoes.mensagemErroIdade(idade));
        }
    }

    public float getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(float notaFinal) {
        if (Validacoes.notaValida(notaFinal)) {
            this.notaFinal = notaFinal;
        } else {
            throw new IllegalArgumentException(Validacoes.mensagemErroNota(notaFinal));
        }
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", notaFinal=" + notaFinal +
                ", situação=" + verificarAprovacao() +
                '}';
    }
}