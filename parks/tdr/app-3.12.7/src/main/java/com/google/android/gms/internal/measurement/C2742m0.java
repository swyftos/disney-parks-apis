package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2742m0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ zzbz f27525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ F0 f27526f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2742m0(F0 f10, zzbz zzbzVar) {
        super(f10, true);
        this.f27526f = f10;
        this.f27525e = zzbzVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27526f.f27100i)).getCurrentScreenClass(this.f27525e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    protected final void b() {
        this.f27525e.J(null);
    }
}
