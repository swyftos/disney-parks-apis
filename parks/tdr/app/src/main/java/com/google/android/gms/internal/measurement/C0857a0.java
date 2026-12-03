package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0857a0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ Bundle e;
    final /* synthetic */ F0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0857a0(F0 f0, Bundle bundle) {
        super(f0, true);
        this.f = f0;
        this.e = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.f.i)).setConditionalUserProperty(this.e, this.a);
    }
}
