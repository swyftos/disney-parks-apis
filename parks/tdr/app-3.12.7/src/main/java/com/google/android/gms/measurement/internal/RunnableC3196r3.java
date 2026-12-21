package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzcf;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3196r3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C3212v f30275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f30276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzcf f30277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ G3 f30278d;

    RunnableC3196r3(G3 g10, C3212v c3212v, String str, zzcf zzcfVar) {
        this.f30278d = g10;
        this.f30275a = c3212v;
        this.f30276b = str;
        this.f30277c = zzcfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.measurement.zzcf] */
    @Override // java.lang.Runnable
    public final void run() {
        W1 w10;
        byte[] bArrS2 = null;
        try {
            try {
                G3 g10 = this.f30278d;
                zzek zzekVar = g10.f29602d;
                if (zzekVar == null) {
                    g10.f30193a.b().r().a("Discarding data. Failed to send event to service to bundle");
                    w10 = this.f30278d.f30193a;
                } else {
                    bArrS2 = zzekVar.S2(this.f30275a, this.f30276b);
                    this.f30278d.E();
                    w10 = this.f30278d.f30193a;
                }
            } catch (RemoteException e10) {
                this.f30278d.f30193a.b().r().b("Failed to send event to the service to bundle", e10);
                w10 = this.f30278d.f30193a;
            }
            t4 t4VarN = w10.N();
        } finally {
            this.f30278d.f30193a.N().G(this.f30277c, bArrS2);
        }
    }
}
