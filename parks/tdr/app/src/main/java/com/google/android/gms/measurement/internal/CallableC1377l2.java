package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class CallableC1377l2 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ zzgw b;

    CallableC1377l2(zzgw zzgwVar, String str) {
        this.b = zzgwVar;
        this.a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        this.b.f.e();
        return this.b.f.W().c0(this.a);
    }
}
