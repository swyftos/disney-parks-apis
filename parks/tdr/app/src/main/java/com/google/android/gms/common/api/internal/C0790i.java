package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0790i {
    public static <L> C0789h<L> a(L l, Looper looper, String str) {
        C0819m.m(l, "Listener must not be null");
        C0819m.m(looper, "Looper must not be null");
        C0819m.m(str, "Listener type must not be null");
        return new C0789h<>(looper, l, str);
    }

    public static <L> C0789h<L> b(L l, Executor executor, String str) {
        C0819m.m(l, "Listener must not be null");
        C0819m.m(executor, "Executor must not be null");
        C0819m.m(str, "Listener type must not be null");
        return new C0789h<>(executor, l, str);
    }

    public static <L> C0789h.a<L> c(L l, String str) {
        C0819m.m(l, "Listener must not be null");
        C0819m.m(str, "Listener type must not be null");
        C0819m.g(str, "Listener type must not be empty");
        return new C0789h.a<>(l, str);
    }
}
