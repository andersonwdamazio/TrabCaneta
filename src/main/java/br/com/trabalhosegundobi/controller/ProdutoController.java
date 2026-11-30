package br.com.trabalhosegundobi.controller;
import br.com.trabalhosegundobi.dto.*;
import br.com.trabalhosegundobi.service.ProdutoService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @SecurityRequirement(name="bearerAuth") @RequestMapping("/api/produtos")
public class ProdutoController {
 private final ProdutoService service;
 public ProdutoController(ProdutoService service){this.service=service;}
 @GetMapping public List<ProdutoResponse> listar(@RequestParam(required=false) String nome,@RequestParam(required=false) String cor){return service.listar(nome,cor);}
 @GetMapping("/{id}") public ProdutoResponse buscar(@PathVariable Long id){return service.buscar(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public ProdutoResponse criar(@Valid @RequestBody ProdutoRequest r){return service.criar(r);}
 @PutMapping("/{id}")
 public ProdutoResponse atualizar(@PathVariable Long id,@Valid @RequestBody ProdutoRequest r){return service.atualizar(id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id){service.excluir(id);}
}



