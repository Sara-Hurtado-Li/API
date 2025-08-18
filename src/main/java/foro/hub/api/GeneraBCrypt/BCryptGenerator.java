package foro.hub.api.GeneraBCrypt;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCryptGenerator {
        public static void main(String[] args) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String rawPassword = ""; // Se debe ingresar la contraseña que se desea convertir en modo de práctica
            String encodedPassword = encoder.encode(rawPassword);
            System.out.println("Hash de la contraseña: " + encodedPassword);
        }

 }

