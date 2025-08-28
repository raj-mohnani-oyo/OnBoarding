// package com.example.demo.controllerTest;

// import com.example.demo.controller.FoodItemController;
// import com.example.demo.entity.FoodItem;
// import com.example.demo.services.FoodItemService;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
// import org.springframework.boot.test.mock.mockito.MockBean;
// import org.springframework.test.web.servlet.MockMvc;

// import java.util.List;

// import static org.mockito.Mockito.when;
// import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
// import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @WebMvcTest(FoodItemController.class)
// class FoodItemControllerTest {

//     @Autowired
//     private MockMvc mockMvc;

//     @MockBean
//     private FoodItemService foodItemService;

//     @Test
//     void getAllFoodItems_returnsList() throws Exception {
//         FoodItem f = new FoodItem(1, "Burger", 100.0, null);
//         when(foodItemService.getAllFoodItems()).thenReturn(List.of(f));

//         mockMvc.perform(get("/food-items"))
//             .andExpect(status().isOk())
//             .andExpect(jsonPath("$[0].name").value("Burger"))
//             .andExpect(jsonPath("$[0].price").value(100.0));
//     }
// }
