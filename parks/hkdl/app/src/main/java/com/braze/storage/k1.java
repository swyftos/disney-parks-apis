package com.braze.storage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k1 {
    public final SdkMetadataDataStoreProvider a;

    public k1(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "userId");
        Intrinsics.checkNotNullParameter(str2, "apiKey");
        this.a = new SdkMetadataDataStoreProvider(context, str, str2);
    }
}
