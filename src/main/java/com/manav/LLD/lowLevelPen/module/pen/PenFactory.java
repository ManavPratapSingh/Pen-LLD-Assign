package com.manav.LLD.lowLevelPen.module.pen;

public class PenFactory {

    public static IPen getPenWithState(PenType penType, PenState penState) {
        switch (penType) {
            case GEL:
                return new GelPen(penState);
            case BALL:
                return new BallPen(penState);
            case FOUNTAIN:
                return new FountainPen(penState);
            default:
                throw new IllegalArgumentException("Invalid pen type");
        }
    }

    public static IPen getPen(PenType penType) {
        switch (penType) {
            case GEL:
                return new GelPen(PenState.NEW);
            case BALL:
                return new BallPen(PenState.NEW);
            case FOUNTAIN:
                return new FountainPen(PenState.NEW);
            default:
                throw new IllegalArgumentException("Invalid pen type");
        }
    }
}
