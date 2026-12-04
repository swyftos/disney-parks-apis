package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1388n3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ G3 b;

    RunnableC1388n3(G3 g3, y4 y4Var) {
        this.b = g3;
        this.a = y4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.b;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            C0819m.l(this.a);
            zzekVar.f1(this.a);
            this.b.a.C().t();
            this.b.r(zzekVar, null, this.a);
            this.b.E();
        } catch (RemoteException e) {
            this.b.a.b().r().b("Failed to send app launch to the service", e);
        }
    }
}
