package com.spring.ai.ollama.rag;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
@RequiredArgsConstructor
public class RandomDataLoader {
    private final VectorStore vectorStore;

    @PostConstruct
    public void loadSentencesInVectoreStore() {
        List<String> sentences = List.of(
                "John works as a software engineer in Surat.",
                "Alice is learning Spring Boot microservices.",
                "The company headquarters is located in Mumbai.",
                "Employees receive 12 casual leaves every year.",
                "The engineering department has 150 employees.",
                "Java is the primary backend language.",
                "The frontend applications are built using React.",
                "Redis is used for caching frequently accessed data.",
                "PostgreSQL is the main production database.",
                "Docker containers are used for deployment.",

                "The support team operates twenty four hours a day.",
                "The HR department manages employee onboarding.",
                "The QA team uses Selenium for automation testing.",
                "Appium is used for mobile application testing.",
                "BrowserStack provides cloud device testing.",
                "The company follows agile development practices.",
                "Sprint planning happens every Monday morning.",
                "Daily standup meetings last fifteen minutes.",
                "Code reviews are mandatory before merging changes.",
                "GitHub is used for source code management.",

                "The development team consists of fifty engineers.",
                "The testing team consists of twenty engineers.",
                "Production deployments happen every Friday evening.",
                "Security audits are conducted every quarter.",
                "The office cafeteria serves vegetarian meals.",
                "Employees can work from home twice a week.",
                "The annual technology budget is five million dollars.",
                "Customer support tickets are tracked in Jira.",
                "Confluence is used for internal documentation.",
                "The sales team achieved record revenue this year.",

                "Spring AI simplifies integration with language models.",
                "Embeddings convert text into numerical vectors.",
                "Vector databases enable similarity search.",
                "Qdrant is an open source vector database.",
                "RAG stands for Retrieval Augmented Generation.",
                "Chunking splits large documents into smaller pieces.",
                "Similarity search finds related content.",
                "Large language models have context limits.",
                "Prompt engineering improves response quality.",
                "Structured output can be mapped to Java objects.",

                "The finance department approves project budgets.",
                "Employee salaries are processed on the last day of the month.",
                "The marketing team manages social media campaigns.",
                "Cloud infrastructure is hosted on AWS.",
                "Amazon S3 stores application backups.",
                "Kafka is used for asynchronous messaging.",
                "RabbitMQ handles internal event processing.",
                "Microservices communicate using REST APIs.",
                "GraphQL is used by selected frontend applications.",
                "OpenAPI documents all public APIs.",

                "The customer success team manages enterprise accounts.",
                "Training sessions are conducted every month.",
                "The company was founded in 2015.",
                "The CEO is Michael Anderson.",
                "The CTO is Sarah Johnson.",
                "The headquarters building has ten floors.",
                "There are offices in Mumbai, Pune and Bengaluru.",
                "Remote employees receive a home office allowance.",
                "Health insurance is provided to all employees.",
                "Performance reviews occur twice per year.",

                "Machine learning models require quality data.",
                "Data scientists analyze customer behavior.",
                "Analytics dashboards are built using Power BI.",
                "The DevOps team manages CI CD pipelines.",
                "GitHub Actions automate software delivery.",
                "Kubernetes orchestrates container workloads.",
                "Monitoring is implemented using Prometheus.",
                "Grafana provides operational dashboards.",
                "Log aggregation is handled by Elasticsearch.",
                "Application metrics are collected continuously.",

                "The procurement team purchases company equipment.",
                "Employees receive new laptops every three years.",
                "The company follows ISO security standards.",
                "Annual compliance training is mandatory.",
                "VPN access is required for remote work.",
                "Multi factor authentication protects user accounts.",
                "Customer data is encrypted at rest.",
                "Database backups run every night.",
                "Disaster recovery drills happen twice a year.",
                "The legal team reviews vendor contracts.",

                "The internship program lasts six months.",
                "Graduate engineers receive mentorship support.",
                "The learning portal contains technical courses.",
                "Employees can attend external conferences.",
                "Innovation projects are encouraged every quarter.",
                "The product team gathers customer feedback.",
                "Feature requests are prioritized by business value.",
                "User acceptance testing happens before release.",
                "Release notes are published after deployment.",
                "Incident response teams handle production outages.",

                "The mobile application supports Android devices.",
                "The mobile application supports iOS devices.",
                "The customer portal allows online payments.",
                "Email notifications are sent automatically.",
                "The recommendation engine uses machine learning.",
                "Data retention policies are reviewed annually.",
                "The warehouse system tracks inventory levels.",
                "Customer satisfaction scores improved this quarter.",
                "The company plans to expand internationally.",
                "Artificial intelligence initiatives are a strategic priority."
        );


        List<Document> documents = sentences.stream().map(Document::new).toList();
        vectorStore.add(documents);

    }
}
