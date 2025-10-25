package com.baltabog.cli.module.object1;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.reader.AbstractCSVReader;

import java.util.Map;

public class Object1CSVReader extends AbstractCSVReader<Object1> {

    @Override
    public Class<Object1> getDtoClass() {
        return Object1.class;
    }

    @Override
    public String getFileName() {
        return "Object1.csv";
    }

    @Override
    protected Object1 transform(Map<String, String> rawRow) {
        Object1 ret = new Object1();
        ret.setName(rawRow.getOrDefault("name", DtoInterface.DEFAULT_STR));
        ret.setKnownProperty1(rawRow.getOrDefault("knownProperty1", DtoInterface.DEFAULT_STR));
        ret.setKnownProperty2(rawRow.getOrDefault("knownProperty2", DtoInterface.DEFAULT_STR));
        ret.setCf(getValuesForHeadersStartingWith(rawRow, "cf#_#"));

        return ret;
    }
}
