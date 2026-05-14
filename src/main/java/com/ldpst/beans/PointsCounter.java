package com.ldpst.beans;

import java.util.concurrent.atomic.AtomicLong;

import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;

public class PointsCounter extends NotificationBroadcasterSupport implements PointsCounterMBean {
    private int totalPoints = 0;
    private int missedPoints = 0;
    private final AtomicLong sequenceNumber = new AtomicLong(1);

    public void addPoint(boolean isHit) {
        totalPoints++;
        if (!isHit) {
            missedPoints++;
        }
        
        if (totalPoints % 15 == 0) {
            Notification notification = new Notification(
                    "PointsCountNotification",
                    this,
                    sequenceNumber.getAndIncrement(),
                    System.currentTimeMillis(),
                    "Количество точек кратно 15. Текущее значение: " + totalPoints
            );
            sendNotification(notification);
        }
    }

    @Override
    public int getTotalPoints() { return totalPoints; }

    @Override
    public int getMissedPoints() { return missedPoints; }
}