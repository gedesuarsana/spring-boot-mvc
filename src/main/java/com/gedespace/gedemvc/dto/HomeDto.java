package com.gedespace.gedemvc.dto;

import com.gedespace.gedemvc.models.Home;
import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "this home schema")
public class HomeDto {

 @Schema(description = "home object")
private Home home;

    public Home getHome() {
        return home;
    }

    public void setHome(Home home) {
        this.home = home;
    }
}
