package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1417t3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ G3 b;

    RunnableC1417t3(G3 g3, y4 y4Var) {
        this.b = g3;
        this.a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.b;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            C0819m.l(this.a);
            zzekVar.u2(this.a);
            this.b.E();
        } catch (RemoteException e) {
            this.b.a.b().r().b("Failed to send measurementEnabled to the service", e);
        }
    }
}
