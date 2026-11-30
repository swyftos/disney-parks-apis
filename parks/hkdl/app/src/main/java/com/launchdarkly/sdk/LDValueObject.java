package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueObject extends LDValue {
    private static final LDValueObject EMPTY = new LDValueObject(Collections.EMPTY_MAP);
    private final Map<String, LDValue> map;

    private LDValueObject(Map<String, LDValue> map) {
        this.map = map;
    }

    static LDValueObject B(Map<String, LDValue> map) {
        return map.isEmpty() ? EMPTY : new LDValueObject(map);
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        jsonWriter.beginObject();
        for (Map.Entry<String, LDValue> entry : this.map.entrySet()) {
            jsonWriter.name(entry.getKey());
            entry.getValue().A(jsonWriter);
        }
        jsonWriter.endObject();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public LDValue g(String str) {
        LDValue lDValue = this.map.get(str);
        return lDValue == null ? LDValue.v() : lDValue;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.OBJECT;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public Iterable<String> n() {
        return this.map.keySet();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public int w() {
        return this.map.size();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public Iterable<LDValue> z() {
        return this.map.values();
    }
}
