package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0981q0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ String e;
    final /* synthetic */ zzbz f;
    final /* synthetic */ F0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0981q0(F0 f0, String str, zzbz zzbzVar) {
        super(f0, true);
        this.g = f0;
        this.e = str;
        this.f = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.g.i)).getMaxUserProperties(this.e, this.f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    protected final void b() {
        this.f.J(null);
    }
}
