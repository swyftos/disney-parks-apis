package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.CharArrayReader;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
abstract class a extends JsonReader {
    private static final JsonToken[] a = JsonToken.values();

    a() {
        super(a());
    }

    private static final Reader a() {
        return new CharArrayReader(new char[0]);
    }

    protected abstract int b() throws IOException;

    public JsonToken peek() throws IOException {
        return a[b()];
    }
}
