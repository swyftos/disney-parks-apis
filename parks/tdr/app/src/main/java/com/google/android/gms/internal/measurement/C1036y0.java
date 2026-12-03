package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1036y0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ Activity e;
    final /* synthetic */ E0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1036y0(E0 e0, Activity activity) {
        super(e0.a, true);
        this.f = e0;
        this.e = activity;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.f.a.i)).onActivityResumed(ObjectWrapper.r4(this.e), this.b);
    }
}
