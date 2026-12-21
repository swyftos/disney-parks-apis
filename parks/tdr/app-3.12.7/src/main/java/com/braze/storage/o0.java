package com.braze.storage;

import com.braze.enums.DataStoreKey;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o0 implements Ka.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f24719a;

    public o0(DataStoreKey dataStoreKey) {
        this.f24719a = dataStoreKey;
    }

    @Override // Ka.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Key " + this.f24719a.getKey() + " is not a LIST type. Cannot write key:" + this.f24719a.getKey();
    }
}
