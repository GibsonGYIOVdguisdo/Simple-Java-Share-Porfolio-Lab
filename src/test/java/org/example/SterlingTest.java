package org.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class SterlingTest {
    Sterling value;
    Sterling three;

    @Before
    public void setupTests(){
        this.value = new Sterling(1);
        this.three = new Sterling(3);
    }

    @Test
    public void testMultiply_OneByTwo_ReturnsTwo() {
        this.value.multiplyBy(2);
        assertEquals(2,  this.value.getValue());
    }

    @Test
    public void testMultiply_OneByThree_ReturnsThree() {
        this.value.multiplyBy(3);
        assertEquals(3,  this.value.getValue());
    }

    @Test
    public void testAddToValue_OnePlusOne_ReturnsTwo() {
        this.value.addToValue(value);
        assertEquals(2, value.getValue());
    }

    @Test
    public void testAddToValue_OnePlusThree_ReturnsFour() {
        this.value.addToValue(three);
        assertEquals(4, value.getValue());
    }


}