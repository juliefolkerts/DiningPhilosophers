package main.java.diningphilosophers;

import java.util.concurrent.Semaphore;

public class MainDeadlock {

    private static final int NUMBER_OF_PHILOSOPHERS = 5;

    public static void main(String[] args) {

        Semaphore[] forks = new Semaphore[NUMBER_OF_PHILOSOPHERS];
        for (int i = 0; i < NUMBER_OF_PHILOSOPHERS; i++) {
            forks[i] = new Semaphore(1);
        }

        Thread[] philosophers = new Thread[NUMBER_OF_PHILOSOPHERS];
        for (int i = 0; i < NUMBER_OF_PHILOSOPHERS; i++) {
            Semaphore leftFork = forks[i];
            Semaphore rightFork = forks[(i + 1) % NUMBER_OF_PHILOSOPHERS];

            philosophers[i] = new Thread(
                    new PhilosopherDeadlock(i, leftFork, rightFork),
                    "Philosopher-" + i
            );
            philosophers[i].start();
        }
    }
}


//Modifier 'public' is redundant for 'main' method on Java 25
//Parameter 'args' is never used