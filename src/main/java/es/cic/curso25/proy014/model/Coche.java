package es.cic.curso25.proy014.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "coche")
public class Coche {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @Column(name = "matricula", unique = true, length = 7, nullable = false) 
    private String matricula; //Alfanúmerico, en este caso española

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @Column(name = "propietario", nullable = false)
    private String propietario;

    //Plaza de la que es propietario
    @OneToOne(mappedBy = "cochePropietario")
    @JsonBackReference
    private Plaza plazaPropietaria;

    //Plaza en la que está aparcado el coche
    //Puede ser su plaza u otra plaza ajena
    @OneToOne(mappedBy = "cocheAparcado")
    @JsonBackReference
    private Plaza plazaAparcada;

    // Multas asociadas
    //Cuando un coche aparca en una plaza que no le pertenece, se le asocia una multa
    //Un coche podrá tener varias multas
    @OneToMany(mappedBy = "coche", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}, orphanRemoval = true)
    @JsonManagedReference
    private List<Multa> multas;


    public Coche(){

    }


    public Coche(Long id, Long version, String matricula, String modelo, String propietario, Plaza plazaPropietaria, Plaza plazaAparcada) {
        this.id = id;
        this.version = version;
        this.matricula = matricula;
        this.modelo = modelo;
        this.propietario = propietario;
        this.plazaPropietaria = plazaPropietaria;
        this.plazaAparcada = plazaAparcada;
    }




    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public Long getVersion() {
        return version;
    }


    public void setVersion(Long version) {
        this.version = version;
    }


    public String getMatricula() {
        return matricula;
    }


    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }


    public String getModelo() {
        return modelo;
    }


    public void setModelo(String modelo) {
        this.modelo = modelo;
    }


    public String getPropietario() {
        return propietario;
    }


    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public Plaza getPlazaPropietaria() {
        return plazaPropietaria;
    }


    public void setPlazaPropietaria(Plaza plazaPropietaria) {
        this.plazaPropietaria = plazaPropietaria;
    }


    public Plaza getPlazaAparcada() {
        return plazaAparcada;
    }


    public void setPlazaAparcada(Plaza plazaAparcada) {
        this.plazaAparcada = plazaAparcada;
    }


    public List<Multa> getMultas() {
        return multas;
    }


    public void setMultas(List<Multa> multas) {
        this.multas = multas;
    }


    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Coche other = (Coche) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }


    @Override
    public String toString() {
        return "Coche [id=" + id + ", version=" + version + ", matricula=" + matricula + ", modelo=" + modelo
                + ", propietario=" + propietario + ", plazaPropietaria=" + plazaPropietaria
                + ", plazaAparcada=" + plazaAparcada + "]";
    }



}


