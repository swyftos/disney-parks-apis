package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.x0;
import com.braze.support.BrazeLogger;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x0 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final A0.f a(p118y0.c cVar, A0.f fVar) throws NoWhenBranchMatchedException {
        String str = "";
        kotlin.jvm.internal.t.f(cVar, "sharedPrefs");
        kotlin.jvm.internal.t.f(fVar, "currentData");
        DataStoreKey dataStoreKey = DataStoreKey.LEGACY_DEVICE_ID;
        if (fVar.b(A0.i.g(dataStoreKey.getKey()))) {
            return fVar;
        }
        try {
            A0.c cVarD = fVar.d();
            String strD = cVar.d(DataStoreKey.DEVICE_ID.getKey(), "");
            if (strD != null) {
                str = strD;
            }
            cVarD.k(A0.i.g(dataStoreKey.getKey()), str);
            return cVarD;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: b3.v3
                public final Object invoke() {
                    return x0.a();
                }
            }, 4, (Object) null);
            return fVar;
        }
    }

    public static final String a() {
        return "Failed to migrate legacy device id to DataStore.";
    }
}
