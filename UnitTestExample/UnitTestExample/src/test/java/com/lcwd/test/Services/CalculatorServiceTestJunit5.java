package com.lcwd.test.Services;

import Services.CALCULATORSERVICE;
import org.junit.jupiter.api.*;

//@AfterAll
//@BeforeEach
//@AfterEach
//@Tag
//@Nested
public class CalculatorServiceTestJunit5 {
     @BeforeAll
 public static void  init(){
        System.out.println("@BeforeAll");
    }
    @Test
    public void suumanynumberTest(){
        System.out.println("@Test");
        int result= CALCULATORSERVICE.sumanynumber(12,13,14,15);
        int expected=54;
        Assertions.assertEquals(expected,result,"test failed");
    }
}
