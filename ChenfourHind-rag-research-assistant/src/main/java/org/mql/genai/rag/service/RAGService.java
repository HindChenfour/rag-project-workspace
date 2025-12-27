package org.mql.genai.rag.service;

public interface RAGService {
	String prompt(String subject, String question, String courseFilename);
}
