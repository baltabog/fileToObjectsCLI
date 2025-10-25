package com.baltabog.cli.module.object2;

import com.baltabog.cli.backbone.reader.AbstractJsonReader;

public class Object2JsonReader extends AbstractJsonReader<Object2> {

    @Override
    public Class<Object2> getDtoClass() {
        return Object2.class;
    }

    @Override
    public String getFileName() {
        return "Object2.json";
    }
}
