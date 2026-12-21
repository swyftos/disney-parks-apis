package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0335v1 implements D1 {
    public boolean a;

    @Override // com.contentsquare.android.sdk.D1
    public final void a() {
        this.a = false;
    }

    @Override // com.contentsquare.android.sdk.D1
    public final void a(@NotNull AbstractC0211i6 abstractC0211i6) {
        Intrinsics.checkNotNullParameter(abstractC0211i6, DatabaseConstants.EVENT_FIELD);
        if (abstractC0211i6 instanceof C0315t1) {
            this.a = true;
        }
    }
}
