package br.com.trabalhosegundobi.controller;
import br.com.trabalhosegundobi.dto.*;
import br.com.trabalhosegundobi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service;
 public AuthController(AuthService service){this.service=service;}
 @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest request){return service.login(request);}
 @PostMapping("/registro") @ResponseStatus(HttpStatus.CREATED)
 public UsuarioResponse registrar(@Valid @RequestBody RegistroRequest request){return service.registrar(request);}
}
