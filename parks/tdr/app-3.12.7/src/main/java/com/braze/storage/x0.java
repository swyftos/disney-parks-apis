package com.braze.storage;

import com.braze.enums.DataStoreKey;
import com.braze.storage.x0;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class x0 {
    public final p327z0.f a(p301x0.c sharedPrefs, p327z0.f currentData) {
        String str = "";
        C4448t.f(sharedPrefs, "sharedPrefs");
        C4448t.f(currentData, "currentData");
        DataStoreKey dataStoreKey = DataStoreKey.LEGACY_DEVICE_ID;
        if (currentData.b(p327z0.i.g(dataStoreKey.getKey()))) {
            return currentData;
        }
        try {
            p327z0.c cVarD = currentData.d();
            String strD = sharedPrefs.d(DataStoreKey.DEVICE_ID.getKey(), "");
            if (strD != null) {
                str = strD;
            }
            cVarD.k(p327z0.i.g(dataStoreKey.getKey()), str);
            return cVarD;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: a3.v3
                @Override // Ka.a
                public final Object invoke() {
                    return x0.a();
                }
            }, 4, (Object) null);
            return currentData;
        }
    }

    public static final String a() {
        return "Failed to migrate legacy device id to DataStore.";
    }
}
