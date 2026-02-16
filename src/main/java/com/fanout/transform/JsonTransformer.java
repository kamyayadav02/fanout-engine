package com.fanout.transform;

import com.fanout.model.Record;

public class JsonTransformer implements Transformer {
    @Override
    public String transform(Record r) {
        return String.format("{\"id\":\"%s\",\"name\":\"%s\",\"age\":%d}", r.id, r.name, r.age);
    }
}
