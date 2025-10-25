package com.baltabog.cli.module.object2;

import com.baltabog.cli.backbone.service.ServiceInterface;

public class Object2Service implements ServiceInterface<Object2> {

    @Override
    public Class<Object2> getDtoClass() {
        return Object2.class;
    }

}
