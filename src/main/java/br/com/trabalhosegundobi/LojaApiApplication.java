package br.com.trabalhosegundobi;
import br.com.trabalhosegundobi.entity.Perfil;
import br.com.trabalhosegundobi.entity.Usuario;
import br.com.trabalhosegundobi.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
@SpringBootApplication
public class LojaApiApplication {
 public static void main(String[] args) { SpringApplication.run(LojaApiApplication.class, args); }
 @Bean CommandLineRunner criarUsuariosDemo(UsuarioRepository repo, PasswordEncoder encoder) {
  return args -> {
   criarSeAusente(repo, encoder, "Administradora", "admin@loja.com", "Admin123!", Perfil.ADMIN);
   criarSeAusente(repo, encoder, "Cliente", "cliente@loja.com", "Cliente123!", Perfil.COMUM);
  };
 }
 private void criarSeAusente(UsuarioRepository repo, PasswordEncoder encoder, String nome, String email, String senha, Perfil perfil) {
  if (!repo.existsByEmail(email)) repo.save(new Usuario(nome, email, encoder.encode(senha), perfil));
 }
}
