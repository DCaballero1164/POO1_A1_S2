package model;
/**
* Clase que representa la dirección de un cliente.
*/
public class Direccion {
    private String calle;
    private String numero;
    private String ciudad;
    private String region;

    /**
     * Constructor de la clase Direccion.
     * @param calle Calle del domicilio.
     * @param numero Numero del domicilio.
     * @param ciudad Ciudad del domicilio.
     * @param region Region del domicilio.
     */

    public Direccion(String calle, String numero, String ciudad, String region) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.region = region;
    }
    /**
     * Getters
     */

    public String getCalle() {
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getRegion() {
        return region;
    }

    /**
     * Setters
     */

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    /**
     * Método toString
     */
    @Override
    public String toString() {
        return "Direccion{" +
                "calle='" + getCalle() + '\'' +
                ", numero='" + getNumero() + '\'' +
                ", ciudad='" + getCiudad() + '\'' +
                ", region='" + getRegion() + '\'' +
                '}';
    }
}

