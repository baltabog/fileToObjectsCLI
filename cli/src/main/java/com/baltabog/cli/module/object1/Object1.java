package com.baltabog.cli.module.object1;

import com.baltabog.cli.backbone.dto.DtoInterface;
import com.baltabog.cli.backbone.dto.KeyValueObject;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
public class Object1 implements DtoInterface {
    private String name;
    private String knownProperty1;
    private String knownProperty2;
    private List<KeyValueObject> cf;
}
