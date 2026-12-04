package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class B2 {

    @NotNull
    public final H1 a;

    public B2(@NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = h1;
    }

    public final void a(@NotNull C2 c2) {
        Intrinsics.checkNotNullParameter(c2, "newEvent");
        H1 h1 = this.a;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(c2, "event");
            h1.a.add(c2);
        }
    }
}
