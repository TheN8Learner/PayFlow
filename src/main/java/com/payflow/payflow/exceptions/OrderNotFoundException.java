package com.payflow.payflow.exceptions;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long id) {

        super("Order " + id + " not Found!");
    }
}
