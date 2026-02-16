package com.fanout;

import com.fanout.model.Record;
import com.fanout.sink.*;
import com.fanout.transform.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class App {

    public static void main(String[] args) throws Exception {
        System.out.println("🚀 Starting Fan-Out Engine...");

        // Transformers
        Transformer jsonTransformer = new JsonTransformer();
        Transformer xmlTransformer = new XmlTransformer();

        // Sinks
        Sink restApiSink = new RestApiSink();
        Sink mqSink = new MessageQueueSink();
        Sink grpcSink = new GrpcSink();
        Sink dbSink = new WideColumnDbSink();

        List<Sink> sinks = List.of(restApiSink, mqSink, grpcSink, dbSink);

        // Thread pool for parallel fan-out
        ExecutorService executor = Executors.newFixedThreadPool(4);

        // Stream CSV line-by-line (memory safe)
        try (BufferedReader br = new BufferedReader(new FileReader("sample.csv"))) {
            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                Record record = new Record(
                        parts[0],                 // id as String
                        parts[1],                 // name
                        Integer.parseInt(parts[2]) // age as int
                );

                String json = jsonTransformer.transform(record);
                String xml  = xmlTransformer.transform(record);

                // Fan-out in parallel
                for (Sink sink : sinks) {
                    executor.submit(() -> {
                        try {
                            // Send JSON to REST & gRPC; XML to MQ & DB (example routing)
                            if (sink instanceof RestApiSink || sink instanceof GrpcSink) {
                                sink.send(json);
                            } else {
                                sink.send(xml);
                            }
                        } catch (Exception e) {
                            System.err.println("❌ Failed to send to sink: " + e.getMessage());
                        }
                    });
                }
            }
        }

        executor.shutdown();
        System.out.println("✅ Fan-out completed.");
    }
}
