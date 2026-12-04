package com.contentsquare.android.sdk;

import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0295u1 {

    @NotNull
    public final H1 a;

    @NotNull
    public final SystemInstantiable b;

    @NotNull
    public final D5 c;

    public C0295u1(@NotNull H1 h1, @NotNull SystemInstantiable systemInstantiable, @NotNull D5 d5) {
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
            C0285t1 c0285t1 = new C0285t1(str, this.b.currentTimeMillis());
            H1 h1 = this.a;
            synchronized (h1) {
                Intrinsics.checkNotNullParameter(c0285t1, "event");
                h1.a.add(c0285t1);
            }
        }
    }
}
