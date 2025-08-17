package com.code.algo.OperationalSystems;

import java.util.concurrent.Semaphore;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class ProducerConsumer {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(5);

        new Thread(new Producer(buffer), "Producer").start();
        new Thread(new Consumer(buffer), "Consumer").start();
    }
}

class Buffer {
    private final Queue<Integer> queue;
    private final int capacity;
    private final Semaphore mutex = new Semaphore(1);
    private final Semaphore empty;
    private final Semaphore full = new Semaphore(0);

    public Buffer(int capacity) {
        this.queue = new LinkedList<>();
        this.capacity = capacity;
        this.empty = new Semaphore(capacity);
    }

    public void put(int item) throws InterruptedException {
        empty.acquire();
        mutex.acquire();

        queue.add(item);
        System.out.println("Produced " + item + ", buffer: " + queue);

        mutex.release();
        full.release();
    }

    public int take() throws InterruptedException {
        full.acquire();
        mutex.acquire();

        int item = queue.remove();
        System.out.println("Consumed " + item + ", buffer: " + queue);

        mutex.release();
        empty.release();
        return item;
    }
}

class Producer implements Runnable {
    private final Buffer buffer;
    private final Random random = new Random();

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int item = random.nextInt(100) + 1;
                buffer.put(item);
                Thread.sleep(random.nextInt(1000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer implements Runnable {
    private final Buffer buffer;
    private final Random random = new Random();

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (true) {
                buffer.take();
                Thread.sleep(random.nextInt(2000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
