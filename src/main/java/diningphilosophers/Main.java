package main.java.diningphilosophers;

import java.util.concurrent.Semaphore;

public class Main {

    private static final int NUMBER_OF_PHILOSOPHERS = 5;

    public static void main(String[] args) {

        Semaphore[] forks = new Semaphore[NUMBER_OF_PHILOSOPHERS];
        for (int i = 0; i < NUMBER_OF_PHILOSOPHERS; i++) {
            forks[i] = new Semaphore(1, true);
        }

        Semaphore butler = new Semaphore(NUMBER_OF_PHILOSOPHERS - 1, true);

        Thread[] philosophers = new Thread[NUMBER_OF_PHILOSOPHERS];
        for (int i = 0; i < NUMBER_OF_PHILOSOPHERS; i++) {
            Semaphore leftFork = forks[i];
            Semaphore rightFork = forks[(i + 1) % NUMBER_OF_PHILOSOPHERS];

            philosophers[i] = new Thread(
                    new main.java.diningphilosophers.Philosopher(i, leftFork, rightFork, butler),
                    "Philosopher-" + i
            );
            philosophers[i].start();
        }
    }
}
