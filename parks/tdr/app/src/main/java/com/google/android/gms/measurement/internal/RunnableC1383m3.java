package com.google.android.gms.measurement.internal;

import T4.EnumC0754a;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1383m3 implements Runnable {
    final /* synthetic */ y4 a;
    final /* synthetic */ zzcf b;
    final /* synthetic */ G3 c;

    RunnableC1383m3(G3 g3, y4 y4Var, zzcf zzcfVar) {
        this.c = g3;
        this.a = y4Var;
        this.b = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W1 w1;
        String strV2 = null;
        try {
            if (this.c.a.F().q().i(EnumC0754a.ANALYTICS_STORAGE)) {
                G3 g3 = this.c;
                zzek zzekVar = g3.d;
                if (zzekVar == null) {
                    g3.a.b().r().a("Failed to get app instance id");
                    w1 = this.c.a;
                } else {
                    C0819m.l(this.a);
                    strV2 = zzekVar.V2(this.a);
                    if (strV2 != null) {
                        this.c.a.I().C(strV2);
                        this.c.a.F().g.b(strV2);
                    }
                    this.c.E();
                    w1 = this.c.a;
                }
            } else {
                this.c.a.b().x().a("Analytics storage consent denied; will not get app instance id");
                this.c.a.I().C(null);
                this.c.a.F().g.b(null);
                w1 = this.c.a;
            }
        } catch (RemoteException e) {
            this.c.a.b().r().b("Failed to get app instance id", e);
            w1 = this.c.a;
        } finally {
            this.c.a.N().J(this.b, null);
        }
        t4 t4VarN = w1.N();
    }
}
