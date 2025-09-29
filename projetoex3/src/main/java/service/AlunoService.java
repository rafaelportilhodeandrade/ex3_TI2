package service;

import dao.DAO;
import model.Alunos;
import spark.Request;
import spark.Response;

import java.util.Arrays;
import java.util.List;

public class AlunoService {

    private DAO dao = new DAO();

    public AlunoService() {
        dao.conectar();
    }

    // ---------------------- LISTAR ----------------------
    public String listar(Request req, Response res) {
        Alunos[] alunosArray = dao.getAlunos();
        List<Alunos> alunos = alunosArray != null ? Arrays.asList(alunosArray) : List.of();

        StringBuilder html = new StringBuilder();
        html.append("<html><head><link rel='stylesheet' href='/style.css'></head><body>");
        html.append("<h1>Lista de Alunos</h1>");
        html.append("<a href='/alunos/novo'>Inserir Novo Aluno</a><br>");
        html.append("<table border='1'>");
        html.append("<tr><th>ID</th><th>Nome</th><th>Curso</th><th>Idade</th><th>Ações</th></tr>");

        for (Alunos a : alunos) {
            html.append("<tr>")
                .append("<td>").append(a.getId()).append("</td>")
                .append("<td>").append(a.getNome()).append("</td>")
                .append("<td>").append(a.getCurso()).append("</td>")
                .append("<td>").append(a.getIdade()).append("</td>")
                .append("<td>")
                .append("<a href='/alunos/editar/").append(a.getId()).append("'>Editar</a> | ")
                .append("<a href='/alunos/deletar/").append(a.getId()).append("'>Excluir</a>")
                .append("</td>")
                .append("</tr>");
        }

        html.append("</table>");
        html.append("</body></html>");
        res.type("text/html");
        return html.toString();
    }

    // ---------------------- NOVO ----------------------
    public String novo(Request req, Response res) {
        return gerarFormulario(new Alunos(), "/alunos/insert", "Inserir Aluno");
    }

    // ---------------------- INSERT ----------------------
    public String insert(Request req, Response res) {
        try {
            String nome = req.queryParams("nome");
            String curso = req.queryParams("curso");
            int idade = Integer.parseInt(req.queryParams("idade"));

            Alunos a = new Alunos(-1, nome, curso, idade);
            dao.inserirAluno(a);
        } catch (Exception e) {
            return "<h2>Erro ao inserir aluno: " + e.getMessage() + "</h2>";
        }
        res.redirect("/alunos/listar");
        return null;
    }

    // ---------------------- EDITAR ----------------------
    public String editar(Request req, Response res) {
        int id = Integer.parseInt(req.params(":id"));
        Alunos[] alunosArray = dao.getAlunos();
        Alunos a = null;
        for (Alunos aluno : alunosArray) {
            if (aluno.getId() == id) {
                a = aluno;
                break;
            }
        }
        if (a == null) return "<h2>Aluno não encontrado</h2>";
        return gerarFormulario(a, "/alunos/update/" + id, "Editar Aluno");
    }

    // ---------------------- UPDATE ----------------------
    public String update(Request req, Response res) {
        try {
            int id = Integer.parseInt(req.params(":id"));
            String nome = req.queryParams("nome");
            String curso = req.queryParams("curso");
            int idade = Integer.parseInt(req.queryParams("idade"));

            Alunos a = new Alunos(id, nome, curso, idade);
            dao.atualizarAluno(a);
        } catch (Exception e) {
            return "<h2>Erro ao atualizar aluno: " + e.getMessage() + "</h2>";
        }
        res.redirect("/alunos/listar");
        return null;
    }

    // ---------------------- DELETAR ----------------------
    public String deletar(Request req, Response res) {
        int id = Integer.parseInt(req.params(":id"));
        dao.excluirAluno(id);
        res.redirect("/alunos/listar");
        return null;
    }

    // ---------------------- FORMULÁRIO ----------------------
    private String gerarFormulario(Alunos a, String action, String titulo) {
        StringBuilder html = new StringBuilder();
        html.append("<html><head><link rel='stylesheet' href='/style.css'></head><body>");
        html.append("<h1>").append(titulo).append("</h1>");
        html.append("<form method='post' action='").append(action).append("'>");

        html.append("Nome: <input type='text' name='nome' value='").append(a.getNome() != null ? a.getNome() : "").append("' required><br>");
        html.append("Curso: <input type='text' name='curso' value='").append(a.getCurso() != null ? a.getCurso() : "").append("' required><br>");
        html.append("Idade: <input type='number' name='idade' value='").append(a.getIdade()).append("' required><br>");

        html.append("<input type='submit' value='Enviar'>");
        html.append("</form>");
        html.append("<a href='/alunos/listar'>Voltar para Lista de Alunos</a><br>");
        html.append("<a href='/index.html'>Voltar para Home</a>");
        html.append("</body></html>");
        return html.toString();
    }
}
