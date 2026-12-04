package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class RunnableC1407r3 implements Runnable {
    final /* synthetic */ C1423v a;
    final /* synthetic */ String b;
    final /* synthetic */ zzcf c;
    final /* synthetic */ G3 d;

    RunnableC1407r3(G3 g3, C1423v c1423v, String str, zzcf zzcfVar) {
        this.d = g3;
        this.a = c1423v;
        this.b = str;
        this.c = zzcfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.measurement.zzcf] */
    @Override // java.lang.Runnable
    public final void run() {
        W1 w1;
        byte[] bArrR2 = null;
        try {
            try {
                G3 g3 = this.d;
                zzek zzekVar = g3.d;
                if (zzekVar == null) {
                    g3.a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    w1 = this.d.a;
                } else {
                    bArrR2 = zzekVar.R2(this.a, this.b);
                    this.d.E();
                    w1 = this.d.a;
                }
            } catch (RemoteException e) {
                this.d.a.b().r().b("Failed to send event to the service to bundle", e);
                w1 = this.d.a;
            }
            t4 t4VarN = w1.N();
        } finally {
            this.d.a.N().G(this.c, bArrR2);
        }
    }
}
