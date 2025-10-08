package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import lombok.*;
import org.openxava.annotations.Required;
import org.openxava.annotations.View;

import javax.persistence.*;

@Entity
@Getter
@Setter
@View(name = "Simple", members = "number, name")
public class Customer {
    @Id
    @Column(length = 6)
    int number;

    @Column(length = 50)
    @Required
    String name;

    @Embedded
    Address address;
}
