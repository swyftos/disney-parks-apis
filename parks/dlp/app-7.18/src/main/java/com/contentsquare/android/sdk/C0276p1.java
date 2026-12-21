package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.p1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0276p1 {

    @NotNull
    public final H1 a;

    @NotNull
    public final SystemInstantiable b;

    @NotNull
    public final D5 c;

    public C0276p1(@NotNull H1 h1, @NotNull SystemInstantiable systemInstantiable, @NotNull D5 d5) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(d5, "configuration");
        this.a = h1;
        this.b = systemInstantiable;
        this.c = d5;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (this.c.a()) {
            C0266o1 c0266o1 = new C0266o1(str, this.b.currentTimeMillis());
            H1 h1 = this.a;
            synchronized (h1) {
                Intrinsics.checkNotNullParameter(c0266o1, DatabaseConstants.EVENT_FIELD);
                h1.a.add(c0266o1);
            }
        }
    }
}
