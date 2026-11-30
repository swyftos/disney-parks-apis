package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonWriter;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
abstract class b extends JsonWriter {
    b() {
        super(H());
    }

    private static final Writer H() {
        return new CharArrayWriter(0);
    }

    protected abstract void E() throws IOException;

    protected abstract void F(String str) throws IOException;

    protected abstract void K(String str) throws IOException;

    protected abstract void M(boolean z) throws IOException;

    protected abstract void Q(double d) throws IOException;

    protected abstract void U(long j) throws IOException;

    protected abstract void V() throws IOException;

    protected abstract void X(String str) throws IOException;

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
        E();
        return this;
    }

    public JsonWriter jsonValue(String str) throws IOException {
        F(str);
        return this;
    }

    protected abstract void n() throws IOException;

    public JsonWriter name(String str) throws IOException {
        K(str);
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        V();
        return this;
    }

    protected abstract void q() throws IOException;

    public JsonWriter value(boolean z) throws IOException {
        M(z);
        return this;
    }

    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            V();
            return this;
        }
        M(bool.booleanValue());
        return this;
    }

    public JsonWriter value(double d) throws IOException {
        long j = (long) d;
        if (d == j) {
            U(j);
            return this;
        }
        Q(d);
        return this;
    }

    public JsonWriter value(long j) throws IOException {
        U(j);
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            V();
            return this;
        }
        value(number.doubleValue());
        return this;
    }

    public JsonWriter value(String str) throws IOException {
        X(str);
        return this;
    }
}
