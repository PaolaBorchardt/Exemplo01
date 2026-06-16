import java.util.ArrayList; 
 
public interface OperacoesDAO { 
    void inserir(Aluno aluno); 
    void atualizar(Aluno aluno); 
    void excluir(int id); 
    ArrayList<Aluno> selecionarTodos(); 
}