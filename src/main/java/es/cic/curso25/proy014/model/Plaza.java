package es.cic.curso25.proy014.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "plaza")
public class Plaza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    @Column(name = "codigo")
    private String codigo; //Plazas con código alfanumérico
    @Column(name = "ocupada")
    private boolean ocupada;

    //Relación varios a uno con garaje
    //Un garaje con varias plazas
    @ManyToOne
    @JoinColumn(name = "garaje_id")
    @JsonBackReference
    private Garaje garaje;

    //Relación uno a uno con coche
    //Cada coche tiene una plaza
    @OneToOne
    @JoinColumn(name = "coche_id", unique = true)
    @JsonManagedReference
    private Coche coche;


    public Plaza(){

    }


    public Plaza(Long id, Long version, String codigo, boolean ocupada, Garaje garaje, Coche coche) {
        this.id = id;
        this.version = version;
        this.codigo = codigo;
        this.ocupada = ocupada;
        this.garaje = garaje;
        this.coche = coche;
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


    public String getCodigo() {
        return codigo;
    }


    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }


    public boolean isOcupada() {
        return ocupada;
    }


    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }


    public Garaje getGaraje() {
        return garaje;
    }


    public void setGaraje(Garaje garaje) {
        this.garaje = garaje;
    }


    public Coche getCoche() {
        return coche;
    }


    public void setCoche(Coche coche) {
        this.coche = coche;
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
        Plaza other = (Plaza) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }


    @Override
    public String toString() {
        return "Plaza [id=" + id + ", version=" + version + ", codigo=" + codigo + ", ocupada=" + ocupada + ", garaje="
                + garaje + ", coche=" + coche + "]";
    }






}
