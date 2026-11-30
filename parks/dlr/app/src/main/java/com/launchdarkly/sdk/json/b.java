package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonWriter;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class b extends JsonWriter {
    b() {
        super(D());
    }

    private static final Writer D() {
        return new CharArrayWriter(0);
    }

    protected abstract void H(String str) throws IOException;

    protected abstract void K(boolean z) throws IOException;

    protected abstract void O(double d) throws IOException;

    protected abstract void P(long j) throws IOException;

    protected abstract void Q() throws IOException;

    protected abstract void V(String str) throws IOException;

    protected abstract void b() throws IOException;

    public JsonWriter beginArray() throws IOException {
        b();
        return this;
    }

    public JsonWriter beginObject() throws IOException {
        n();
        return this;
    }

    public void close() throws IOException {
    }

    public JsonWriter endArray() throws IOException {
        q();
        return this;
    }

    public JsonWriter endObject() throws IOException {
        u();
        return this;
    }

    public JsonWriter jsonValue(String str) throws IOException {
        w(str);
        return this;
    }

    protected abstract void n() throws IOException;

    public JsonWriter name(String str) throws IOException {
        H(str);
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        Q();
        return this;
    }

    protected abstract void q() throws IOException;

    protected abstract void u() throws IOException;

    public JsonWriter value(boolean z) throws IOException {
        K(z);
        return this;
    }

    protected abstract void w(String str) throws IOException;

    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            Q();
            return this;
        }
        K(bool.booleanValue());
        return this;
    }

    public JsonWriter value(double d) throws IOException {
        long j = (long) d;
        if (d == j) {
            P(j);
            return this;
        }
        O(d);
        return this;
    }

    public JsonWriter value(long j) throws IOException {
        P(j);
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            Q();
            return this;
        }
        value(number.doubleValue());
        return this;
    }

    public JsonWriter value(String str) throws IOException {
        V(str);
        return this;
    }
}
