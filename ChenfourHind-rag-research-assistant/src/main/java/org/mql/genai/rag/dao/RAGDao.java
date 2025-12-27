package org.mql.genai.rag.dao;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.stereotype.Component;

@Component
public class RAGDao {
    private SimpleVectorStore vectorStore;
    
	public RAGDao(SimpleVectorStore vectorStore) {
		this.vectorStore = vectorStore;
	} 

	public String similaritySearchContext(String subject, String prompt, String courseFilename) {
		String query = subject + " -- " + prompt;
		System.out.println("About to do similarity search ...");
        List<Document> results = vectorStore.similaritySearch(
                SearchRequest
                .query(query)
                .withTopK(1)
        );
        
		System.out.println("Similarity search done :)");
		System.out.println("About to do filter results ...");

        List<Document> filtered =
        	    results.stream()
        	        .filter(doc ->
        	            courseFilename.equals(
        	                doc.getMetadata().get("filename")
        	            )
        	        )
        	        .limit(5)
        	        .toList();

        // 2️⃣ Concatenate the content of the top results
        String context = filtered.stream()
                .map(Document::getContent)
                .collect(Collectors.joining("\n---\n"));

        return context;
	}
}
