package com.fanout.sink;

public class GrpcSink implements Sink {

    @Override
    public void send(String data) {
        System.out.println("[gRPC] Sent payload -> " + data);
    }
}
