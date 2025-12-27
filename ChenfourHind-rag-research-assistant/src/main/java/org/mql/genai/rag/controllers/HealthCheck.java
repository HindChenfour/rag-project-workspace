package org.mql.genai.rag.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health/")
public class HealthCheck {

	@GetMapping
	public String getHealth() {
		return "RAG Academic Assistant is running";
	}
}
