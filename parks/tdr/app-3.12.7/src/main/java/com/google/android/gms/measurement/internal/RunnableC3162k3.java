package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3162k3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f30107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ G3 f30108b;

    RunnableC3162k3(G3 g10, y4 y4Var) {
        this.f30108b = g10;
        this.f30107a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30108b;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            C2608m.l(this.f30107a);
            zzekVar.P1(this.f30107a);
        } catch (RemoteException e10) {
            this.f30108b.f30193a.b().r().b("Failed to reset data on the service: remote exception", e10);
        }
        this.f30108b.E();
    }
}
