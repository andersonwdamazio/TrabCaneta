package br.com.trabalhosegundobi.service;
import br.com.trabalhosegundobi.dto.*;
import br.com.trabalhosegundobi.entity.*;
import br.com.trabalhosegundobi.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
public class AuthService {
 private final UsuarioRepository usuarios; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UsuarioRepository usuarios,PasswordEncoder encoder,JwtService jwt){this.usuarios=usuarios;this.encoder=encoder;this.jwt=jwt;}
 public LoginResponse login(LoginRequest request){
  Usuario u=usuarios.findByEmail(request.email().toLowerCase()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Email ou senha invalidos"));
  if(!encoder.matches(request.senha(),u.getSenha()))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Email ou senha invalidos");
  return new LoginResponse(jwt.gerarToken(u),"Bearer",u.getPerfil().name(),u.getNome());
 }
 public UsuarioResponse registrar(RegistroRequest request){
  String email=request.email().toLowerCase();
  if(usuarios.existsByEmail(email))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email ja cadastrado");
  Usuario u=usuarios.save(new Usuario(request.nome(),email,encoder.encode(request.senha()),Perfil.COMUM));
  return new UsuarioResponse(u.getId(),u.getNome(),u.getEmail(),u.getPerfil().name());
 }
}
