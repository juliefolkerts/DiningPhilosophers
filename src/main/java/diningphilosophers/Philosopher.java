package main.java.diningphilosophers;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Philosopher implements Runnable {

    private final int id;
    private final Semaphore leftFork;
    private final Semaphore rightFork;
    private final Semaphore butler;
    private final Random random = new Random();

    public Philosopher(int id, Semaphore leftFork, Semaphore rightFork, Semaphore butler) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.butler = butler;
    }

    @Override
    public void run() {
        try {
            while (true) {
                think();
                eat();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Philosopher " + id + " was interrupted.");
        }
    }

    private void think() throws InterruptedException {
        System.out.println("Philosopher " + id + " is THINKING");
        Thread.sleep(random.nextInt(1000) + 500);
    }

    private void eat() throws InterruptedException {
        System.out.println("Philosopher " + id + " is HUNGRY");

        //asking butler for permission
        butler.acquire();

        //picking up fork
        leftFork.acquire();
        System.out.println("Philosopher " + id + " picked up LEFT fork");

        rightFork.acquire();
        System.out.println("Philosopher " + id + " picked up RIGHT fork");

        //eating
        System.out.println("Philosopher " + id + " is EATING");
        Thread.sleep(random.nextInt(1000) + 500);

        //putting down fork
        rightFork.release();
        leftFork.release();
        System.out.println("Philosopher " + id + " put down both forks");

        //tell butler that you're finished
        butler.release();
    }
}
