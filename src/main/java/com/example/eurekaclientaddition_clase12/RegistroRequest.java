package com.example.eurekaclientaddition_clase12;

public class RegistroRequest {
    private String dni;
    private String correo;
    private String nombre;
    
    public RegistroRequest() {}
    
    public String getDni() { 
        return dni; 
    }
    
    public void setDni(String dni) { 
        this.dni = dni; 
    }
    
    public String getCorreo() { 
        return correo; 
    }
    
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    @Override
    public String toString() {
        return "RegistroRequest{" +
                "dni='" + dni + '\'' +
                ", correo='" + correo + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}