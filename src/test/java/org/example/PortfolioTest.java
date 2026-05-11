package org.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PortfolioTest {
    Portfolio portfolio1;
    ShareHolding googleShares;
    ShareHolding amazonShares;

    @Before
    public void setUp() throws Exception {
        portfolio1 = new Portfolio();
        googleShares = new ShareHolding("Google", 5, 200);
        amazonShares = new ShareHolding("Amazon", 11, 1000);
    }

    @Test
    public void testAddShareHolding_AddGoogle_IncreasesValue(){
        portfolio1.addShareHolding(googleShares);
        assertEquals(googleShares.getValue(), portfolio1.getValue());
    }

    @Test
    public void testAddShareHolding_AddGoogleAndAmazon_IncreasesValue(){
        portfolio1.addShareHolding(googleShares);
        portfolio1.addShareHolding(amazonShares);
        assertEquals(googleShares.getValue() + amazonShares.getValue(), portfolio1.getValue());
    }

    @Test
    public void testAddShareHolding_GetGoogle_ReturnsGoogle(){
        portfolio1.addShareHolding(googleShares);
        assertEquals(portfolio1.getShareHolding("Google"), googleShares);
    }

    @Test
    public void testAddShareHolding_GetAmazon_ReturnsAmazon(){
        portfolio1.addShareHolding(amazonShares);
        assertEquals(portfolio1.getShareHolding("Amazon"), amazonShares);
    }
}