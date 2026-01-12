package main.java.diningphilosophers;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class PhilosopherDeadlock implements Runnable {

    private final int id;
    private final Semaphore leftFork;
    private final Semaphore rightFork;
    private final Random random = new Random();

    public PhilosopherDeadlock(int id, Semaphore leftFork, Semaphore rightFork) {
        this.id = id;
        this.leftFork = leftFork;
        this.rightFork = rightFork;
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
        }
    }

    private void think() throws InterruptedException {
        System.out.println("Philosopher " + id + " is THINKING");
        Thread.sleep(random.nextInt(500) + 200);
    }

    private void eat() throws InterruptedException {
        System.out.println("Philosopher " + id + " is HUNGRY");

        //pickup left fork
        leftFork.acquire();
        System.out.println("Philosopher " + id + " picked up LEFT fork");

        //artificial delay -> to increase deadlock probability
        Thread.sleep(300);

        //picking up right fork
        rightFork.acquire();
        System.out.println("Philosopher " + id + " picked up RIGHT fork");

        System.out.println("Philosopher " + id + " is EATING");
        Thread.sleep(random.nextInt(500) + 200);

        rightFork.release();
        leftFork.release();
        System.out.println("Philosopher " + id + " put down both forks");
    }
}

