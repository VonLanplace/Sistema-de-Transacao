package view;

import java.util.concurrent.Semaphore;

import controller.ThreadTimed;

public class Main {

	public static void main(String[] args) {
		Semaphore mutexBd = new Semaphore(1);
		Semaphore mutexConsole = new Semaphore(1);

		for (int i = 0; i < 21; i++) {
			ThreadTimed t = new ThreadTimed(i, mutexBd, mutexConsole);
			t.start();
		}
	}

}
