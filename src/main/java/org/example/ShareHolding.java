package org.example;

public class ShareHolding {
    String name;
    int price;
    int amount;

    ShareHolding(String name, int amount, int price){
        this.name = name;
        this.price = price;
        this.amount = amount;
    }

    String getName(){
        return this.name;
    }

    int getPrice(){
        return this.price;
    }

    int getAmount(){
        return this.amount;
    }

    int getValue(){
        return this.price * this.amount;
    }

}
