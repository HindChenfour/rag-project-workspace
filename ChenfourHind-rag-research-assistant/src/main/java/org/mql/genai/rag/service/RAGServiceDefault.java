package org.mql.genai.rag.service;

import org.mql.genai.rag.configuration.LocalMistralClient;
import org.mql.genai.rag.dao.RAGDao;
import org.springframework.stereotype.Service;

@Service
public class RAGServiceDefault implements RAGService {
	private RAGDao ragDao;
	private LocalMistralClient mistralClient;
	
	public RAGServiceDefault(RAGDao ragDao, LocalMistralClient mistralClient) {
		this.ragDao = ragDao;
		this.mistralClient = mistralClient;
	}
	
	@Override
	public String prompt(String subject, String question, String courseFilename) {
        // 2️⃣ getContext
        String context = ragDao.similaritySearchContext(subject, question, courseFilename);
        
        System.out.println("Similarity serach done");

        // 3️⃣ Prepare prompt for Mistral
        String prompt = "Answer the question using the context below:\n\n" +
                        context + "\n\nQuestion: " + question + "\nAnswer:";

        // 4️⃣ Call your local Mistral model
        String answer = mistralClient.predict(prompt);

        return answer;
	}
}
