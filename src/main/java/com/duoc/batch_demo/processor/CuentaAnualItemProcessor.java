package com.duoc.batch_demo.processor;

import com.duoc.batch_demo.model.CuentaAnual;
import org.springframework.batch.item.ItemProcessor;

public class CuentaAnualItemProcessor implements ItemProcessor<CuentaAnual, CuentaAnual> {

    @Override
    public CuentaAnual process(CuentaAnual item) throws Exception {
        if (item.getCuentaId() == null || item.getCuentaId().isBlank()) {
            return null;
        }

        // reemplaza la descripcion si esta vacia
        if (item.getDescripcion() == null || item.getDescripcion().isBlank()) {
            item.setDescripcion("SIN DESCRIPCION REGISTRADA");
        } else {
            item.setDescripcion(item.getDescripcion().toUpperCase().trim());
        }

        return item;
    }
}