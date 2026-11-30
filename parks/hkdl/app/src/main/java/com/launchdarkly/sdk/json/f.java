package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class f extends b {
    private final JsonWriter a;

    f(JsonWriter jsonWriter) {
        this.a = jsonWriter;
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void A(long j) throws IOException {
        this.a.value(j);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void B() throws IOException {
        this.a.nullValue();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void F(String str) throws IOException {
        this.a.value(str);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void a() throws IOException {
        this.a.beginArray();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void b() throws IOException {
        this.a.beginObject();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void f() throws IOException {
        this.a.endArray();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void i() throws IOException {
        this.a.endObject();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void k(String str) throws IOException {
        this.a.jsonValue(str);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void q(String str) throws IOException {
        this.a.name(str);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void s(boolean z) throws IOException {
        this.a.value(z);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void y(double d) throws IOException {
        this.a.value(d);
    }
}
