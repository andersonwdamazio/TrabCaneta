package br.com.trabalhosegundobi.dto;
import jakarta.validation.constraints.*;
public record RegistroRequest(@NotBlank @Size(max=100) String nome,@NotBlank @Email @Size(max=150) String email,@NotBlank @Size(min=8,max=72) String senha){}
