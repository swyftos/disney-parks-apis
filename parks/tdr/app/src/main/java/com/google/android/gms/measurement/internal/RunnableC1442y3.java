package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1442y3 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ y4 c;
    final /* synthetic */ zzcf d;
    final /* synthetic */ G3 e;

    RunnableC1442y3(G3 g3, String str, String str2, y4 y4Var, zzcf zzcfVar) {
        this.e = g3;
        this.a = str;
        this.b = str2;
        this.c = y4Var;
        this.d = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W1 w1;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                G3 g3 = this.e;
                zzek zzekVar = g3.d;
                if (zzekVar == null) {
                    g3.a.b().r().c("Failed to get conditional properties; not connected to service", this.a, this.b);
                    w1 = this.e.a;
                } else {
                    C0819m.l(this.c);
                    arrayList = t4.v(zzekVar.G3(this.a, this.b, this.c));
                    this.e.E();
                    w1 = this.e.a;
                }
            } catch (RemoteException e) {
                this.e.a.b().r().d("Failed to get conditional properties; remote exception", this.a, this.b, e);
                w1 = this.e.a;
            }
            t4 t4VarN = w1.N();
        } finally {
            this.e.a.N().E(this.d, arrayList);
        }
    }
}
