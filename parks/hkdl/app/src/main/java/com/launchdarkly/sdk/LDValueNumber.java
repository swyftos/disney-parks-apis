package com.launchdarkly.sdk;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDValueTypeAdapter.class)
final class LDValueNumber extends LDValue {
    private static final LDValueNumber ZERO = new LDValueNumber(0.0d);
    private final double value;

    private LDValueNumber(double d) {
        this.value = d;
    }

    static LDValueNumber B(double d) {
        return d == 0.0d ? ZERO : new LDValueNumber(d);
    }

    @Override // com.launchdarkly.sdk.LDValue
    void A(JsonWriter jsonWriter) throws IOException {
        if (C()) {
            jsonWriter.value(i());
        } else {
            jsonWriter.value(this.value);
        }
    }

    public boolean C() {
        return LDValue.j(this.value);
    }

    @Override // com.launchdarkly.sdk.LDValue
    public double d() {
        return this.value;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public float e() {
        return (float) this.value;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public i h() {
        return i.NUMBER;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public int i() {
        return (int) this.value;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public boolean l() {
        return true;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public long o() {
        return (long) this.value;
    }

    @Override // com.launchdarkly.sdk.LDValue
    public String y() {
        return C() ? String.valueOf(i()) : String.valueOf(this.value);
    }
}
