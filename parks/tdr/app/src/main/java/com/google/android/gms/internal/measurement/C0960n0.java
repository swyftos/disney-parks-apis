package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0960n0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ boolean g;
    final /* synthetic */ zzbz h;
    final /* synthetic */ F0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0960n0(F0 f0, String str, String str2, boolean z, zzbz zzbzVar) {
        super(f0, true);
        this.i = f0;
        this.e = str;
        this.f = str2;
        this.g = z;
        this.h = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.i.i)).getUserProperties(this.e, this.f, this.g, this.h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    protected final void b() {
        this.h.J(null);
    }
}
