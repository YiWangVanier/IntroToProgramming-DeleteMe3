package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
public class Course {
    private String id;
    @Setter private String name;

    private static int nextId = 1;

    public Course(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
    }
}
