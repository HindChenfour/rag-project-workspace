package org.mql.genai.rag.controllers;

import org.mql.genai.rag.service.RAGServiceDefault;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rag/bigdata/")
@CrossOrigin("*")
public class BigDataRAGController {

    private RAGServiceDefault service; 

    public BigDataRAGController(RAGServiceDefault service) {
        this.service = service;
    }

    @GetMapping(value = "mapreduce", params = {"question"})
    public String mapReduceAssistant(@RequestParam String question) {
    	System.out.println("This is map reduce assistant ...");
        String answer = service.prompt("Map Reduce", question, "bigdata-mapreduce.txt");
        return answer;
    }

    @GetMapping(value = "nosql", params = {"question"})
    public String noSQLAssistant(@RequestParam String question) {
        String answer = service.prompt("NoSQL", question, "bigdata-nosql.txt");
        return answer;
    }

    @GetMapping(value = "mongodb", params = {"question"})
    public String mongoDBAssistant(@RequestParam String question) {
        String answer = service.prompt("MongoDB", question, "bigdata-mongodb.txt");
        return answer;
    }

    @GetMapping(value = "replicaset", params = {"question"})
    public String replicaSetAssistant(@RequestParam String question) {
        String answer = service.prompt("Replica Set", question, "bigdata-replicaset.txt");
        return answer;
    }

}