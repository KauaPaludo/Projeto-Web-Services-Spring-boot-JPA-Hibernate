package com.projetowebservices.course.entities;

public enum Category {

    WAITING_PAYMENT(1),
    PAID(2),
    SHIPPED(3),
    DELIVERED(4),
    CANCELED(5);

    private int code;

    private Category(int code){
        this.code=code;
    }
    public int getCode(){
        return code;
    }

    public static Category valueOf (int code){
        for (Category value : Category.values()){
            if(value.getCode() == code){
                return value;
            }
        }
        throw new IllegalArgumentException("Invalid Category Code");
    }
}
