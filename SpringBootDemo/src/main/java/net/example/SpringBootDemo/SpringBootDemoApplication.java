package net.example.SpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Random;
import java.util.Scanner;


//@SpringBootApplication
public class SpringBootDemoApplication {

	public static void main(String[] args) {
		int num, attempts = 0;
		Scanner scanner = new Scanner(System.in);
		boolean retry = true;
		Random numberGenerator = new Random();
		int randomNumber = numberGenerator.nextInt(11);
//		System.out.printf("Random number is: %d\n", randomNumber);
		System.out.println("I am thinking of a number between 0 and 10.\nTry to guess what it is : ");
		while (retry) {
			num = scanner.nextInt();
			if (num == randomNumber) {
				System.out.println("Great! you have guessed the right number :)");
				retry = false;
//				break;
			} else {
				System.out.println("Take another guess: ");
				attempts++;
			}

		}

		System.out.printf("It took you %d attempts to guess the number", ++attempts);
	}

}
