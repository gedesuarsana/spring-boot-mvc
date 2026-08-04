package com.gedespace.gedemvc.models;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "people")
public class People {

    @Schema(description = "name",example = "name sample")
    private String name;
    @Schema(description = "height",example = "height sample")
    private int height;
    @Schema(description = "weight",example = "weight sample")
    private int weight;
    @Schema(description = "age",example = "age sample")
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
