package br.com.trabalhosegundobi.service;

import br.com.trabalhosegundobi.dto.ProdutoRequest;
import br.com.trabalhosegundobi.dto.ProdutoResponse;
import br.com.trabalhosegundobi.entity.Categoria;
import br.com.trabalhosegundobi.entity.Produto;
import br.com.trabalhosegundobi.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtos;
    private final CategoriaService categorias;

    public ProdutoService(ProdutoRepository produtos, CategoriaService categorias) {
        this.produtos = produtos;
        this.categorias = categorias;
    }

    public List<ProdutoResponse> listar(String nome, String cor) {
        nome = normalizar(nome);
        cor = normalizar(cor);
        List<Produto> resultado;
        if (nome != null && cor != null) {
            resultado = produtos.findByNomeContainingIgnoreCaseAndCorIgnoreCaseOrderByNomeAsc(nome, cor);
        } else if (nome != null) {
            resultado = produtos.findByNomeContainingIgnoreCaseOrderByNomeAsc(nome);
        } else if (cor != null) {
            resultado = produtos.findByCorIgnoreCaseOrderByNomeAsc(cor);
        } else {
            resultado = produtos.findAllByOrderByNomeAsc();
        }
        return resultado.stream().map(this::response).toList();
    }

    public ProdutoResponse buscar(Long id) {
        return response(obterEntidade(id));
    }

    public ProdutoResponse criar(ProdutoRequest request) {
        Categoria categoria = categorias.obterEntidade(request.categoriaId());
        Produto produto = new Produto(request.nome(), request.descricao(), request.cor(),
                request.preco(), request.quantidade(), categoria);
        return response(produtos.save(produto));
    }

    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = obterEntidade(id);
        Categoria categoria = categorias.obterEntidade(request.categoriaId());
        produto.atualizar(request.nome(), request.descricao(), request.cor(),
                request.preco(), request.quantidade(), categoria);
        return response(produtos.save(produto));
    }

    public void excluir(Long id) {
        produtos.delete(obterEntidade(id));
    }

    public List<ProdutoResponse> listarPorCategoria(Long id) {
        categorias.obterEntidade(id);
        return produtos.findByCategoriaId(id).stream().map(this::response).toList();
    }

    private Produto obterEntidade(Long id) {
        return produtos.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto nao encontrado"));
    }

    private ProdutoResponse response(Produto produto) {
        return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getDescricao(),
                produto.getCor(), produto.getPreco(), produto.getQuantidade(),
                produto.getCategoria().getId(), produto.getCategoria().getNome());
    }

    private String normalizar(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }
}
