package org.example.test.calculators;

import lombok.Getter;
import lombok.Setter;
import org.example.test.model.Product;
import org.openxava.calculators.ICalculator;

import static org.openxava.jpa.XPersistence.getManager;

public class PricePerUnitCalculator implements ICalculator {
    @Setter @Getter
    int productNumber;

    @Override
    public Object calculate() throws Exception {
        Product product = getManager().find(Product.class, productNumber);
        return product.getBigDecimal();
    }
}
