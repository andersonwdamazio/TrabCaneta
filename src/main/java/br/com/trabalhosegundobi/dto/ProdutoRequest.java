package br.com.trabalhosegundobi.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ProdutoRequest(@NotBlank @Size(max=120) String nome,@Size(max=500) String descricao,@Size(max=50) String cor,@NotNull @Positive BigDecimal preco,@NotNull @PositiveOrZero Integer quantidade,@NotNull Long categoriaId){}
