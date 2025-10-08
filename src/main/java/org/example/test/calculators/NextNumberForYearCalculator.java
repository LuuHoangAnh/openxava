package org.example.test.calculators;

import lombok.Getter;
import lombok.Setter;
import org.openxava.calculators.ICalculator;
import org.openxava.jpa.XPersistence;

import javax.persistence.*;
import org.openxava.calculators.*;
import org.openxava.jpa.*;

public class NextNumberForYearCalculator implements ICalculator {
    @Getter
    @Setter
    int year;

    @Override
    public Object calculate() throws Exception {
        Query query = XPersistence.getManager()
                .createQuery("select max(i.number) from CommercialDocument i where i.year = :year");
        query.setParameter("year", year);   //gan gia tri cho tham so truy van :year
        Integer lastNumber = (Integer) query.getSingleResult();
        return lastNumber == null ? 1 : lastNumber + 1;
    }
}
