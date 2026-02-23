package controllers;

import model.TopicModel;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class TopicController {
    List<TopicModel> topicModelList = new ArrayList<>();
    int idCounter=0;

    public boolean AddNewTopic(String name, Timestamp createdDate, Timestamp updatedDate){
        idCounter+=1;
        TopicModel topics = new TopicModel(idCounter, name, createdDate, updatedDate);
        topicModelList.add(topics);
        return  true;
    }

    public List<TopicModel> viewAllTopics(){
        return this.topicModelList;
    }

    public TopicModel viewTopicById(int id){
        for(TopicModel topic :topicModelList){
            if(topic.getId()==id){
                return topic;
            }
        }
        return null;
    }
}
