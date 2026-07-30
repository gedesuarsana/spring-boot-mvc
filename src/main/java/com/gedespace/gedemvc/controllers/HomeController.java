package com.gedespace.gedemvc.controllers;

import com.gedespace.gedemvc.dto.HomeDto;
import com.gedespace.gedemvc.dto.PeopleDto;
import com.gedespace.gedemvc.models.Home;
import com.gedespace.gedemvc.models.People;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/home")
@Tag(name="Home Controller",description = "managing home controller") // Groups endpoints
public class HomeController {


    @GetMapping(produces = "application/json")
    public ResponseEntity<HomeDto> getHome() {
        People firstPeople = new People();
        firstPeople.setAge(10);
        firstPeople.setName("tinki");
        firstPeople.setHeight(150);
        firstPeople.setWeight(40);

        List<People> peopleList = Arrays.asList(firstPeople);

        Home home = new Home();
        home.setName("big house");
        home.setLevel(2);
        home.setPeopleList(peopleList);

        HomeDto homeDto = new HomeDto();
        homeDto.setHome(home);

        return  new ResponseEntity<>(homeDto, HttpStatus.OK);
    }


    @GetMapping(value = "/people", produces = "application/json")

    public ResponseEntity<PeopleDto> getPeopleByName(@RequestParam String name) {

        PeopleDto peopleDto = new PeopleDto();
        People people = new People();
        people.setName(name);
        people.setAge(name.length());
        people.setHeight(name.length() * 10);
        people.setWeight(name.length() * 20);
        peopleDto.setPeople(people);
        return new ResponseEntity<>(peopleDto, HttpStatus.OK);
    }



    @Operation(summary = "insert for people",description = "inserting many people at one home")
    @ApiResponse(responseCode = "200",description = "success bro")
    @ApiResponse(responseCode="500",description = "failed")
    @PostMapping(path="/people/insert", consumes = "application/json",produces = "application/json")
    public ResponseEntity<HomeDto> insertPeople(@RequestBody PeopleDto peopleDto){
        HomeDto homeDto = new HomeDto();
        Home home = new Home();
        home.setName("Insert House");
        home.setLevel(30);
        home.setPeopleList(Arrays.asList(peopleDto.getPeople()));
        homeDto.setHome(home);
        return new ResponseEntity<>(homeDto,HttpStatus.OK);
    }


}
