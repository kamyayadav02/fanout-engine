package com.fanout.sink;

public class WideColumnDbSink implements Sink {

    @Override
    public void send(String data) {
        System.out.println("[DB] UPSERT record -> " + data);
    }
}
