package com.baltabog.cli.backbone.reader;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.dto.KeyValueObject;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class AbstractCSVReader<D extends DtoInterface> implements DtoReaderFromFile<D> {

    @Override
    public List<D> getDtoListFromFile(String dirPath) throws IOException {
        System.out.printf("Read file: %s\n", getFileName());

        Path fileNamePath = Path.of(dirPath, getFileName());
        if (!Files.exists(fileNamePath)) {
            return Collections.emptyList();
        }

        CsvSchema schema = CsvSchema.emptySchema().withHeader();
        ObjectReader reader = new CsvMapper().readerFor(Map.class).with(schema);
        List<Map<String,String>> rawRows = reader.<Map<String, String>>readValues(fileNamePath.toFile()).readAll();

        return rawRows.stream()
                .map(this::transform)
                .toList();
    }

    protected abstract D transform(Map<String, String> rawRow);

    protected List<KeyValueObject> getValuesForHeadersStartingWith(Map<String, String> rawRow, String prefix) {
        return rawRow.keySet().stream()
                .filter(key -> key.startsWith(prefix))
                .map(key -> {
                    KeyValueObject kv = new KeyValueObject();
                    kv.setName(key.substring(5));
                    kv.setValue(rawRow.getOrDefault(key, DtoInterface.DEFAULT_STR));

                    return kv;
                })
                .toList();
    }
}
