package com.gedespace.gedemvc.controllers;

import com.gedespace.gedemvc.dto.HomeDto;
import com.gedespace.gedemvc.dto.PeopleDto;
import com.gedespace.gedemvc.dto.ProductDto;
import com.gedespace.gedemvc.entity.Product;
import com.gedespace.gedemvc.models.Home;
import com.gedespace.gedemvc.models.People;
import com.gedespace.gedemvc.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/home")
@Tag(name = "Home Controller", description = "managing home controller") // Groups endpoints
public class HomeController {

    @Autowired
    ProductService productService;

    @Operation(summary = "this is use for get home", description = "for getting home data by search in the system")
    @ApiResponse(responseCode = "200", description = "success",content = @Content(schema = @Schema(implementation = HomeDto.class)))
    @ApiResponse(responseCode = "404", description = "not found")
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

        return new ResponseEntity<>(homeDto, HttpStatus.OK);
    }


    @Operation(summary = "this is use for get people", description = "for getting people data")
    @ApiResponse(responseCode = "200", description = "success")
    @ApiResponse(responseCode = "404", description = "not found")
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


    @Operation(summary = "insert for people", description = "inserting many people at one home")
    @ApiResponse(responseCode = "200", description = "success bro")
    @ApiResponse(responseCode = "500", description = "failed")
    @PostMapping(path = "/people/insert", consumes = "application/json", produces = "application/json")
    public ResponseEntity<HomeDto> insertPeople(@RequestBody PeopleDto peopleDto) {
        HomeDto homeDto = new HomeDto();
        Home home = new Home();
        home.setName("Insert House");
        home.setLevel(30);
        home.setPeopleList(Arrays.asList(peopleDto.getPeople()));
        homeDto.setHome(home);
        return new ResponseEntity<>(homeDto, HttpStatus.OK);
    }


    @Operation(summary = "saving product", description = "this is api forsaving product")
    @ApiResponse(responseCode = "200", description = "ok lestgo")
    @ApiResponse(responseCode = "500", description = "internal server error")
    @PostMapping(path = "/save", produces = "application/json", consumes = "application/json")
    public ResponseEntity<ProductDto> insertProduct(@RequestBody ProductDto productDto) {
        Product product = Product.builder().price(productDto.getPrice()).category(productDto.getCategory()).name(productDto.getName()).description(productDto.getDescription()).build();
        Product result = productService.saveProduct(product);
        ProductDto output = ProductDto.builder().name(result.getName()).category(result.getCategory()).price(result.getPrice()).description(result.getDescription()).build();
        return ResponseEntity.ok(output);
    }


    @Operation(summary = "get all product", description = "this api is using for get all product")
    @ApiResponse(responseCode = "200", description = "ok success")
    @ApiResponse(responseCode = "500", description = "internal server error")
    @GetMapping(path = "/products")
    public ResponseEntity<List<ProductDto>> getAllProduct() {
        List<Product> productList = productService.getAllProduct();
        List<ProductDto> productDtoList = productList.stream().map((product) -> ProductDto.builder().name(product.getName()).price(product.getPrice()).category(product.getCategory()).build()).toList();
        return ResponseEntity.ok(productDtoList);
    }



    @Operation(summary = "delete all product", description = "this api is using for delete all product")
    @ApiResponse(responseCode = "200", description = "ok success")
    @GetMapping(path = "/products/delete")
    public void deleteAllProduct() {
        productService.deleteAllProducts();
    }


}
