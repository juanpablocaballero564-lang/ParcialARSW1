package edu.eci.arsw.math;

import java.util.stream.IntStream;


public class FirstDigits extends Thread {
    private final int A;
    private final int B;

    public FirstDigits(int A, int B) {
        this.A = A;
        this.B = B;
    }


    @Override
    public void run() {
        IntStream
            .rangeClosed(A, B)
            .forEach(System.out::println);
    }
}