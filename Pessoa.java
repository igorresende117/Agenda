public class Pessoa {
    private String nome;
    private String telefone;
    private String endereco;

    public Pessoa(String nome, String tel, String end){
        this.nome = nome;
        this.telefone = tel;
        this.endereco = end;
    }

    public String getNome() {
        return this.nome;
    }

    public String getTel() {
        return this.telefone;
    }

    public String getEnd() {
        return this.endereco;
    }
}