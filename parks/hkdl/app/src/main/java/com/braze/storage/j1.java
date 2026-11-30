package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j1 {
    public final SdkEnablementDataStoreProvider a;

    public j1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SdkEnablementDataStoreProvider(context);
    }

    public final boolean a() {
        return Intrinsics.areEqual(this.a.readBoolean(DataStoreKey.SDK_ENABLEMENT, Boolean.FALSE), Boolean.TRUE);
    }
}
