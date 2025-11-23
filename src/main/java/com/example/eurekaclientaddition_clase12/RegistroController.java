package com.example.eurekaclientaddition_clase12;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class RegistroController {

    @Autowired
    private ValidacionClient validacionClient;

    @PostMapping("/registro")
    public ResponseEntity<Map<String, Object>> procesarRegistro(@RequestBody RegistroRequest request) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Validar DNI usando Feign Client
            Map<String, Object> resultadoDni = validacionClient.validarDni(request.getDni());
            boolean dniValido = (Boolean) resultadoDni.get("valido");
            
            if (!dniValido) {
                response.put("success", false);
                response.put("error", "DNI no válido: " + resultadoDni.get("mensaje"));
                return ResponseEntity.badRequest().body(response);
            }
            
            // Validar correo usando Feign Client
            Map<String, Object> resultadoCorreo = validacionClient.validarCorreo(request.getCorreo());
            boolean correoValido = (Boolean) resultadoCorreo.get("valido");
            
            if (!correoValido) {
                response.put("success", false);
                response.put("error", "Correo no válido: " + resultadoCorreo.get("mensaje"));
                return ResponseEntity.badRequest().body(response);
            }
            
            // Si ambas validaciones son exitosas
            response.put("success", true);
            response.put("mensaje", "Datos validados correctamente. Puede proceder con el registro en Firebase.");
            response.put("dni", request.getDni());
            response.put("correo", request.getCorreo());
            response.put("nombre", request.getNombre());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", "Error interno del servidor: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> healthStatus = new HashMap<>();
        healthStatus.put("status", "UP");
        healthStatus.put("service", "Registro Service");
        healthStatus.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(healthStatus);
    }
    
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("service", "registro-service");
        info.put("description", "Microservicio de registro que orquesta validaciones");
        info.put("version", "1.0.0");
        info.put("endpoints", new String[]{"/registro", "/health", "/info"});
        return ResponseEntity.ok(info);
    }
}
