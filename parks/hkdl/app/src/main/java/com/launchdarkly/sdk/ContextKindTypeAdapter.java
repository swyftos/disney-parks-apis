package com.launchdarkly.sdk;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
final class ContextKindTypeAdapter extends TypeAdapter<d> {
    ContextKindTypeAdapter() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d read(JsonReader jsonReader) throws IOException {
        return d.d(g.b(jsonReader));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(JsonWriter jsonWriter, d dVar) throws IOException {
        jsonWriter.value(dVar.toString());
    }
}
