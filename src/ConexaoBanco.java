import java.sql.Connection; 
import java.sql.DriverManager; 
 
public class ConexaoBanco { 
    private static final String URL 
="jdbc:mysql://localhost:3306/escola"; 
    private static final String USUARIO ="root"; 
    private static final String SENHA =""; 
    public static Connection conectar() { 
        try { 
            Connection conexao 
=DriverManager.getConnection(URL,USUARIO,SENHA); 
            System.out.println("Conexão realizada!"); 
            return conexao; 
        } catch (Exception erro) { 
            System.out.println("Erro na conexão!"); 
            System.out.println(erro.getMessage()); 
            return null; 
        } 
    } 
}