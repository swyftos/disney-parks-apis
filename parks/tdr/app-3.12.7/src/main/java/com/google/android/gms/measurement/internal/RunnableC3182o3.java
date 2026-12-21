package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3182o3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Z2 f30194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ G3 f30195b;

    RunnableC3182o3(G3 g10, Z2 z10) {
        this.f30195b = g10;
        this.f30194a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30195b;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            Z2 z10 = this.f30194a;
            if (z10 == null) {
                zzekVar.m1(0L, null, null, g10.f30193a.f().getPackageName());
            } else {
                zzekVar.m1(z10.f29846c, z10.f29844a, z10.f29845b, g10.f30193a.f().getPackageName());
            }
            this.f30195b.E();
        } catch (RemoteException e10) {
            this.f30195b.f30193a.b().r().b("Failed to send current screen to the service", e10);
        }
    }
}
