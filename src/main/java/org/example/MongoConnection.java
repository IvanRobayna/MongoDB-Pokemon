package org.example;

import com.mongodb.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class MongoConnection {
    String connectionString = ""; //A rellenar con tus datos

    ServerApi serverApi = ServerApi.builder()
            .version(ServerApiVersion.V1)
            .build();

    MongoClientSettings settings = MongoClientSettings.builder()
            .applyConnectionString(new ConnectionString(connectionString))
            .serverApi(serverApi)
            .build();

    private MongoClient client;
    public MongoConnection() {
        client= MongoClients.create(settings);
    }

    public MongoClient getClient() {
        return client;
    }
}
