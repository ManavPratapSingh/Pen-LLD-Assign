package com.manav.LLD.lowLevelPen.module.pen;

public class BallPen implements IPen {
    private PenState penState;

    public BallPen(PenState penState) {
        this.penState = penState;
    }

    @Override
    public void start() {
        if (penState == PenState.EMPTY) {
            System.out.println("Pen is empty");
            return;
        }
        this.penState = PenState.OPEN;
        System.out.println("Ball pen started");
    }

    @Override
    public void write(String text) {
        if (penState == PenState.EMPTY) {
            System.out.println("Pen is empty");
            return;
        }
        if (penState == PenState.OPEN)
            System.out.println("Ball pen writing: " + text);
    }

    @Override
    public void close() {
        if (penState != PenState.EMPTY) {
            this.penState = PenState.CLOSE;
            System.out.println("Ball pen closed");
        }
    }
}
