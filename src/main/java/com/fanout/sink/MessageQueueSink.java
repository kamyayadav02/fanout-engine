package com.fanout.sink;

public class MessageQueueSink implements Sink {

    @Override
    public void send(String data) {
        System.out.println("[MQ] Published message -> " + data);
    }
}
