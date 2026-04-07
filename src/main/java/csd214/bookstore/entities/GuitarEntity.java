package csd214.bookstore.entities;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.util.Objects;

@Entity
@DiscriminatorValue("GUITAR")
public class GuitarEntity extends ProductEntity {

    @Column(name = "old_tension")
    private String oldTension;

    public GuitarEntity() {
        super();
    }

    public GuitarEntity(String name, Double price, String oldTension) {
        super(name, price);
        this.oldTension = oldTension;
    }

    public String getStringTension(){
        return oldTension;
    }

    public void setStringTension(String oldTension) {
        this.oldTension = oldTension;

}
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GuitarEntity guitarEntity)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(oldTension, guitarEntity.oldTension);
    }

    @Override
    public int hashCode(){return Objects.hash(super.hashCode(), oldTension);}

    @Override
    public String toString(){
        return "GuitarEntity{" +
                "oldTension='" + oldTension + '\'' +
                "}" + super.toString();
    }

}
