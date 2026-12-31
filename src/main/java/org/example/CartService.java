package org.example;


import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService implements InitializingBean {
    Map<Integer,String> mp;
    public CartService(){
        mp=new HashMap<>();
        System.out.println("Cart Service Called");
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Initialization callback");
    mp.put(2,"Anupam");
    mp.put(1,"Rohit");
    }
    public void addToCart(){
        System.out.println("Added to Cart");
    }
    public String getValue(int key){
        return mp.get(key);
    }
}
