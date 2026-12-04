package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0256q1 implements D1 {
    public boolean a;

    @Override // com.contentsquare.android.sdk.D1
    public final void a() {
        this.a = false;
    }

    @Override // com.contentsquare.android.sdk.D1
    public final void a(@NotNull AbstractC0181i6 abstractC0181i6) {
        Intrinsics.checkNotNullParameter(abstractC0181i6, "event");
        if (abstractC0181i6 instanceof C0236o1) {
            this.a = true;
        }
    }
}
