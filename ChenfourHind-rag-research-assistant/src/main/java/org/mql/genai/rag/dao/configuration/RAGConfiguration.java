package org.mql.genai.rag.dao.configuration;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;


@Configuration
public class RAGConfiguration {
    @Value("vectorstore.json")
    private String vectorStoreName;

    @Value("classpath:/docs/bigdata-mapreduce.txt")
    private Resource course1;

    @Value("classpath:/docs/bigdata-nosql.txt")
    private Resource course2;

    @Value("classpath:/docs/bigdata-mongodb.txt")
    private Resource course3;

    @Value("classpath:/docs/bigdata-replicatset.txt")
    private Resource course4;

    @Bean
    SimpleVectorStore simpleVectorStore(EmbeddingModel embeddingModel) throws IOException {
    	List<Resource> courses = List.of(
    		    course1,
    		    course2,
    		    course3,
    		    course4
    		);
    	
        // Création d’un vector store simple (stockage local des embeddings)
        // Il utilisera le modèle d’embedding injecté par Spring (OpenAI, Mistral, etc.)
        var simpleVectorStore = new SimpleVectorStore(embeddingModel);

        // Récupération du fichier contenant le vector store sauvegardé sur disque
        var vectorStoreFile = getVectorStoreFile();

        // Si le fichier existe déjà, on recharge les embeddings
        // Cela évite de recalculer les vecteurs à chaque démarrage
        if (vectorStoreFile.exists()) {
            simpleVectorStore.load(vectorStoreFile);
        } 
        // Sinon, on construit le vector store à partir du fichier texte source
        else {
	    	for (Resource course : courses) {
	    	    // Lecture du fichier texte du cours
	    	    TextReader textReader = new TextReader(course);
	
	    	    // Ajout d’une metadata pour identifier la source du chunk
	    	    textReader.getCustomMetadata().put(
	    	        "filename",
	    	        course.getFilename()
	    	    );
	
	    	    // Création des documents à partir du texte
	    	    List<Document> documents = textReader.get();
	
	    	    // Découpage en chunks
	    	    TextSplitter textSplitter = new TokenTextSplitter();
	    	    List<Document> splitDocuments = textSplitter.apply(documents);
	
	            // Ajout des documents découpés au vector store
	            // Chaque chunk est transformé en embedding vectoriel
	    	    simpleVectorStore.add(splitDocuments);
	    	}

	    	// Sauvegarde du vector store sur disque pour les prochains démarrages
	    	simpleVectorStore.save(vectorStoreFile);
        }
	    

        // Retour du vector store prêt à être utilisé par le système RAG
        return simpleVectorStore;
    }    

    private File getVectorStoreFile() {

        // Construction du chemin vers le dossier de stockage des données
        // Ici : src/main/resources/data
        Path path = Paths.get("src", "main", "resources", "data");

        // Construction du chemin absolu du fichier du vector store
        // vectorStoreName représente le nom du fichier de persistance
        String absolutePath = path.toFile().getAbsolutePath() + "/" + vectorStoreName;

        // Retour du fichier correspondant au vector store
        return new File(absolutePath);
    }
}