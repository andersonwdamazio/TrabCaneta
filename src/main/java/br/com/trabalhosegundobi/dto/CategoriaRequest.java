package br.com.trabalhosegundobi.dto;
import jakarta.validation.constraints.*;
public record CategoriaRequest(@NotBlank @Size(max=80) String nome,@Size(max=300) String descricao){}
