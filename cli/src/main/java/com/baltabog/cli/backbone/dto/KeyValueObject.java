package com.baltabog.cli.backbone.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class KeyValueObject implements DtoInterface {
    private String name;
    private String value;
}
