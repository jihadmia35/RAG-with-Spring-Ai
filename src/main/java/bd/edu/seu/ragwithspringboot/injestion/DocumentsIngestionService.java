package bd.edu.seu.ragwithspringboot.injestion;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentsIngestionService implements CommandLineRunner {

    @Value("classpath:/pdf/Profile.pdf")
    private Resource resource;
    private VectorStore vectorStore;

    DocumentsIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) throws Exception {

        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(resource);

        TextSplitter textSplitter = new TokenTextSplitter();
        List<Document> list = textSplitter.split(tikaDocumentReader.read());
        vectorStore.accept(list);
        System.out.println("✅ Documents successfully ingested into Supabase PgVector!");
        System.out.println("🚀 Application is now running and waiting for HTTP requests on port 8080...");
    }
}
