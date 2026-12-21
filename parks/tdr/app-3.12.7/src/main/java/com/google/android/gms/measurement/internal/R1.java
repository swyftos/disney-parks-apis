package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class R1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ U1 f29716b;

    public R1(U1 u10, String str) {
        this.f29716b = u10;
        C2608m.l(str);
        this.f29715a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f29716b.f30193a.b().r().b(this.f29715a, th);
    }
}
