package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1373k3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ G3 b;

    RunnableC1373k3(G3 g3, y4 y4Var) {
        this.b = g3;
        this.a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.b;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            C0819m.l(this.a);
            zzekVar.P1(this.a);
        } catch (RemoteException e) {
            this.b.a.b().r().b("Failed to reset data on the service: remote exception", e);
        }
        this.b.E();
    }
}
