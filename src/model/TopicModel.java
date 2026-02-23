package model;

import java.sql.Timestamp;

public class TopicModel {
    private int id;
    private String name;
    private Timestamp createdDate;
    private  Timestamp updatedDate;

    public  TopicModel(){

    }
//    public  TopicModel(int id, String name, Timestamp createdDate, Timestamp updatedDate){
//
//    }

    public TopicModel(int id, String name, Timestamp createdDate, Timestamp updatedDate) {
        this.id = id;
        this.name = name;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }
}
