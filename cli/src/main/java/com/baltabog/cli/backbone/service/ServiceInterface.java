package com.baltabog.cli.backbone.service;

import com.baltabog.cli.backbone.dto.DtoInterface;

import java.util.logging.Level;
import java.util.logging.Logger;

public interface ServiceInterface<D extends DtoInterface> {
    /**
     * @return DTO class.
     */
    Class<D> getDtoClass();

    /**
     * This property is used only in case of multiple implementation for same DTO.
     * @return ordering
     */
    default int getOrder() {
        return 0;
    }

    /**
     * @param input - DTO which should be processed
     */
    default void process(DtoInterface input) {
        Logger.getLogger("ServiceInterface").log(Level.INFO, "\t" + input.toString());
    }
}
