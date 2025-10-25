package com.baltabog.cli.backbone.reader;

import com.baltabog.cli.backbone.dto.DtoInterface;

import java.io.IOException;
import java.util.List;

public interface DtoReaderFromFile<D extends DtoInterface> {
    /**
     * @return DTO class.
     */
    Class<D> getDtoClass();

    /**
     * @return checked file name
     */
    String getFileName();

    /**
     * @param dirPath - directory where program can or can not find import file.
     * @return List of objects from file: getFileName()
     */
    List<D> getDtoListFromFile(String dirPath) throws IOException;
}
