package org.example;

public class Sterling {
    int amount;

    Sterling(int amount){
        this.amount = amount;
    }

    public int getValue(){
        return this.amount;
    }

    public void multiplyBy(int count){
        this.amount = this.amount * count;
    }

    public void addToValue(Sterling s){
        this.amount += s.getValue();
    }


}
