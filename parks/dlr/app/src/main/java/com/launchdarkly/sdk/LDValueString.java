package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueString extends LDValue {
    private static final LDValueString EMPTY = new LDValueString("");
    private final String value;

    private LDValueString(String str) {
        this.value = str;
    }

    static LDValueString B(String str) {
        return str.isEmpty() ? EMPTY : new LDValueString(str);
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        jsonWriter.value(this.value);
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.STRING;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public boolean m() {
        return true;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public String x() {
        return this.value;
    }
}
