package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
public class Student {
    private String id;
    @Setter private String name;

    private static int nextId = 1;

    public Student(String name) {
        this.name = name;
        this.id = String.format("%04d", nextId++);
    }
}
