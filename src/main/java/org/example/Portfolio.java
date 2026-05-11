package org.example;

import java.util.HashMap;

public class Portfolio {
    HashMap<String, ShareHolding> shareHoldings;

    Portfolio(){
        shareHoldings = new HashMap<>();
    }

    public void addShareHolding(ShareHolding shareHolding){
        shareHoldings.put(shareHolding.getName(), shareHolding);
    }

    public ShareHolding getShareHolding(String name){
        return shareHoldings.get(name);
    }

    public int getValue(){
        int total = 0;
        for (ShareHolding shareHolding: shareHoldings.values()){
            total += shareHolding.getValue();
        }
        return total;
    }
}
