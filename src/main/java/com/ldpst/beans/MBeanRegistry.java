package com.ldpst.beans;

import java.lang.management.ManagementFactory;

import javax.management.MBeanServer;
import javax.management.ObjectName;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MBeanRegistry {

    private PointsCounter pointsCounter;
    private HitPercentage hitPercentage;

    @PostConstruct
    public void init() {
        pointsCounter = new PointsCounter();
        hitPercentage = new HitPercentage();
        try {
            MBeanServer mbs = ManagementFactory.getPlatformMBeanServer();
            
            ObjectName name1 = new ObjectName("OpiLab4:type=PointsCounter");
            mbs.registerMBean(pointsCounter, name1);
            
            ObjectName name2 = new ObjectName("OpiLab4:type=HitPercentage");
            mbs.registerMBean(hitPercentage, name2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void registerPoint(boolean isHit) {
        pointsCounter.addPoint(isHit);
        hitPercentage.addClick(isHit);
    }
}