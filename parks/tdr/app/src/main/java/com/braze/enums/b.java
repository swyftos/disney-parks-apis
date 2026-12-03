package com.braze.enums;

import com.braze.support.BrazeLogger;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b {
    public static final String b(String str) {
        return "DataStoreKey not found for key: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final DataStoreKey a(final String str) throws NoWhenBranchMatchedException {
        t.f(str, "key");
        DataStoreKey dataStoreKey = (DataStoreKey) ((Map) DataStoreKey.keyMap$delegate.getValue()).get(str);
        if (dataStoreKey == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: H2.e
                public final Object invoke() {
                    return com.braze.enums.b.b(str);
                }
            }, 6, (Object) null);
        }
        return dataStoreKey;
    }
}
