package com.ldpst.beans;

public class HitPercentage implements HitPercentageMBean {
    private int totalClicks = 0;
    private int hits = 0;

    public void addClick(boolean isHit) {
        totalClicks++;
        if (isHit) {
            hits++;
        }
    }

    @Override
    public double getHitPercentage() {
        if (totalClicks == 0) return 0.0;
        return ((double) hits / totalClicks) * 100.0;
    }
}