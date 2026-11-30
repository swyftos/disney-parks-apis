package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueBool extends LDValue {
    private final boolean value;
    static final LDValueBool TRUE = new LDValueBool(true);
    static final LDValueBool FALSE = new LDValueBool(false);

    private LDValueBool(boolean z) {
        this.value = z;
    }

    static LDValueBool B(boolean z) {
        return z ? TRUE : FALSE;
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        jsonWriter.value(this.value);
    }

    @Override // com.launchdarkly.sdk.LDValue
    public boolean a() {
        return this.value;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.BOOLEAN;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public String y() {
        return this.value ? "true" : "false";
    }
}
