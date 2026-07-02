import java.util.ArrayList;

public class Lista {
    ArrayList<Pessoa> lista;

    public Lista(){
        lista = new ArrayList<>();
    }

    public Pessoa buscaPessoa(String nome){
        if(nome == null) return null;

        for(Pessoa p : lista){
            if(p.getNome().equalsIgnoreCase(nome)){
                return p;
            }
        }
        System.out.println("Pessoa nao encontrada!");
        return null;
    }

    public void getTelL(String nome){
        if(buscaPessoa(nome) != null){
            buscaPessoa(nome).getTel();
        }
    }

    public void getEndL(String nome){
        if(buscaPessoa(nome) != null){
            buscaPessoa(nome).getEnd();
        }
    }

    public void adicionaContato(String nome, String tel, String end){
        Pessoa p = new Pessoa(nome, tel, end);
        lista.add(p);
    }

    public void apagaContato(String nome){
        if(buscaPessoa(nome) != null){
            lista.remove(buscaPessoa(nome));
        }
    }
}