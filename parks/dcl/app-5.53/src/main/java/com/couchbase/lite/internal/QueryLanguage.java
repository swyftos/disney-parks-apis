package com.couchbase.lite.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public enum QueryLanguage {
    JSON(0),
    N1QL(1);

    private final int code;

    QueryLanguage(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }
}
