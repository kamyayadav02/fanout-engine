package com.fanout.sink;

public interface Sink {
    void send(String data) throws Exception;
}
