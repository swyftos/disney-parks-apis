package com.braze.storage;

import com.braze.enums.DataStoreKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l0 implements Ka.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f24688a;

    public l0(DataStoreKey dataStoreKey) {
        this.f24688a = dataStoreKey;
    }

    @Override // Ka.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Failed to read map from DataStore for key: " + this.f24688a.getKey();
    }
}
