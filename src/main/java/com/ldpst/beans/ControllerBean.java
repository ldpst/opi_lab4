package com.ldpst.beans;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ldpst.entity.Point;
import com.ldpst.utils.PointDAO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("controllerBean")
@ApplicationScoped
public class ControllerBean implements Serializable {
    private final PointDAO pointDAO = new PointDAO();
    private List<Point> points = pointDAO.findAll();

    @Inject
    private MBeanRegistry mBeanRegistry;

    public ControllerBean() {
    }

    public List<Point> getPoints() {
        return points;
    }

    public void setPoints(List<Point> points) {
        this.points = points;
    }

    public void clear() {
        points.clear();
        pointDAO.deleteAll();
    }

    public void addPoint(Point point) {
        points.add(point);
        mBeanRegistry.registerPoint(point.getCheck());
        pointDAO.save(point);
    }

    public String getPointsAsJson() throws JsonProcessingException {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            return mapper.writeValueAsString(points);
        } catch (Exception e) {
            return "[]";
        }
    }
}
