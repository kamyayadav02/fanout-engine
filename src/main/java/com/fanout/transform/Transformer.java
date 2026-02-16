package com.fanout.transform;

import com.fanout.model.Record;

public interface Transformer {
    String transform(Record record);
}
