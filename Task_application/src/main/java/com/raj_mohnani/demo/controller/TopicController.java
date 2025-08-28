package com.raj_mohnani.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.raj_mohnani.demo.Service.TopicService;
import com.raj_mohnani.demo.models.Topic;




@RestController
public class TopicController {
    @Autowired
    private TopicService topicService;
    @RequestMapping(value = "/topics", method = RequestMethod.GET)
    public List<Topic> getAllTopic() {

        // Return a list of topics using the constructor with all arguments
        return topicService.getAllTopic();
    }
    @RequestMapping("/topics/{id}")
    public Topic getTopic(@PathVariable String id){
        return topicService.getTopic(id);
    }
    @RequestMapping(method = RequestMethod.POST,value="/topics")
    public void addTopic(@RequestBody Topic topic )
    {
        topicService.addTopic(topic);
    }
    @RequestMapping(value="/topics/{id}", method=RequestMethod.PUT)
    public void updateTopic(@PathVariable String id,@RequestBody Topic topic)
    {
        topicService.updateTopic(id,topic);
    }
    @RequestMapping(value="/topics/{id}", method=RequestMethod.DELETE)
    public Topic deleteTopic(@PathVariable String id){
        return topicService.deleteTopic(id);
    }
}
