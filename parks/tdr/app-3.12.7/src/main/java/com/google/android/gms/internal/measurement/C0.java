package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f27066e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ zzbz f27067f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ E0 f27068g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0(E0 e10, Activity activity, zzbz zzbzVar) {
        super(e10.f27081a, true);
        this.f27068g = e10;
        this.f27066e = activity;
        this.f27067f = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27068g.f27081a.f27100i)).onActivitySaveInstanceState(ObjectWrapper.r4(this.f27066e), this.f27067f, this.f27679b);
    }
}
