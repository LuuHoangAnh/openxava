package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.*;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Setter
@Getter
public class Product {
    @Id
    @Column(length = 9)
    int number;

    @Money
    BigDecimal bigDecimal;  //price

    @Required
    @Column(length = 50)
    String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @DescriptionsList
    Author author;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @DescriptionsList
    Category category;

    @Files
    @Column(length = 32)
    String photo;

    @TextArea
    String remarks;
}
