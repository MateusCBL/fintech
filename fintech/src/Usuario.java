public class Usuario {

    private String nome;
    private String email;
    private  String cpf;

    private int idade;

    public Usuario(String nome, String email, String cpf, int idade) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.idade = idade;
    }
        public void cadastrarUsuario(){
            System.out.println("Cadastrar usuário" + nome);
        }

        public void atualizarDados(){
            System.out.println("Atualizar dados de usuário" + nome);
    }
}

