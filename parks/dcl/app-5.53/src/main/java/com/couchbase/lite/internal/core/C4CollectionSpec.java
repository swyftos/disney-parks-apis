package com.couchbase.lite.internal.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4CollectionSpec {
    private final String collectionName;
    private final String scopeName;

    public C4CollectionSpec(String str, String str2) {
        this.scopeName = str;
        this.collectionName = str2;
    }

    public String getScopeName() {
        return this.scopeName;
    }

    public String getCollectionName() {
        return this.collectionName;
    }
}
