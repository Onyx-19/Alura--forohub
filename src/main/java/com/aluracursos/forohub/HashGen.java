package com.aluracursos.forohub;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class HashGen {
        public static void main(String[] args) {
            PasswordEncoder encoder = new BCryptPasswordEncoder();

            String password = "123456";
            String hash = encoder.encode(password);

            System.out.println(hash);
        }
}



