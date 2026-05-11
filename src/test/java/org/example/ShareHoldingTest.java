package org.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ShareHoldingTest {
    ShareHolding amazonShareHolding;
    ShareHolding googleShareHolding;
    @Before
    public void setUp() throws Exception {
        int amountHeld = 10;
        int price = 100;
        amazonShareHolding = new ShareHolding("Amazon", amountHeld, price);

        amountHeld = 5;
        price = 200;
        googleShareHolding = new ShareHolding("Google", amountHeld, price);
    }

    @Test
    public void testGetName_Google_ReturnsGoogle(){
        assertEquals("Google", googleShareHolding.getName());
    }

    @Test
    public void testGetName_Amazon_ReturnsAmazon(){
        assertEquals("Amazon", amazonShareHolding.getName());
    }

    @Test
    public void testGetPrice_Amazon_ReturnsPrice(){
        assertEquals(100, amazonShareHolding.getPrice());
    }

    @Test
    public void testGetPrice_Google_ReturnsPrice(){
        assertEquals(200, googleShareHolding.getPrice());
    }

    @Test
    public void testGetPrice_Amazon_ReturnsAmount(){
        assertEquals(10, amazonShareHolding.getAmount());
    }

    @Test
    public void testGetPrice_Google_ReturnsAmount(){
        assertEquals(5, googleShareHolding.getAmount());
    }

    @Test
    public void testGetValue_Amazon_ReturnsPriceTimesAmount(){
        int price = amazonShareHolding.getPrice();
        int amount = amazonShareHolding.getAmount();

        assertEquals(price * amount, amazonShareHolding.getValue());
    }

    @Test
    public void testGetValue_Google_ReturnsPriceTimesAmount(){
        int price = googleShareHolding.getPrice();
        int amount = googleShareHolding.getAmount();

        assertEquals(price * amount, googleShareHolding.getValue());
    }

}