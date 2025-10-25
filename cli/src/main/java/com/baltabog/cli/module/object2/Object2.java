package com.baltabog.cli.module.object2;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.dto.KeyValueObject;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
public class Object2 implements DtoInterface {
    private String name;
    private String knownProperty1;
    private List<KeyValueObject> cf;
}
