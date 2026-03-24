public class PabellonCirugia {
    private int numero;
    private String especialidad;
    public Estado estado;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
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

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString(){
        return this.numero+", "+this.especialidad+", "+this.estado;
    }

    @Override
    public boolean equals(Object otro){
        if(otro == this){
            return true;
        }
        if(otro == null || this.getClass() != otro.getClass()){
            return false;
        }

        PabellonCirugia esePabellon = (PabellonCirugia)otro;
        return this.numero == esePabellon.numero;
    }



}
