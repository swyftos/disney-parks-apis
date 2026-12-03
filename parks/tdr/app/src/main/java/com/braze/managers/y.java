package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.storage.z0 f14757a;

    public y(Context context, String str) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        this.f14757a = new com.braze.storage.z0(context, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String a() throws NoWhenBranchMatchedException {
        com.braze.storage.z0 z0Var = this.f14757a;
        DataStoreKey dataStoreKey = DataStoreKey.DEVICE_ID;
        String string = z0Var.readString(dataStoreKey, null);
        if (string == null) {
            com.braze.storage.z0 z0Var2 = this.f14757a;
            DataStoreKey dataStoreKey2 = DataStoreKey.LEGACY_DEVICE_ID;
            string = z0Var2.readString(dataStoreKey2, null);
            this.f14757a.clearData(dataStoreKey2);
        }
        com.braze.storage.z0 z0Var3 = this.f14757a;
        DataStoreKey dataStoreKey3 = DataStoreKey.PERSISTENT_DEVICE_ID;
        if ((z0Var3.contains(dataStoreKey3) ? !kotlin.jvm.internal.t.a(this.f14757a.readString(dataStoreKey3, null), String.valueOf(722989291)) : false) || string == null) {
            string = UUID.randomUUID().toString();
            kotlin.jvm.internal.t.e(string, "toString(...)");
        }
        this.f14757a.writeData(dataStoreKey, string);
        this.f14757a.writeData(dataStoreKey3, String.valueOf(722989291));
        return string;
    }
}
