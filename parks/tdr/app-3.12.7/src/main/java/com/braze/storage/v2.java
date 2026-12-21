package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u2 f24803a;

    public v2(Context context) {
        C4448t.f(context, "context");
        this.f24803a = new u2(context);
    }

    public final boolean a() {
        return C4448t.a(this.f24803a.readBoolean(DataStoreKey.SDK_ENABLEMENT, Boolean.FALSE), Boolean.TRUE);
    }
}
