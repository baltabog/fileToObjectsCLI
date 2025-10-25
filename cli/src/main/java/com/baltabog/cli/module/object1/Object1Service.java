package com.baltabog.cli.module.object1;

import com.baltabog.cli.backbone.service.ServiceInterface;

public class Object1Service implements ServiceInterface<Object1> {

    @Override
    public Class<Object1> getDtoClass() {
        return Object1.class;
    }

}
