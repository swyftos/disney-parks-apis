package com.launchdarkly.sdk;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class AttributeRefTypeAdapter extends TypeAdapter<AttributeRef> {
    AttributeRefTypeAdapter() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AttributeRef read(JsonReader jsonReader) throws IOException {
        return AttributeRef.d(g.b(jsonReader));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, AttributeRef attributeRef) throws IOException {
        jsonWriter.value(attributeRef.toString());
    }
}
