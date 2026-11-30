package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueArray extends LDValue {
    private static final LDValueArray EMPTY = new LDValueArray(Collections.EMPTY_LIST);
    private final List<LDValue> list;

    private LDValueArray(List<LDValue> list) {
        this.list = Collections.unmodifiableList(list);
    }

    static LDValueArray B(List<LDValue> list) {
        return (list == null || list.isEmpty()) ? EMPTY : new LDValueArray(list);
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        jsonWriter.beginArray();
        Iterator<LDValue> it = this.list.iterator();
        while (it.hasNext()) {
            it.next().A(jsonWriter);
        }
        jsonWriter.endArray();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public LDValue f(int i) {
        return (i < 0 || i >= this.list.size()) ? LDValue.v() : this.list.get(i);
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.ARRAY;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public int w() {
        return this.list.size();
    }

    @Override // com.launchdarkly.sdk.LDValue
    public Iterable<LDValue> z() {
        return this.list;
    }
}
