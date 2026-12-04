package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class R1 implements Thread.UncaughtExceptionHandler {
    private final String a;
    final /* synthetic */ U1 b;

    public R1(U1 u1, String str) {
        this.b = u1;
        C0819m.l(str);
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.a.b().r().b(this.a, th);
    }
}
