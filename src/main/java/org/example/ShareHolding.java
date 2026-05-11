package org.example;

public class ShareHolding {
    String name;
    Sterling price;
    int amount;

    ShareHolding(String name, int amount, int price){
        this.name = name;
        this.price = new Sterling(price);
        this.amount = amount;
    }

    String getName(){
        return this.name;
    }

    int getPrice(){
        return this.price.getValue();
    }

    int getAmount(){
        return this.amount;
    }

    int getValue(){
        return this.price.getValue() * this.amount;
    }

}
