import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaSimples{
    //cria a lista
    Lista l = new Lista();

    //cria a janela com título
    JFrame janela = new JFrame("Agenda Telefonica");

    //cria os botões com nomes
    JButton botaoProcurar = new JButton("Procurar");
    JButton botaoApagarCntt = new JButton("Apagar Contato");
    JButton botaoCadastrar = new JButton("Cadastrar");

    //cria os labels com conteúdo
    JLabel labelInsira = new JLabel("INSIRA OS DADOS");
    JLabel labelNome = new JLabel("Nome:");
    JLabel labelTel = new JLabel("Telefone:");
    JLabel labelEnd = new JLabel("Endereco:");

    //cria os campos a serem preenchidos
    JTextField campoTextoNome = new JTextField(20);
    JTextField campoTextoTel = new JTextField(20);
    JTextField campoTextoEnd = new JTextField(20);

    //cria os painéis
    JPanel painel1 = new JPanel();
    JPanel painel2 = new JPanel();
    JPanel painel3 = new JPanel();

    //construtor da janela
    public JanelaSimples(){
        //ajusta o layout da janela
        janela.setSize(500, 200);
        janela.getContentPane().setLayout(new FlowLayout());

        //coloca conteúdo nos campos a serem preenchidos
        campoTextoNome.setText("");
        campoTextoTel.setText("");
        campoTextoEnd.setText("");

        //ajusta o layout dos painéis
        painel1.setLayout(new FlowLayout());
        painel2.setLayout(new GridLayout(3, 2));
        painel3.setLayout(new FlowLayout());

        //adiciona conteúdo no painel 1
        painel1.add(labelInsira);

        //adiciona conteúdo no painel 2
        painel2.add(labelNome);
        painel2.add(campoTextoNome);
        painel2.add(labelTel);
        painel2.add(campoTextoTel);
        painel2.add(labelEnd);
        painel2.add(campoTextoEnd);

        //adiciona conteúdo no painel 3
        painel3.add(botaoProcurar);
        painel3.add(botaoApagarCntt);
        painel3.add(botaoCadastrar);

        //adiciona os painéis na janela
        janela.getContentPane().add(painel1);
        janela.getContentPane().add(painel2);
        janela.getContentPane().add(painel3);

        //botão Procurar
        botaoProcurar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(l.buscaPessoa(campoTextoNome.getText()) != null) {
                    String nome = campoTextoNome.getText();
                    campoTextoNome.setText(l.buscaPessoa(nome).getNome());
                    campoTextoTel.setText(l.buscaPessoa(nome).getTel());
                    campoTextoEnd.setText(l.buscaPessoa(nome).getTel());
                }
                else {
                    campoTextoTel.setText("Nao encontrado!");
                    campoTextoEnd.setText("Nao encontrado!");
                }
            }
        });

        //botão Apagar
        botaoApagarCntt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                l.apagaContato(campoTextoNome.getText());
                campoTextoEnd.setText("Apagado!");
                campoTextoTel.setText("Apagado!");
            }
        });

        //botão Cadastrar
        botaoCadastrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = campoTextoNome.getText();
                String tel = campoTextoTel.getText();
                String end = campoTextoEnd.getText();

                if(!nome.equals("")){
                    l.adicionaContato(nome, tel, end);
                }

                campoTextoNome.setText("");
                campoTextoEnd.setText("");
                campoTextoTel.setText("");
            }
        });

        janela.setVisible(true);
    }
}