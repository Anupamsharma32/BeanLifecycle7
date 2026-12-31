package org.example;


import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService   {
    Map<Integer,String> mp;
    public CartService(){
        mp=new HashMap<>();
        System.out.println("Cart Service Called");
    }
  public void start(){
      System.out.println("start method");
  }


    public void addToCart(){
        System.out.println("Added to Cart");
    }
    public String getValue(int key){
        return mp.get(key);
    }
}
