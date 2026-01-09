package com.example.arithmeticExpression;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ArithmeticExpressionApplication {

	public static void main(String[] args) {
//		SpringApplication.run(ArithmeticExpressionApplication.class, args);

        ArithmeticExpression two = new Number(2);

        ArithmeticExpression one = new Number(1);

        ArithmeticExpression seven = new Number(7);

        ArithmeticExpression addExpression = new Expression(one,seven, Operation.ADD);

        ArithmeticExpression parentExpression = new Expression(two,addExpression, Operation.MULTIPLY);

        System.out.println(parentExpression.evaluate());

	}

}
