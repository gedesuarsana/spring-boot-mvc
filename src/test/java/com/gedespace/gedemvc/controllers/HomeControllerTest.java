package com.gedespace.gedemvc.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gedespace.gedemvc.dto.PeopleDto;
import com.gedespace.gedemvc.entity.Product;
import com.gedespace.gedemvc.models.People;
import com.gedespace.gedemvc.services.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private ProductService productService;

    @Test
    void getHome_returnsHardcodedHomeWithOnePerson() throws Exception {
        mockMvc.perform(get("/home"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.home.name").value("big house"))
                .andExpect(jsonPath("$.home.level").value(2))
                .andExpect(jsonPath("$.home.peopleList[0].name").value("tinki"))
                .andExpect(jsonPath("$.home.peopleList[0].age").value(10));
    }

    @Test
    void getPeopleByName_derivesAgeHeightWeightFromNameLength() throws Exception {
        mockMvc.perform(get("/home/people").param("name", "gede"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.people.name").value("gede"))
                .andExpect(jsonPath("$.people.age").value(4))
                .andExpect(jsonPath("$.people.height").value(40))
                .andExpect(jsonPath("$.people.weight").value(80));
    }

    @Test
    void insertPeople_wrapsSubmittedPersonInInsertHouse() throws Exception {
        People person = new People();
        person.setName("gede");
        person.setAge(30);
        person.setHeight(170);
        person.setWeight(65);
        PeopleDto requestBody = new PeopleDto();
        requestBody.setPeople(person);

        mockMvc.perform(post("/home/people/insert")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(requestBody)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.home.name").value("Insert House"))
                .andExpect(jsonPath("$.home.level").value(30))
                .andExpect(jsonPath("$.home.peopleList[0].name").value("gede"));
    }

    @Test
    void insertProduct_savesAndReturnsProduct() throws Exception {
        Product saved = Product.builder()
                .id(1L)
                .name("Chair")
                .description("Wooden chair")
                .category("Furniture")
                .price(100)
                .build();
        when(productService.saveProduct(any(Product.class))).thenReturn(saved);

        String requestBody = """
                {"name":"Chair","description":"Wooden chair","category":"Furniture","price":100}
                """;

        mockMvc.perform(post("/home/save")
                        .contentType("application/json")
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Chair"))
                .andExpect(jsonPath("$.category").value("Furniture"))
                .andExpect(jsonPath("$.price").value(100));
    }

    @Test
    void getAllProduct_returnsProductsFromService() throws Exception {
        Product first = Product.builder().id(1L).name("Chair").category("Furniture").price(100).build();
        Product second = Product.builder().id(2L).name("Table").category("Furniture").price(200).build();
        when(productService.getAllProduct()).thenReturn(List.of(first, second));

        mockMvc.perform(get("/home/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Chair"))
                .andExpect(jsonPath("$[1].name").value("Table"));
    }

    @Test
    void deleteAllProduct_callsServiceDeleteAll() throws Exception {
        mockMvc.perform(get("/home/products/delete"))
                .andExpect(status().isOk());

        verify(productService, times(1)).deleteAllProducts();
    }
}