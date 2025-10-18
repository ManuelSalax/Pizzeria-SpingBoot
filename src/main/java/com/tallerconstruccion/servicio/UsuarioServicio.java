/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerconstruccion.servicio;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;


@Service
public class UsuarioServicio {
    private final Map<String, UsuarioRegistro> usuarios = new HashMap<>();
    private static final String ARCHIVO_USUARIOS = "src/main/resources/usuarios.txt";

    public static class UsuarioRegistro {
        public String nombreUsuario;
        public String password;
        public String rol;

        public UsuarioRegistro(String nombreUsuario, String password, String rol) {
            this.nombreUsuario = nombreUsuario;
            this.password = password;
            this.rol = rol;
        }
    }

    @PostConstruct
    public void cargarUsuarios() {
        try (BufferedReader lector = new BufferedReader(new FileReader(ARCHIVO_USUARIOS))) {
            lector.lines().forEach(linea -> {
                String[] datos = linea.split(",");
                if (datos.length == 3) {
                    usuarios.put(datos[0], new UsuarioRegistro(datos[0], datos[1], datos[2]));
                }
            });
        } catch (IOException e) {
            System.out.println("⚠ No se pudo cargar usuarios: " + e.getMessage());
        }
    }

    public Optional<UsuarioRegistro> buscarPorUsuario(String nombreUsuario) {
        return Optional.ofNullable(usuarios.get(nombreUsuario));
    }

    public boolean registrarUsuario(UsuarioRegistro nuevo) {
        if (usuarios.containsKey(nuevo.nombreUsuario)) {
            return false;
        }
        usuarios.put(nuevo.nombreUsuario, nuevo);
        guardarUsuarioEnArchivo(nuevo);
        return true;
    }

    private void guardarUsuarioEnArchivo(UsuarioRegistro usuario) {
        try (FileWriter writer = new FileWriter(ARCHIVO_USUARIOS, true)) {
            writer.write(usuario.nombreUsuario + "," + usuario.password + "," + usuario.rol + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
