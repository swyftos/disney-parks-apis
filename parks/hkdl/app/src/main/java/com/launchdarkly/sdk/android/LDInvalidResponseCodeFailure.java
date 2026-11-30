package com.launchdarkly.sdk.android;

import com.google.gson.annotations.JsonAdapter;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@JsonAdapter(LDFailureSerialization.class)
public class LDInvalidResponseCodeFailure extends LDFailure {
    private final int responseCode;
    private final boolean retryable;

    public LDInvalidResponseCodeFailure(String str, int i, boolean z) {
        super(str, LDFailure.a.UNEXPECTED_RESPONSE_CODE);
        this.responseCode = i;
        this.retryable = z;
    }

    public int b() {
        return this.responseCode;
    }

    public boolean c() {
        return this.retryable;
    }

    public LDInvalidResponseCodeFailure(String str, Throwable th, int i, boolean z) {
        super(str, th, LDFailure.a.UNEXPECTED_RESPONSE_CODE);
        this.responseCode = i;
        this.retryable = z;
    }
}
