package br.com.luizxavier.poo1.utils;

public class Utils {

    public String[] getNullPropertyNames(Object source) {
        
        final var properties = org.springframework.beans.BeanUtils.getPropertyDescriptors(source.getClass());
}
