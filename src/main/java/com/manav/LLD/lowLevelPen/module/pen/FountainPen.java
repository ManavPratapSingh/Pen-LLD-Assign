package com.manav.LLD.lowLevelPen.module.pen;

public class FountainPen implements IPen, Refillable {
    private PenState penState;

    public FountainPen(PenState penState) {
        this.penState = penState;
    }

    @Override
    public void start() {
        if (penState == PenState.EMPTY) {
            System.out.println("Pen is empty");
            return;
        }
        this.penState = PenState.OPEN;
        System.out.println("Fountain pen started");
    }

    @Override
    public void write(String text) {
        if (penState == PenState.EMPTY) {
            System.out.println("Pen is empty");
            return;
        }
        if (penState == PenState.OPEN)
            System.out.println("Fountain pen writing: " + text);
    }

    @Override
    public void close() {
        if (penState != PenState.EMPTY) {
            this.penState = PenState.CLOSE;
            System.out.println("Fountain pen closed");
        }
    }

    @Override
    public void refill() {
        this.penState = PenState.NEW;
        System.out.println("Fountain pen refilled");
    }
}
