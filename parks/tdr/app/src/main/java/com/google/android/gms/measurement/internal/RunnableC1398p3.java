package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1398p3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ Bundle b;
    final /* synthetic */ G3 c;

    RunnableC1398p3(G3 g3, y4 y4Var, Bundle bundle) {
        this.c = g3;
        this.a = y4Var;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g3 = this.c;
        zzek zzekVar = g3.d;
        if (zzekVar == null) {
            g3.a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            C0819m.l(this.a);
            zzekVar.C2(this.b, this.a);
        } catch (RemoteException e) {
            this.c.a.b().r().b("Failed to send default event parameters to service", e);
        }
    }
}
