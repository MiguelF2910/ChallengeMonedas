package com.aluraCursos.FloresReyes.Monedas;

public class Moneda {
        private String nombre;
        private String codigo;

        public Moneda(String nombre, String codigo) {
            this.nombre = nombre;
            this.codigo = codigo.toUpperCase();
        }

        public Moneda() {
        }

        public String getNombre() {
            return this.nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public String getCodigo() {
            return this.codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String toString() {
            return "Moneda{codigo='" + this.codigo + "', nombre='" + this.nombre + "'}";
        }
}
