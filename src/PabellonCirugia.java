public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public int getNumero() {
        return numero;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Estado getEstado() {
        return estado;
    }

    public String toString() {
        String texto;

        if (estado == Estado.OCUPADO) {
            texto = "ocupado";
        } else {
            texto = "disponible";
        }

        return numero + ", " + especialidad + ", " + texto;
    }

    public boolean equals(PabellonCirugia otro) {
        return this.numero == otro.numero;
    }
}