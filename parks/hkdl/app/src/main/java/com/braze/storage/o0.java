package com.braze.storage;

import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o0 implements Function0 {
    public final /* synthetic */ DataStoreKey a;

    public o0(DataStoreKey dataStoreKey) {
        this.a = dataStoreKey;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Key " + this.a.getKey() + " is not a MAP type. Cannot write key:" + this.a.getKey();
    }
}
