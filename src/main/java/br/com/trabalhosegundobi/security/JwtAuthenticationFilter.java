package br.com.trabalhosegundobi.security;
import br.com.trabalhosegundobi.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 private final JwtService jwtService;
 public JwtAuthenticationFilter(JwtService jwtService){this.jwtService=jwtService;}
 @Override protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain chain)throws ServletException,IOException{
  String header=request.getHeader("Authorization");
  if(header!=null&&header.startsWith("Bearer ")){
   try{
    Claims claims=jwtService.validarEObterClaims(header.substring(7));
    var auth=new UsernamePasswordAuthenticationToken(claims.getSubject(),null,
      List.of(new SimpleGrantedAuthority("ROLE_"+claims.get("perfil",String.class))));
    SecurityContextHolder.getContext().setAuthentication(auth);
   }catch(JwtException|IllegalArgumentException ignored){SecurityContextHolder.clearContext();}
  }
  chain.doFilter(request,response);
 }
}
