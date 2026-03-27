package com.ekart.product_service.exception;

public class InsufficientStockException  extends RuntimeException{
    public InsufficientStockException(String msg){
        super(msg);
    }
}
