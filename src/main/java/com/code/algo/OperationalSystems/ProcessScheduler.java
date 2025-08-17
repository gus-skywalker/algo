package com.code.algo.OperationalSystems;

import java.util.*;

class Process {
    int pid;
    int arrivalTime;
    int burstTime;
    int priority;

    public Process(int pid, int arrivalTime, int burstTime, int priority) {
        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
    }
}

public class ProcessScheduler {
    private int clock = 0;
    private final int quantum;

    public ProcessScheduler(int quantum) {
        this.quantum = quantum;
    }

    public void fifo(List<Process> processes) {
        Queue<Process> queue = new LinkedList<>();
        processes.stream()
                .sorted(Comparator.comparingInt(p -> p.arrivalTime))
                .forEach(queue::add);

        while (!queue.isEmpty()) {
            Process current = queue.poll();
            System.out.printf("Executing PID %d from %d to %d%n",
                    current.pid, clock, clock + current.burstTime);
            clock += current.burstTime;
        }
    }

    public void roundRobin(List<Process> processes) {
        Queue<Process> queue = new LinkedList<>();
        processes.stream()
                .sorted(Comparator.comparingInt(p -> p.arrivalTime))
                .forEach(queue::add);

        while (!queue.isEmpty()) {
            Process current = queue.poll();
            int execTime = Math.min(quantum, current.burstTime);
            System.out.printf("Executing PID %d for %d units%n",
                    current.pid, execTime);
            clock += execTime;
            current.burstTime -= execTime;

            if (current.burstTime > 0) {
                queue.add(current);
            }
        }
    }

    public static void main(String[] args) {
        List<Process> processes = Arrays.asList(
                new Process(1, 0, 5, 0),
                new Process(2, 1, 3, 0),
                new Process(3, 2, 8, 0)
        );

        ProcessScheduler scheduler = new ProcessScheduler(2);
        System.out.println("FIFO Scheduler:");
        scheduler.fifo(new ArrayList<>(processes));

        System.out.println("\nRound Robin Scheduler:");
        scheduler = new ProcessScheduler(2);
        scheduler.roundRobin(new ArrayList<>(processes));
    }
}