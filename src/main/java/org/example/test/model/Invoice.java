package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.CollectionView;
import org.openxava.annotations.View;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.Collection;

@Getter @Setter @Entity
@View(extendsView = "super.DEFAULT", members ="orders{orders}")
@View(name = "NoCustomerNoInvoice",
        members = "year, number, date;"
                + "details;"
                + "remark")
public class Invoice extends CommercialDocument{
    @OneToMany(mappedBy = "invoice")
    @CollectionView("NoCustomerNoInvoice")
    Collection<Order> orders;
}
