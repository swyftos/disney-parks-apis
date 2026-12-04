package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ Activity e;
    final /* synthetic */ zzbz f;
    final /* synthetic */ E0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0(E0 e0, Activity activity, zzbz zzbzVar) {
        super(e0.a, true);
        this.g = e0;
        this.e = activity;
        this.f = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.g.a.i)).onActivitySaveInstanceState(ObjectWrapper.r4(this.e), this.f, this.b);
    }
}
