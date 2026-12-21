package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class RunnableC3187p3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f30209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f30210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ G3 f30211c;

    RunnableC3187p3(G3 g10, y4 y4Var, Bundle bundle) {
        this.f30211c = g10;
        this.f30209a = y4Var;
        this.f30210b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G3 g10 = this.f30211c;
        zzek zzekVar = g10.f29602d;
        if (zzekVar == null) {
            g10.f30193a.b().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            C2608m.l(this.f30209a);
            zzekVar.E2(this.f30210b, this.f30209a);
        } catch (RemoteException e10) {
            this.f30211c.f30193a.b().r().b("Failed to send default event parameters to service", e10);
        }
    }
}
