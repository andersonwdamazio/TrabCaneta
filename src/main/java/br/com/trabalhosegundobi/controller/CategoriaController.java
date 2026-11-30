package br.com.trabalhosegundobi.controller;
import br.com.trabalhosegundobi.dto.*;
import br.com.trabalhosegundobi.service.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @SecurityRequirement(name="bearerAuth") @RequestMapping("/api/categorias")
public class CategoriaController {
 private final CategoriaService categorias; private final ProdutoService produtos;
 public CategoriaController(CategoriaService categorias,ProdutoService produtos){this.categorias=categorias;this.produtos=produtos;}
 @GetMapping public List<CategoriaResponse> listar(){return categorias.listar();}
 @GetMapping("/{id}") public CategoriaResponse buscar(@PathVariable Long id){return categorias.buscar(id);}
 @GetMapping("/{id}/produtos") public List<ProdutoResponse> produtos(@PathVariable Long id){return produtos.listarPorCategoria(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public CategoriaResponse criar(@Valid @RequestBody CategoriaRequest r){return categorias.criar(r);}
 @PutMapping("/{id}")
 public CategoriaResponse atualizar(@PathVariable Long id,@Valid @RequestBody CategoriaRequest r){return categorias.atualizar(id,r);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void excluir(@PathVariable Long id){categorias.excluir(id);}
}



