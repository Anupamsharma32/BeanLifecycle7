package org.example;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService  implements DisposableBean {
    Map<Integer,String> mp;
    public CartService(){
        mp=new HashMap<>();
        System.out.println("Cart Service Called");
        mp.put(2,"Anupam");
    }
  @PostConstruct
  public void start(){
      System.out.println("start method");
  }


    public void addToCart(){
        System.out.println("Added to Cart");
    }
    public String getValue(int key){
        return mp.get(key);
    }

    @Override
    public void destroy() throws Exception {
        mp.clear();
        System.out.println("Bean is getting destroyed");

    }
}
