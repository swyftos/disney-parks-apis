package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class e extends a {
    private final JsonReader b;

    e(JsonReader jsonReader) {
        this.b = jsonReader;
    }

    @Override // com.launchdarkly.sdk.json.a
    protected int b() throws IOException {
        return this.b.peek().ordinal();
    }

    public void beginArray() throws IOException {
        this.b.beginArray();
    }

    public void beginObject() throws IOException {
        this.b.beginObject();
    }

    public void endArray() throws IOException {
        this.b.endArray();
    }

    public void endObject() throws IOException {
        this.b.endObject();
    }

    public boolean hasNext() throws IOException {
        return this.b.hasNext();
    }

    public boolean nextBoolean() throws IOException {
        return this.b.nextBoolean();
    }

    public double nextDouble() throws IOException {
        return this.b.nextDouble();
    }

    public int nextInt() throws IOException {
        return this.b.nextInt();
    }

    public long nextLong() throws IOException {
        return this.b.nextLong();
    }

    public String nextName() throws IOException {
        return this.b.nextName();
    }

    public void nextNull() throws IOException {
        this.b.nextNull();
    }

    public String nextString() throws IOException {
        return this.b.nextString();
    }

    public void skipValue() throws IOException {
        this.b.skipValue();
    }
}
