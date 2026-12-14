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
    private static int nextId++;

    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null) || departmentName.isBlank(){
            return false;
        }
        return true;

    }
}
