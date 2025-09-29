package model;

public class Alunos {
    private int id;
    private String nome;
    private int idade;
    private String curso;

    // Construtor padrão
    public Alunos() {
        this.id = -1;
        this.nome = "";
        this.idade = 0;
        this.curso = "";
    }

    // Construtor completo
    public Alunos(int id, String nome, String curso, int idade) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.idade = idade;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Idade: " + idade + " | Curso: " + curso;
    }
}
