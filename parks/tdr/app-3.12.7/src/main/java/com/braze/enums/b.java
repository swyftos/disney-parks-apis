package com.braze.enums;

import com.braze.support.BrazeLogger;
import java.util.Map;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b {
    public static final String b(String str) {
        return "DataStoreKey not found for key: " + str;
    }

    public final DataStoreKey a(final String key) {
        C4448t.f(key, "key");
        DataStoreKey dataStoreKey = (DataStoreKey) ((Map) DataStoreKey.keyMap$delegate.getValue()).get(key);
        if (dataStoreKey == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: G2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.enums.b.b(key);
                }
            }, 6, (Object) null);
        }
        return dataStoreKey;
    }
}
