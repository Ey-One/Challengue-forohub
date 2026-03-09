package com.example.demo.controller;
import com.example.demo.security.DatosJWTToken;
import com.example.demo.security.TokenService;
import com.example.demo.usuario.DatosAutenticacionUsuario;
import com.example.demo.usuario.Usuario;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;
    @PostMapping
    public ResponseEntity autenticarUsuario(@RequestBody @Valid DatosAutenticacionUsuario datos) {
        try {
            System.out.println(">>> HASH PERFECTO PARA MYSQL: " + new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("123456"));
            var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.clave());
            var usuarioAutenticado = authenticationManager.authenticate(authenticationToken);
            var JWTtoken = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

            return ResponseEntity.ok(new DatosJWTToken(JWTtoken));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("El error real es: " + e.getMessage());
        }
    }

}