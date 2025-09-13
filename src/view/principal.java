package view;
import java.util.concurrent.Semaphore;

import controller.controller;
public class principal {

	public static void main(String[] args) {
		Semaphore semaphore = new Semaphore(1);
		String[] direcao = { "Norte", "Sul", "Leste", "Oeste" };
		for(int i = 0; i < 4;i++) {
			Thread carro = new controller(direcao[i],semaphore);
			carro.start();
		}

	}

}
