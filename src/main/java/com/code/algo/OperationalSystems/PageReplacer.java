package com.code.algo.OperationalSystems;

import java.util.*;

public class PageReplacer {
    private final int frameCount;

    public PageReplacer(int frameCount) {
        this.frameCount = frameCount;
    }

    public int fifo(List<Integer> pageReferences) {
        Set<Integer> frames = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        int pageFaults = 0;

        for (int page : pageReferences) {
            if (!frames.contains(page)) {
                pageFaults++;
                if (frames.size() >= frameCount) {
                    int oldest = queue.poll();
                    frames.remove(oldest);
                }
                frames.add(page);
                queue.add(page);
            }
        }
        return pageFaults;
    }

    public int lru(List<Integer> pageReferences) {
        LinkedHashSet<Integer> frames = new LinkedHashSet<>();
        int pageFaults = 0;

        for (int page : pageReferences) {
            if (!frames.contains(page)) {
                pageFaults++;
                if (frames.size() >= frameCount) {
                    Iterator<Integer> it = frames.iterator();
                    it.next();
                    it.remove();
                }
            } else {
                frames.remove(page);
            }
            frames.add(page);
        }
        return pageFaults;
    }

    public static void main(String[] args) {
        List<Integer> references = Arrays.asList(1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5);
        PageReplacer replacer = new PageReplacer(3);

        System.out.println("FIFO Page Faults: " + replacer.fifo(references));
        System.out.println("LRU Page Faults: " + replacer.lru(references));
    }
}