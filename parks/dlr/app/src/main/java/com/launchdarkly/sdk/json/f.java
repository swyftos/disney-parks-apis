package com.launchdarkly.sdk.json;

import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class f extends b {
    private final JsonWriter a;

    f(JsonWriter jsonWriter) {
        this.a = jsonWriter;
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void H(String str) throws IOException {
        this.a.name(str);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void K(boolean z) throws IOException {
        this.a.value(z);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void O(double d) throws IOException {
        this.a.value(d);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void P(long j) throws IOException {
        this.a.value(j);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void Q() throws IOException {
        this.a.nullValue();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void V(String str) throws IOException {
        this.a.value(str);
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void b() throws IOException {
        this.a.beginArray();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void n() throws IOException {
        this.a.beginObject();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void q() throws IOException {
        this.a.endArray();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void u() throws IOException {
        this.a.endObject();
    }

    @Override // com.launchdarkly.sdk.json.b
    protected void w(String str) throws IOException {
        this.a.jsonValue(str);
    }
}
