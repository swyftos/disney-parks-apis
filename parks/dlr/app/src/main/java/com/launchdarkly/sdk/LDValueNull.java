package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueNull extends LDValue {
    static final LDValueNull INSTANCE = new LDValueNull();

    LDValueNull() {
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        jsonWriter.nullValue();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.NULL;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public boolean k() {
        return true;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public String y() {
        return SafeJsonPrimitive.NULL_STRING;
    }
}
