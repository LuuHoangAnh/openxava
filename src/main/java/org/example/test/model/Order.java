package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.ReferenceView;
import org.openxava.annotations.View;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;

@Entity @Setter @Getter
@View(extendsView = "super.DEFAULT", members = "invoice{invoice}")
@View(name = "NoCustomerNoInvoice",
        members = "year, number, date;"
                    + "details;"
                    + "remark")
public class Order extends CommercialDocument{
    @ManyToOne
    @ReferenceView("NoCustomerNoInvoice")
    Invoice invoice;
}
