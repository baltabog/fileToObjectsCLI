package com.baltabog.cli.backbone.reader;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public abstract class AbstractJsonReader <D extends DtoInterface> implements DtoReaderFromFile<D> {

    @Override
    public List<D> getDtoListFromFile(String dirPath) throws IOException {
        System.out.printf("Read file: %s\n", getFileName());

        Path fileNamePath = Path.of(dirPath, getFileName());
        if (!Files.exists(fileNamePath)) {
            return Collections.emptyList();
        }

        ObjectMapper objectMapper = new ObjectMapper();
        CollectionType listType = objectMapper.getTypeFactory()
                .constructCollectionType(List.class, getDtoClass());
        return  objectMapper.readValue(fileNamePath.toFile(), listType);
    }

}
