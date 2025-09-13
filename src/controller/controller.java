package controller;

import java.util.concurrent.Semaphore;

public class controller extends Thread {
	private String direcao;
	private Semaphore semaphore;

	public controller(String _direcao, Semaphore _semaphore) {
		this.direcao = _direcao;
		this.semaphore = _semaphore;
	}

	public void run() {
		cruzamento();
	}

	private void cruzamento() {
		try {
			semaphore.acquire();
			sleep(500); // tempo de travesia 
			System.out.println("carro-" + threadId() + " atravesando na direcao: " + direcao);
		} catch (Exception e) {
		  String msg = e.getMessage();
		  System.err.println(msg);
		} finally {
			semaphore.release();
		}

	}
}
