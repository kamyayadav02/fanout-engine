package com.fanout.transform;

import com.fanout.model.Record;

public class XmlTransformer implements Transformer {
    @Override
    public String transform(Record r) {
        return String.format(
            "<record><id>%s</id><name>%s</name><age>%d</age></record>",
            r.id, r.name, r.age
        );
    }
}
