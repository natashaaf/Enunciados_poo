import java.time.LocalDate;
import java.time.Period;

public class Titular {
    static char SEXO = 'M'; //constante sempre maisucla
    private String nombre;
    private LocalDate fechanacimiento;
    private String DNI;
    private String direccion;
    private char sexo;

    public Titular(){ // isso significa que sera por defecto

    }

    public Titular(String nombre, LocalDate fechanacimiento, char sexo, String direccion, String DNI) {
        this.nombre = nombre;
        this.fechanacimiento = fechanacimiento;
        this.sexo = sexo;
        this.direccion = "";
        this.DNI = "";
        comprobarSexo(sexo);
    }

    public Titular(String nombre, LocalDate fechanacimiento, String DNI, String direccion, char sexo) {
        this.nombre = nombre;
        this.fechanacimiento = fechanacimiento;
        this.DNI = DNI;
        this.direccion = direccion;
        this.sexo = sexo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechanacimiento() {
        return fechanacimiento;
    }

    public void setFechanacimiento(LocalDate fechanacimiento) {
        this.fechanacimiento = fechanacimiento;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public static char getSexo() {
        return SEXO;
    }

    public static void setSexo(char sexo) {
        Titular.SEXO = sexo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


    public boolean esMayorDeEdad(LocalDate fechanacimiento) {
//        if (LocalDate.now().getYear() - fechanacimiento.getYear() >= 18) { //Com get.year vc transforma a data para inteiro
//            return true;
//        }
        Period periodo = Period.between(fechanacimiento, LocalDate.now());  //Aqui leva em consideraçao q a pessoa ainda n completou niver
        return periodo.getYears() >= 18;
    }
    public void comprobarSexo(char sexo) {
        if (sexo == 'M') {
            Titular.SEXO = sexo;
        }  else
            Titular.SEXO = 'H';
        }

    @Override
    public String toString() {
        return "Titular{" +
                "nombre='" + nombre + '\'' +
                ", fechanacimiento=" + fechanacimiento +
                ", DNI='" + DNI + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}




