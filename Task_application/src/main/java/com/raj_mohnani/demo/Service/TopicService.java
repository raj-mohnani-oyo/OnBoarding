package com.raj_mohnani.demo.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import org.springframework.stereotype.Service;

import com.raj_mohnani.demo.models.Topic;

@Service
public class TopicService {
//array.aslist create a non-mutable array so we need to add it in arrayList
    private List<Topic> topics= new ArrayList<>(Arrays.asList(
            new Topic("1", "Java Basics", "Introduction to Java programming"),
            new Topic("2", "Spring Boot", "Building applications with Spring Boot"),
            new Topic("3", "Data Structures", "Understanding data structures and algorithms")
        ));

    public List<Topic> getAllTopic()
    {
        return topics;
    }
    public Topic getTopic(String id){
     return topics.stream().filter(t->t.getId().equals(id)).findFirst().get();   
    }
    public void addTopic(Topic topic)
    {
        topics.add(topic);
    }
    public void updateTopic(String id,Topic topic)
    {
        for( int i=0;i<topics.size();i++)
        {
            Topic t=topics.get(i);
            if(t.getId().equals(id))
            {
                topics.set(i,topic);
                return;
            }
        }
    }
    public Topic deleteTopic(String id) {
    for (int i = 0; i < topics.size(); i++) {
        Topic t = topics.get(i);
        if (t.getId().equals(id)) {
            topics.remove(i);
            return t; // Return the deleted topic
        }
    }
    return null; // Return null if topic not found
}


}
