package br.com.trabalhosegundobi.repository;

import br.com.trabalhosegundobi.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByCategoriaId(Long categoriaId);
    List<Produto> findAllByOrderByNomeAsc();
    List<Produto> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);
    List<Produto> findByCorIgnoreCaseOrderByNomeAsc(String cor);
    List<Produto> findByNomeContainingIgnoreCaseAndCorIgnoreCaseOrderByNomeAsc(String nome, String cor);
}
