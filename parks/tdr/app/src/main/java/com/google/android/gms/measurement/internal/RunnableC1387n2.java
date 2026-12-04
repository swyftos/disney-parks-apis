package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C0943k6;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1387n2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ long d;
    final /* synthetic */ zzgw e;

    RunnableC1387n2(zzgw zzgwVar, String str, String str2, String str3, long j) {
        this.e = zzgwVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0943k6.b();
        if (this.e.f.U().B(null, C1366j1.m0)) {
            String str = this.a;
            if (str == null) {
                this.e.f.w(this.b, null);
                return;
            } else {
                this.e.f.w(this.b, new Z2(this.c, str, this.d));
                return;
            }
        }
        String str2 = this.a;
        if (str2 == null) {
            this.e.f.c0().K().G(this.b, null);
        } else {
            this.e.f.c0().K().G(this.b, new Z2(this.c, str2, this.d));
        }
    }
}
