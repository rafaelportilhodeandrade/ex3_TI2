package App;

import static spark.Spark.*;
import service.AlunoService;

public class Main {
    public static void main(String[] args) {

        // Pasta de arquivos estáticos (HTML, CSS, JS)
        staticFiles.location("/public");

        // Instância do service
        AlunoService service = new AlunoService();

        // Página inicial
        get("/", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        // Rotas CRUD
        get("/alunos/listar", service::listar);

        get("/alunos/novo", service::novo);
        post("/alunos/insert", service::insert);

        get("/alunos/editar/:id", service::editar);
        post("/alunos/editar/:id", service::update);

        get("/alunos/deletar/:id", service::deletar);
    }
}
