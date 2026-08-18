 package com.duoc.batch_demo.processor;

import com.duoc.batch_demo.model.Transaccion;
import org.springframework.batch.item.ItemProcessor;

public class TransaccionItemProcessor implements ItemProcessor<Transaccion, Transaccion> {

    @Override
    public Transaccion process(Transaccion item) throws Exception {
        // mnejo de errores, se filtran registros con montos invalidos
        if (item.getMonto() == null || item.getMonto() <= 0) {
            System.err.println(" REGISTRO OMITIDO: Monto invalido en transaccion ID " + item.getId());
            return null; // retorna null para descartar el registro de la BD
        }

        // transformacion: detectar anomalia
        if (item.getMonto() > 1000000) {
            item.setEstado("ANOMALIA_DETECTADA");
        } else {
            item.setEstado("NORMAL");
        }

        return item;
    }
}