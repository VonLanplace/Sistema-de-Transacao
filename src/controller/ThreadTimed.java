package controller;

import java.util.concurrent.Semaphore;

public class ThreadTimed extends Thread {
	Semaphore mutexBd;
	Semaphore mutexConsole;
	int ID;
	byte tipo;

	public ThreadTimed(int ID, Semaphore mutexBd, Semaphore mutexConsole) {
		this.ID = ID;
		this.mutexBd = mutexBd;
		this.mutexConsole = mutexConsole;
		tipo = (byte) (ID % 3);
	}

	private void safePrint(String text) {
		try {
			mutexConsole.acquire();
			System.out.println(text);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			mutexConsole.release();
		}
	}

	@Override
	public void run() {
		go();
	}

	private void go() {
		int napTime, workTime, i = 0;

		switch (tipo) {
		case 1:
			napTime = (int) ((Math.random() * 801) + 200);
			workTime = 1000;
			i = 1;
			break;
		case 2:
			napTime = (int) ((Math.random() * 1001) + 500);
			workTime = 1500;
			break;
		case 0:
			napTime = (int) ((Math.random() * 1001) + 1000);
			workTime = 1500;
			break;
		default:
			napTime = 0;
			workTime = 0;
			i = 3;
		}

		while (i < 3) {
			nap(napTime);
			work(workTime);
			i++;
		}
	}

	private void nap(int time) {
		StringBuffer text = new StringBuffer();
		text.append("Thread ").append(ID).append(" - ").append("Calculando");
		safePrint(text.toString());
		try {
			sleep(time);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		text = new StringBuffer();
		text.append("Thread ").append(ID).append(" - ").append("Calculo Terminado");
		safePrint(text.toString());
	}

	private void work(int time) {
		StringBuffer text = new StringBuffer();
		text.append("Thread ").append(ID).append(" - ").append("Acessando BD");
		safePrint(text.toString());
		try {
			mutexBd.acquire();
			sleep(time);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			mutexBd.release();
		}
		text = new StringBuffer();
		text.append("Thread ").append(ID).append(" - ").append("Acesso Terminado");
		safePrint(text.toString());
	}
}
