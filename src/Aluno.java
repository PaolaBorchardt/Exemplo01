public class Aluno { 
    private int id; 
    private String nome; 
    private int idade; 
    private String curso; 
    public Aluno(String nome, int idade, String curso) { 
        this.nome = nome; 
        this.idade = idade; 
        this.curso = curso; 
    } 
    public Aluno(int id, String nome, int idade, String curso) 
{ 
        this.id = id; 
        this.nome = nome; 
        this.idade = idade; 
        this.curso = curso; 
    } 
    public int getId() { 
        return id; 
    } 
    public String getNome() { 
        return nome; 
    } 
    public int getIdade() { 
        return idade; 
    } 
    public String getCurso() { 
        return curso; 
    } 
    public void setId(int id) { 
        this.id = id; 
    } 
}