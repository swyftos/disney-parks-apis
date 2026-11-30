package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonWriter;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
abstract class b extends JsonWriter {
    b() {
        super(l());
    }

    private static final Writer l() {
        return new CharArrayWriter(0);
    }

    protected abstract void A(long j) throws IOException;

    protected abstract void B() throws IOException;

    protected abstract void F(String str) throws IOException;

    protected abstract void a() throws IOException;

    protected abstract void b() throws IOException;

    public JsonWriter beginArray() throws IOException {
        a();
        return this;
    }

    public JsonWriter beginObject() throws IOException {
        b();
        return this;
    }

    public void close() throws IOException {
    }

    public JsonWriter endArray() throws IOException {
        f();
        return this;
    }

    public JsonWriter endObject() throws IOException {
        i();
        return this;
    }

    protected abstract void f() throws IOException;

    protected abstract void i() throws IOException;

    public JsonWriter jsonValue(String str) throws IOException {
        k(str);
        return this;
    }

    protected abstract void k(String str) throws IOException;

    public JsonWriter name(String str) throws IOException {
        q(str);
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        B();
        return this;
    }

    protected abstract void q(String str) throws IOException;

    protected abstract void s(boolean z) throws IOException;

    public JsonWriter value(boolean z) throws IOException {
        s(z);
        return this;
    }

    protected abstract void y(double d) throws IOException;

    public JsonWriter value(Boolean bool) throws IOException {
        if (bool == null) {
            B();
            return this;
        }
        s(bool.booleanValue());
        return this;
    }

    public JsonWriter value(double d) throws IOException {
        long j = (long) d;
        if (d == j) {
            A(j);
            return this;
        }
        y(d);
        return this;
    }

    public JsonWriter value(long j) throws IOException {
        A(j);
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            B();
            return this;
        }
        value(number.doubleValue());
        return this;
    }

    public JsonWriter value(String str) throws IOException {
        F(str);
        return this;
    }
}
