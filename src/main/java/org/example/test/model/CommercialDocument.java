package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.example.test.calculators.NextNumberForYearCalculator;
import org.example.test.calculators.VatPercentageCalculator;
import org.openxava.annotations.*;
import org.openxava.calculators.CurrentDateCalculator;
import org.openxava.calculators.CurrentYearCalculator;

import javax.persistence.*;
import javax.validation.constraints.Digits;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

@Entity
@Getter
@Setter
@View(members =
        "year, number, date;"
            + "data {"
                +"customer;"
                +"details;"
                +"remark"
            + "}"
)
abstract public class CommercialDocument extends Identifiable{

    @Column(length = 4)
    @DefaultValueCalculator(CurrentYearCalculator.class) //current year
    int year;

    @Column(length = 6)
    @DefaultValueCalculator(value = NextNumberForYearCalculator.class //next number
            , properties = @PropertyValue(name = "year"))
    int number;

    @Required
    @DefaultValueCalculator(CurrentDateCalculator.class)    //current date
    Date date;

    @ReferenceView("Simple")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    Customer customer;

    @ElementCollection
    @ListProperties("product.number, product.description, quantity, pricePerUnit, " +
    "amount+["
        + "commercialDocument.vatPercentage,"
        + "commercialDocument.vat,"
        + "commercialDocument.totalAmount"
        + "]"
    )
    Collection<Detail> details;

    @Stereotype("MEMO") //giong textarea
    String remark;

    @DefaultValueCalculator(VatPercentageCalculator.class)
    @Digits(integer = 2, fraction = 0)
    BigDecimal vatPercentage;

    @ReadOnly
    @Stereotype("MONEY")
    @Calculation("sum(details.amount) * vatPercentage / 100")
    BigDecimal vat;

    @ReadOnly
    @Stereotype("MONEY")
    @Calculation("sum(details.amount) + vat")
    BigDecimal totalAmount;
}
