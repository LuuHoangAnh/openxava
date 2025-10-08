package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.ListProperties;
import org.openxava.annotations.Required;

import javax.persistence.*;
import java.util.Collection;

@Getter @Setter @Entity
public class Author extends Identifiable{

    @Column(length = 50)
    @Required
    String name;

    @OneToMany(mappedBy = "author")
    @ListProperties("number, description, bigDecimal")
    Collection<Product> products;
}
