package view;

import controllers.TopicController;
import model.TopicModel;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TopicController topicController = new TopicController();
        while(true) {
            System.out.println("Choose Any One Option: ");
            System.out.println("1. Add New Topic");
            System.out.println("2. View All Topics");
            System.out.println("3. View specific Topic by Id");

            Scanner sc = new Scanner(System.in);
            String userInput = sc.nextLine();

            switch (userInput) {
                case "1":
                    System.out.print("Enter the Topic Name: ");
                    String topicName = sc.nextLine();
                    if (topicName.isEmpty()) {
                        System.out.println("Topic Name is invalid");
                        return;
                    }
                    Timestamp createdDate = new Timestamp(System.currentTimeMillis());
                    Timestamp updatedDate = null;
                    // Add new Topic
                    boolean result = topicController.AddNewTopic(topicName, createdDate, updatedDate);
                    if (result) {
                        System.out.println("Topic Added Successfully!");
                    }
                    break;
                case "2":
                    // View All Topic
                    System.out.println("All the topics are listed!");
                    List<TopicModel> topicList = topicController.viewAllTopics();
//                    System.out.println(topicList);
                    for(TopicModel topic : topicList){
                        System.out.println("Id: " + topic.getId()+" " + "Name: "+topic.getName()+" " + "Created at: " + topic.getCreatedDate()+" " + "Updated at:" + topic.getUpdatedDate());
                    }
                    break;
                case "3":
                    System.out.println("Enter the Topic Id: ");
                    int topicId = sc.nextInt();

                    TopicModel topic = topicController.viewTopicById(topicId);
                    if (topic == null) {
                        System.out.println("Topic Id is invalid");
                        continue;
                    }else  {
                        System.out.println("Topic ID: " + topic.getId() + " Topic Name: "+ topic.getName());
                    }
            }
        }
    }
}