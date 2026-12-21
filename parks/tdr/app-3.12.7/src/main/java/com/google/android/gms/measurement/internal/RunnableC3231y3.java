package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.measurement.zzcf;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3231y3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f30387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ y4 f30389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzcf f30390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ G3 f30391e;

    RunnableC3231y3(G3 g10, String str, String str2, y4 y4Var, zzcf zzcfVar) {
        this.f30391e = g10;
        this.f30387a = str;
        this.f30388b = str2;
        this.f30389c = y4Var;
        this.f30390d = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W1 w10;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                G3 g10 = this.f30391e;
                zzek zzekVar = g10.f29602d;
                if (zzekVar == null) {
                    g10.f30193a.b().r().c("Failed to get conditional properties; not connected to service", this.f30387a, this.f30388b);
                    w10 = this.f30391e.f30193a;
                } else {
                    C2608m.l(this.f30389c);
                    arrayList = t4.v(zzekVar.F3(this.f30387a, this.f30388b, this.f30389c));
                    this.f30391e.E();
                    w10 = this.f30391e.f30193a;
                }
            } catch (RemoteException e10) {
                this.f30391e.f30193a.b().r().d("Failed to get conditional properties; remote exception", this.f30387a, this.f30388b, e10);
                w10 = this.f30391e.f30193a;
            }
            t4 t4VarN = w10.N();
        } finally {
            this.f30391e.f30193a.N().E(this.f30390d, arrayList);
        }
    }
}
