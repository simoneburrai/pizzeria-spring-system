package com.example.pizzeria.configurations;

import com.example.pizzeria.classes.Drink;
import com.example.pizzeria.classes.Pizza;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class PizzeriaConfig {


//    ------------------PIZZE-------------
    @Bean
    public Pizza margherita(){
        return new Pizza("margherita", List.of("mozzarella", "pomodoro", "basilico"), 6.50);
    }
    @Bean
    public Pizza diavola(){
        return new Pizza("diavola", List.of("mozzarella", "pomodoro", "salsiccia piccante"), 7.50);
    }
    @Bean
    public Pizza quattroFormaggi(){
        return new Pizza("quattro formaggi", List.of("mozzarella", "pomodoro", "gorgonzola", "pecorino", "grana padano"), 8.00);
    }
    @Bean
    public Pizza marinara() {
        return new Pizza("marinara", List.of("pomodoro", "aglio", "origano", "olio EVO"), 5.00);
    }
    @Bean
    public Pizza capricciosa() {
        return new Pizza("capricciosa", List.of("mozzarella", "pomodoro", "prosciutto cotto", "funghi", "carciofi", "olive"), 9.00);
    }
    @Bean
    public Pizza vegetariana() {
        return new Pizza("vegetariana", List.of("mozzarella", "pomodoro", "zucchine", "melanzane", "peperoni"), 8.50);
    }
    @Bean
    public Pizza boscaiola() {
        return new Pizza("boscaiola", List.of("mozzarella", "funghi", "salsiccia"), 8.50);
    }
    @Bean
    public Pizza bufalina() {
        return new Pizza("bufalina", List.of("mozzarella di bufala", "pomodoro", "basilico"), 9.50);
    }
    @Bean
    public Pizza napoli() {
        return new Pizza("napoli", List.of("mozzarella", "pomodoro", "acciughe", "capperi"), 7.50);
    }
    @Bean
    public Pizza tonnoECipolla() {
        return new Pizza("tonno e cipolla", List.of("mozzarella", "pomodoro", "tonno", "cipolla rossa"), 8.50);
    }

//    ----------DRINKS---------------
    @Bean
    public Drink cocaCola(){
        return new Drink("coca-cola", 0, 3.00);
    }
    @Bean
    public Drink acqua(){
        return new Drink("acqua", 0, 1.00);
    }
    @Bean
    public Drink fanta(){
        return new Drink("fanta", 0, 3.00);
    }
    @Bean
    public Drink birra(){
        return new Drink("cbirra", 4.5, 3.50);
    }
    @Bean
    public Drink vinoRosso(){
        return new Drink("vino rosso", 13, 6.00);
    }
    @Bean
    public Drink sprite() {
        return new Drink("sprite", 0, 3.00);
    }
    @Bean
    public Drink chinotto() {
        return new Drink("chinotto", 0, 3.00);
    }
    @Bean
    public Drink birraArtigianale() {
        return new Drink("birra artigianale IPA", 6.5, 5.50);
    }
    @Bean
    public Drink vinoBianco() {
        return new Drink("prosecco", 11, 5.00);
    }
    @Bean
    public Drink caffe() {
        return new Drink("caffè espresso", 0, 1.50);
    }


}
