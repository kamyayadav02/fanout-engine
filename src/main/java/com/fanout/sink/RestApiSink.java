package com.fanout.sink;

public class RestApiSink implements Sink {

    @Override
    public void send(String data) {
        System.out.println("[REST] POST -> " + data);
    }
}
