package br.com.trabalhosegundobi.service;
import br.com.trabalhosegundobi.dto.*;
import br.com.trabalhosegundobi.entity.Categoria;
import br.com.trabalhosegundobi.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class CategoriaService {
 private final CategoriaRepository categorias; private final ProdutoRepository produtos;
 public CategoriaService(CategoriaRepository categorias,ProdutoRepository produtos){this.categorias=categorias;this.produtos=produtos;}
 public List<CategoriaResponse> listar(){return categorias.findAll().stream().map(this::response).toList();}
 public CategoriaResponse buscar(Long id){return response(obterEntidade(id));}
 public CategoriaResponse criar(CategoriaRequest r){
  if(categorias.existsByNomeIgnoreCase(r.nome()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Ja existe uma categoria com esse nome");
  return response(categorias.save(new Categoria(r.nome(),r.descricao())));
 }
 public CategoriaResponse atualizar(Long id,CategoriaRequest r){
  Categoria c=obterEntidade(id);
  if(categorias.existsByNomeIgnoreCaseAndIdNot(r.nome(),id))throw new ResponseStatusException(HttpStatus.CONFLICT,"Ja existe uma categoria com esse nome");
  c.atualizar(r.nome(),r.descricao());
  return response(categorias.save(c));
 }
 public void excluir(Long id){Categoria c=obterEntidade(id);if(!produtos.findByCategoriaId(id).isEmpty())throw new ResponseStatusException(HttpStatus.CONFLICT,"A categoria possui produtos");categorias.delete(c);}
 public Categoria obterEntidade(Long id){return categorias.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Categoria nao encontrada"));}
 private CategoriaResponse response(Categoria c){return new CategoriaResponse(c.getId(),c.getNome(),c.getDescricao());}
}
