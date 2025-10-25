package com.baltabog.cli.module.object2;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.reader.AbstractCSVReader;

import java.util.Map;

public class Object2CSVReader extends AbstractCSVReader<Object2> {

    @Override
    public Class<Object2> getDtoClass() {
        return Object2.class;
    }

    @Override
    public String getFileName() {
        return "Object2.csv";
    }
    
    @Override
    protected Object2 transform(Map<String, String> rawRow) {
        Object2 ret = new Object2();
        ret.setName(rawRow.getOrDefault("name", DtoInterface.DEFAULT_STR));
        ret.setKnownProperty1(rawRow.getOrDefault("knownProperty1", DtoInterface.DEFAULT_STR));
        ret.setCf(getValuesForHeadersStartingWith(rawRow, "cf#_#"));

        return ret;
    }
}
