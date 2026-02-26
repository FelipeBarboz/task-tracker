package model;

import java.util.Date;

public class TaskModel {

    private int id;
    private String description;
    private String status;
    private Date createdAt;
    private Date updatedAt;

    public TaskModel(int id, String description, String status, Date createdAt, Date updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = new Date();
    }

    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = new Date();
    }
}