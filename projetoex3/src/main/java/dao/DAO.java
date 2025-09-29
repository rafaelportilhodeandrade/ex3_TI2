package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Alunos;

public class DAO {
    private Connection conexao;

    public DAO() {
        conexao = null;
    }

    public boolean conectar() {
        String driverName = "org.postgresql.Driver";                    
        String serverName = "localhost";
        String mydatabase = "database1";        
        int porta = 5432;
        String url = "jdbc:postgresql://" + serverName + ":" + porta + "/" + mydatabase;
        String username = "postgres";
        String password = "88018369D#";            
        boolean status = false;

        try {
            Class.forName(driverName);
            conexao = DriverManager.getConnection(url, username, password);
            status = (conexao != null);
            System.out.println("Conexão efetuada com o PostgreSQL!");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Erro na conexão: " + e.getMessage());
        }

        return status;
    }

    public boolean close() {
        boolean status = false;
        try {
            conexao.close();
            status = true;
            System.out.println("Conexão fechada.");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return status;
    }

    // ---------------------- INSERT ----------------------
    public boolean inserirAluno(Alunos aluno) {
        boolean status = false;
        String sql = "INSERT INTO alunos (nome, idade, curso) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, aluno.getNome());
            ps.setInt(2, aluno.getIdade());
            ps.setString(3, aluno.getCurso());
            ps.executeUpdate();
            status = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return status;
    }

    // ---------------------- UPDATE ----------------------
    public boolean atualizarAluno(Alunos aluno) {
        boolean status = false;
        String sql = "UPDATE alunos SET nome = ?, idade = ?, curso = ? WHERE id = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, aluno.getNome());
            ps.setInt(2, aluno.getIdade());
            ps.setString(3, aluno.getCurso());
            ps.setInt(4, aluno.getId());
            ps.executeUpdate();
            status = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return status;
    }

    // ---------------------- DELETE ----------------------
    public boolean excluirAluno(int id) {
        boolean status = false;
        String sql = "DELETE FROM alunos WHERE id = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            status = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return status;
    }

    // ---------------------- SELECT ----------------------
    public Alunos[] getAlunos() {
        List<Alunos> lista = new ArrayList<>();
        String sql = "SELECT * FROM alunos ORDER BY id";
        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Alunos aluno = new Alunos(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("curso"),
                    rs.getInt("idade")
                );
                lista.add(aluno);
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return lista.toArray(new Alunos[0]);
    }
}
