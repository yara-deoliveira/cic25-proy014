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

    @Column(name = "codigo", nullable = false)
    private String codigo;

    @Column(name = "ocupada", nullable = false)
    private boolean ocupada;

    @ManyToOne
    @JoinColumn(name = "garaje_id", nullable = false)
    @JsonBackReference
    private Garaje garaje;

    //Coche dueño de la plaza
    //Cada coche es dueño de una plaza
    //No puede ser null, siempre tiene un propietario (OBLIGATORIO)
    @OneToOne
    @JoinColumn(name = "coche_propietario_id", unique = true, nullable = false)
    @JsonManagedReference
    private Coche cochePropietario;

    //Coche aparcado actualmente
    //Un coche puede estar aparcado en su plaza o en una plaza ajena
    //La plaza puede ser null si se encuentra vacía (OPCIONAL)
    @OneToOne
    @JoinColumn(name = "coche_aparcado_id", unique = true, nullable = true)
    @JsonManagedReference
    private Coche cocheAparcado;


    public Plaza(){

    }


    public Plaza(Long id, Long version, String codigo, boolean ocupada, Garaje garaje, Coche cochePropietario,
            Coche cocheAparcado) {
        this.id = id;
        this.version = version;
        this.codigo = codigo;
        this.ocupada = ocupada;
        this.garaje = garaje;
        this.cochePropietario = cochePropietario;
        this.cocheAparcado = cocheAparcado;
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


    public Coche getCochePropietario() {
        return cochePropietario;
    }



    public void setCochePropietario(Coche cochePropietario) {
        this.cochePropietario = cochePropietario;
    }



    public Coche getCocheAparcado() {
        return cocheAparcado;
    }



    public void setCocheAparcado(Coche cocheAparcado) {
        this.cocheAparcado = cocheAparcado;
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
                + garaje + ", cochePropietario=" + cochePropietario + ", cocheAparcado=" + cocheAparcado + "]";
    }



}
