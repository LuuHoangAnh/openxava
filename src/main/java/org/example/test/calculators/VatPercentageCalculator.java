package org.example.test.calculators;

import org.example.test.until.InvoicingPreferences;
import org.openxava.calculators.ICalculator;

public class VatPercentageCalculator implements ICalculator {

    @Override
    public Object calculate() throws Exception {
        return InvoicingPreferences.getDefaultVatPercentage();
    }
}
