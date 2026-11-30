package br.com.trabalhosegundobi.dto;
import java.math.BigDecimal;
public record ProdutoResponse(Long id,String nome,String descricao,String cor,BigDecimal preco,Integer quantidade,Long categoriaId,String categoriaNome){}
