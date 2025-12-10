public class Usuario {
    private String nome;
    private String email;
    private String cpf;
    private String senhaHash; // agora é String

    public Usuario(String nome, String email, String cpf, String senhaHash) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senhaHash = senhaHash;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
    public String getSenhaHash() { return senhaHash; }
}
