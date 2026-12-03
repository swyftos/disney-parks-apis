package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1393o3 implements Runnable {
    final /* synthetic */ Z2 a;
    final /* synthetic */ G3 b;

    RunnableC1393o3(G3 g3, Z2 z2) {
        this.b = g3;
        this.a = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.b;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            Z2 z2 = this.a;
            if (z2 == null) {
                zzekVar.n1(0L, null, null, g3.a.f().getPackageName());
            } else {
                zzekVar.n1(z2.c, z2.a, z2.b, g3.a.f().getPackageName());
            }
            this.b.E();
        } catch (RemoteException e) {
            this.b.a.b().r().b("Failed to send current screen to the service", e);
        }
    }
}
