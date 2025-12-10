import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class GerenciadorUsuarios {
    private List<Usuario> usuarios = new ArrayList<>();
    private  static final String ARQUIVO = "usuarios.txt";

    public GerenciadorUsuarios() {
        carregarUsuarios();
    }

    // Função utilitária para gerar hash SHA-256
    private String gerarHash(char[] senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(new String(senha).getBytes());

            // Converter para string hexadecimal
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 não disponível", e);
        }
    }

    // Método de cadastro
    public boolean cadastrar(String nome, String email, String cpf, char[] senha) {
        if (buscarPorCpf(cpf) != null) {   // agora buscarPorCpf retorna Usuario
            System.out.println("Erro: usuário com este CPF já cadastrado.");
            return false;
        }

        String senhaHash = gerarHash(senha); // gera o hash
        Usuario novoUsuario = new Usuario(nome, email, cpf, senhaHash);
        usuarios.add(novoUsuario);
        return true;
    }

    // Buscar usuário por CPF
    private Usuario buscarPorCpf(String cpf) {
        for (Usuario u : usuarios) {
            if (u.getCpf().equals(cpf)) {
                return u;
            }
        }
        return null;
    }

    // Login
    public Usuario login(String cpf, char[] senhaDigitada) {
        Usuario usuario = buscarPorCpf(cpf);
        if (usuario != null) {
            String senhaHashDigitada = gerarHash(senhaDigitada);
            if (senhaHashDigitada.equals(usuario.getSenhaHash())) {
                return usuario;
            }
        }
        Arrays.fill(senhaDigitada, ' '); // limpa senha digitada
        return null;
    }

    //Salvar usuários em arquivo
    private void salvarUsuarios() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Usuario u : usuarios) {
                bw.write(u.getNome() + ";" + u.getEmail() + ";" + u.getCpf() + ";" + u.getSenhaHash());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    // Carregar usuários do arquivo
    private void carregarUsuarios() {
        File file = new File(ARQUIVO);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 4) {
                    Usuario u = new Usuario(partes[0], partes[1], partes[2], partes[3]);
                    usuarios.add(u);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar usuários: " + e.getMessage());
        }
    }
}
