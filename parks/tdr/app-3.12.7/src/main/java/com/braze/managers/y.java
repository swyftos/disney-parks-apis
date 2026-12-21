package com.braze.managers;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import java.util.UUID;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.storage.z0 f24235a;

    public y(Context context, String apiKey) {
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24235a = new com.braze.storage.z0(context, apiKey);
    }

    public final String a() throws InterruptedException {
        com.braze.storage.z0 z0Var = this.f24235a;
        DataStoreKey dataStoreKey = DataStoreKey.DEVICE_ID;
        String string = z0Var.readString(dataStoreKey, null);
        if (string == null) {
            com.braze.storage.z0 z0Var2 = this.f24235a;
            DataStoreKey dataStoreKey2 = DataStoreKey.LEGACY_DEVICE_ID;
            string = z0Var2.readString(dataStoreKey2, null);
            this.f24235a.clearData(dataStoreKey2);
        }
        com.braze.storage.z0 z0Var3 = this.f24235a;
        DataStoreKey dataStoreKey3 = DataStoreKey.PERSISTENT_DEVICE_ID;
        if ((z0Var3.contains(dataStoreKey3) ? !C4448t.a(this.f24235a.readString(dataStoreKey3, null), String.valueOf(722989291)) : false) || string == null) {
            string = UUID.randomUUID().toString();
            C4448t.e(string, "toString(...)");
        }
        this.f24235a.writeData(dataStoreKey, string);
        this.f24235a.writeData(dataStoreKey3, String.valueOf(722989291));
        return string;
    }
}
