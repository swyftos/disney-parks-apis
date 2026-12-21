package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2579i {
    public static <L> C2578h<L> a(L l10, Looper looper, String str) {
        C2608m.m(l10, "Listener must not be null");
        C2608m.m(looper, "Looper must not be null");
        C2608m.m(str, "Listener type must not be null");
        return new C2578h<>(looper, l10, str);
    }

    public static <L> C2578h<L> b(L l10, Executor executor, String str) {
        C2608m.m(l10, "Listener must not be null");
        C2608m.m(executor, "Executor must not be null");
        C2608m.m(str, "Listener type must not be null");
        return new C2578h<>(executor, l10, str);
    }

    public static <L> C2578h.a<L> c(L l10, String str) {
        C2608m.m(l10, "Listener must not be null");
        C2608m.m(str, "Listener type must not be null");
        C2608m.g(str, "Listener type must not be empty");
        return new C2578h.a<>(l10, str);
    }
}
