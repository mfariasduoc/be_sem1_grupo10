package com.duoc.batch_demo.processor;

import com.duoc.batch_demo.model.InteresCuenta;
import org.springframework.batch.item.ItemProcessor;

public class InteresItemProcessor implements ItemProcessor<InteresCuenta, InteresCuenta> {

    @Override
    public InteresCuenta process(InteresCuenta item) throws Exception {
        if (item.getSaldoOriginal() == null) {
            return null; // omite registros sin saldo
        }

        double tasa = 0.0;
        if ("AHORRO".equalsIgnoreCase(item.getTipo())) {
            tasa = 0.05; // 5% interes
        } else if ("PRESTAMO".equalsIgnoreCase(item.getTipo())) {
            tasa = -0.02; // -2% cargo
        }

        double interes = item.getSaldoOriginal() * tasa;
        item.setInteresAplicado(interes);
        item.setSaldoFinal(item.getSaldoOriginal() + interes);

        return item;
    }
}