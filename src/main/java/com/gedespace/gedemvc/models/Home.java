package com.gedespace.gedemvc.models;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;




@Schema(description = "home object data")
public class Home {

    @Schema(description = "name",example = "antonio")
    private String name;
    @Schema(description = "level",example = "1")
    private int level;

    @Schema(description = "people",example = "people list")
    private List<People> peopleList;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<People> getPeopleList() {
        return peopleList;
    }

    public void setPeopleList(List<People> peopleList) {
        this.peopleList = peopleList;
    }
}
