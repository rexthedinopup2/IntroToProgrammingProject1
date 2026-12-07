package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@EqualsAndHashCode
@Getter
@Setter

public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId;
}
