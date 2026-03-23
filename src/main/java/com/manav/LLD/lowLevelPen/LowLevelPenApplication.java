package com.manav.LLD.lowLevelPen;

import com.manav.LLD.lowLevelPen.module.pen.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LowLevelPenApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LowLevelPenApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("--- Testing Pen Module ---");

		// Test Gel Pen
		System.out.println("\nTesting Gel Pen:");
		IPen gelPen = PenFactory.getPen(PenType.GEL);
		gelPen.start();
		gelPen.write("Hello from Gel Pen!");
		gelPen.close();

		// Test Ball Pen
		System.out.println("\nTesting Ball Pen:");
		IPen ballPen = PenFactory.getPen(PenType.BALL);
		ballPen.start();
		ballPen.write("Hello from Ball Pen!");
		ballPen.close();

		// Test Fountain Pen
		System.out.println("\nTesting Fountain Pen:");
		IPen fountainPen = PenFactory.getPen(PenType.FOUNTAIN);
		fountainPen.start();
		fountainPen.write("Hello from Fountain Pen!");
		fountainPen.close();

		// Test Refillable logic
		System.out.println("\nTesting Refillable Logic:");
		if (gelPen instanceof Refillable) {
			((Refillable) gelPen).refill();
		}

		if (fountainPen instanceof Refillable) {
			((Refillable) fountainPen).refill();
		}

		// Test Pen with custom state
		System.out.println("\nTesting Pen with EMPTY state:");
		IPen emptyPen = PenFactory.getPenWithState(PenType.GEL, PenState.EMPTY);
		emptyPen.start();
		emptyPen.write("This should not work");
		emptyPen.close();

		System.out.println("\n--- Pen Module Testing Completed ---");
	}
}
