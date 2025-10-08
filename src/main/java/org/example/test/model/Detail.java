package org.example.test.model;

import lombok.Getter;
import lombok.Setter;
import org.example.test.calculators.PricePerUnitCalculator;
import org.openxava.annotations.DefaultValueCalculator;
import org.openxava.annotations.Depends;
import org.openxava.annotations.Money;
import org.openxava.annotations.PropertyValue;

import javax.persistence.Embeddable;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import java.math.BigDecimal;

@Embeddable @Getter @Setter
public class Detail {
    int quantity;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    Product product;

    @Money
    @Depends("pricePerUnit, quantity")
    public BigDecimal getAmount() {
        if (pricePerUnit == null)
            return BigDecimal.ZERO;
        return new BigDecimal(quantity).multiply(pricePerUnit);
    }

    @DefaultValueCalculator(value = PricePerUnitCalculator.class,
                    properties = @PropertyValue(name = "productNumber", from = "product.number"))
    @Money
    BigDecimal pricePerUnit;
}
