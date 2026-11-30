package br.com.trabalhosegundobi.service;
import br.com.trabalhosegundobi.entity.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
@Service
public class JwtService {
 private final SecretKey chave; private final long expiracaoMs;
 public JwtService(@Value("${jwt.secret-base64}") String segredo,@Value("${jwt.expiration-ms}") long expiracaoMs){
  this.chave=Keys.hmacShaKeyFor(Decoders.BASE64.decode(segredo)); this.expiracaoMs=expiracaoMs;
 }
 public String gerarToken(Usuario usuario){
  Instant agora=Instant.now();
  return Jwts.builder().subject(usuario.getEmail()).claim("perfil",usuario.getPerfil().name())
   .issuedAt(Date.from(agora)).expiration(Date.from(agora.plusMillis(expiracaoMs))).signWith(chave).compact();
 }
 public Claims validarEObterClaims(String token){
  return Jwts.parser().verifyWith(chave).build().parseSignedClaims(token).getPayload();
 }
}
