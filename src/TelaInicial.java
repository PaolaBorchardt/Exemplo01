import java.awt.Font; 
import javax.swing.JButton; 
import javax.swing.JFrame; 
import javax.swing.JLabel; 
 
public class TelaInicial extends JFrame { 
 
    public TelaInicial() { 
 
        setTitle("Sistema Escolar"); 
        setSize(350, 220); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        setLayout(null); 
 
        JLabel titulo = new JLabel("Sistema de Alunos"); 
        titulo.setFont(new Font("Arial", Font.BOLD, 20)); 
        titulo.setBounds(75, 30, 250, 30); 
        add(titulo); 
 
        JButton btnCadastrar = new JButton("Gerenciar Alunos"); 
        btnCadastrar.setBounds(90, 90, 160, 40); 
        add(btnCadastrar); 
 
        btnCadastrar.addActionListener(e -> { 
            TelaCadastroAluno telaCadastro = new 
TelaCadastroAluno(); 
            telaCadastro.setVisible(true);
        }); 
    } 
}