
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AlunoDAO implements OperacoesDAO {

    private Connection conexao;

    public AlunoDAO() {
        conexao = ConexaoBanco.conectar();
    }

    @Override
    public void inserir(Aluno aluno) {
        String sql = "INSERT INTO alunos(nome, idade, curso) VALUES (?, ?, ?)";
        try {
            PreparedStatement comando
                    = conexao.prepareStatement(sql);
            comando.setString(1, aluno.getNome());
            comando.setInt(2, aluno.getIdade());
            comando.setString(3, aluno.getCurso());
            comando.executeUpdate();

        } catch (Exception erro) {
            System.out.println("Erro ao inserir aluno!");
            System.out.println(erro.getMessage());
        }
    }

    @Override
    public void atualizar(Aluno aluno) {
        String sql = "UPDATE alunos SET nome = ?, idade = ?, curso = ? WHERE id = ?";
        try {
            PreparedStatement comando
                    = conexao.prepareStatement(sql);
            comando.setString(1, aluno.getNome());
            comando.setInt(2, aluno.getIdade());
            comando.setString(3, aluno.getCurso());
            comando.setInt(4, aluno.getId());
            comando.executeUpdate();
        } catch (Exception erro) {
            System.out.println("Erro ao atualizar aluno!");
            System.out.println(erro.getMessage());
        }
    }

    @Override
    public void excluir(int id) {
        String sql = "DELETE FROM alunos WHERE id = ?";
        try {
            PreparedStatement comando
                    = conexao.prepareStatement(sql);
            comando.setInt(1, id);
            comando.executeUpdate();
        } catch (Exception erro) {
            System.out.println("Erro ao excluir aluno!");
            System.out.println(erro.getMessage());
        }
    }

    @Override
    public ArrayList<Aluno> selecionarTodos() {
        ArrayList<Aluno> listaAlunos = new ArrayList<>();
        String sql = "SELECT * FROM alunos";
        try {
            PreparedStatement comando
                    = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery();
            while (resultado.next()) {
                Aluno aluno = new Aluno(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("idade"),
                        resultado.getString("curso")
                );

                listaAlunos.add(aluno);
            }
        } catch (Exception erro) {
            System.out.println("Erro ao selecionar alunos!");
            System.out.println(erro.getMessage());
        }
        return listaAlunos;
    }

    public ArrayList<Aluno> selecionarOrdenadoPorNome() {

        ArrayList<Aluno> listaAlunos = new ArrayList<>();

        String sql = "SELECT * FROM alunos ORDER BY nome ASC";

        try {
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {

                Aluno aluno = new Aluno(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("idade"),
                        resultado.getString("curso")
                );

                listaAlunos.add(aluno);
            }

        } catch (Exception erro) {
            System.out.println("Erro ao ordenar por nome!");
        }

        return listaAlunos;
    }

    public ArrayList<Aluno> selecionarOrdenadoPorIdade() {

        ArrayList<Aluno> listaAlunos = new ArrayList<>();

        String sql = "SELECT * FROM alunos ORDER BY idade ASC";

        try {
            PreparedStatement comando = conexao.prepareStatement(sql);
            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {

                Aluno aluno = new Aluno(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("idade"),
                        resultado.getString("curso")
                );

                listaAlunos.add(aluno);
            }

        } catch (Exception erro) {
            System.out.println("Erro ao ordenar por idade!");
        }

        return listaAlunos;

    }

    public ArrayList<Aluno> pesquisarPorNome(String nomePesquisa) {

        ArrayList<Aluno> listaAlunos = new ArrayList<>();

        String sql = "SELECT * FROM alunos WHERE nome LIKE ?";

        try {

            PreparedStatement comando = conexao.prepareStatement(sql);

            comando.setString(1, "%" + nomePesquisa + "%");

            ResultSet resultado = comando.executeQuery();

            while (resultado.next()) {

                Aluno aluno = new Aluno(
                        resultado.getInt("id"),
                        resultado.getString("nome"),
                        resultado.getInt("idade"),
                        resultado.getString("curso")
                );

                listaAlunos.add(aluno);
            }

        } catch (Exception erro) {
            System.out.println("Erro ao pesquisar alunos!");
            System.out.println(erro.getMessage());
        }

        return listaAlunos;
    }
}
