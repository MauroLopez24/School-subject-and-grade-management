package modelo;

public class RegistroNota {
    private int id;
    private Alumno alumno;
    private Materia materia;
    private float parcial1;
    private float parcial2;
    private float parcial3;
    private float rec1;
    private float rec2;
    private float rec3;

   
    public RegistroNota() {
    }

    
    public RegistroNota(int id, Alumno alumno, Materia materia, float parcial1, float parcial2, float parcial3, float rec1, float rec2, float rec3) {
        this.id = id;
        this.alumno = alumno;
        this.materia = materia;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.parcial3 = parcial3;
        this.rec1 = rec1;
        this.rec2 = rec2;
        this.rec3 = rec3;
    }

    // Constructor sin id (para inserciones)
    public RegistroNota(Alumno alumno, Materia materia, float parcial1, float parcial2, float parcial3, float rec1, float rec2, float rec3) {
        this.alumno = alumno;
        this.materia = materia;
        this.parcial1 = parcial1;
        this.parcial2 = parcial2;
        this.parcial3 = parcial3;
        this.rec1 = rec1;
        this.rec2 = rec2;
        this.rec3 = rec3;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public float getParcial1() {
        return parcial1;
    }

    public void setParcial1(float parcial1) {
        this.parcial1 = parcial1;
    }

    public float getParcial2() {
        return parcial2;
    }

    public void setParcial2(float parcial2) {
        this.parcial2 = parcial2;
    }

    public float getParcial3() {
        return parcial3;
    }

    public void setParcial3(float parcial3) {
        this.parcial3 = parcial3;
    }

    public float getRec1() {
        return rec1;
    }

    public void setRec1(float rec1) {
        this.rec1 = rec1;
    }

    public float getRec2() {
        return rec2;
    }

    public void setRec2(float rec2) {
        this.rec2 = rec2;
    }

    public float getRec3() {
        return rec3;
    }

    public void setRec3(float rec3) {
        this.rec3 = rec3;
    }

    
    
    
    public float calcularNotaFinal(int nroParcial) {
        switch(nroParcial) {
            case 1:
                return Math.max(parcial1, rec1);
            case 2:
                return Math.max(parcial2, rec2);
            case 3:
                return Math.max(parcial3, rec3);
            default:
                return 0;
        }
    }

    // retorna la nota final del primer parcial (considerando recuperatorio)
    public float getNotaFinal1() {
        return calcularNotaFinal(1);
    }

    
    //retorna la nota final del segundo parcial (considerando recuperatorio)
   
    public float getNotaFinal2() {
        return calcularNotaFinal(2);
    }

   
    //retorna la nota final del tercer parcial (considerando recuperatorio)
    public float getNotaFinal3() {
        return calcularNotaFinal(3);
    }

    //Calcula el promedio de las 3 notas finales y retorna el promedio final del alumno en la materia
    public float calcularPromedio() {
        return (getNotaFinal1() + getNotaFinal2() + getNotaFinal3()) / 3.0f;
    }

    
     //Determina si el alumno está aprobado (promedio >= 6) retorna true si está aprobado, false si no
    public boolean estaAprobado() {
        return calcularPromedio() >= 6.0f;
    }

    @Override
    public String toString() {
        return "RegistroNota{" +
                "alumno=" + alumno +
                ", materia=" + materia +
                ", promedio=" + String.format("%.2f", calcularPromedio()) +
                ", estado=" + (estaAprobado() ? "APROBADO" : "NO APROBADO") +
                '}';
    }
}