package com.baltabog.cli.module.object1;

import com.baltabog.cli.backbone.reader.AbstractJsonReader;

public class Object1JsonReader extends AbstractJsonReader<Object1> {

    @Override
    public Class<Object1> getDtoClass() {
        return Object1.class;
    }

    @Override
    public String getFileName() {
        return "Object1.json";
    }
}
