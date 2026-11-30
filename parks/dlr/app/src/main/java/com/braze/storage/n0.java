package com.braze.storage;

import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n0 implements Function0 {
    public final /* synthetic */ DataStoreKey a;

    public n0(DataStoreKey dataStoreKey) {
        this.a = dataStoreKey;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Failed to write list to DataStore for key: " + this.a.getKey();
    }
}
