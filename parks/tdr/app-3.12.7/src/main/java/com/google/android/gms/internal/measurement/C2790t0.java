package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2790t0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Long f27618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f27619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f27620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ Bundle f27621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f27622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f27623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ F0 f27624k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2790t0(F0 f10, Long l10, String str, String str2, Bundle bundle, boolean z10, boolean z11) {
        super(f10, true);
        this.f27624k = f10;
        this.f27618e = l10;
        this.f27619f = str;
        this.f27620g = str2;
        this.f27621h = bundle;
        this.f27622i = z10;
        this.f27623j = z11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        Long l10 = this.f27618e;
        ((zzcc) C2608m.l(this.f27624k.f27100i)).logEvent(this.f27619f, this.f27620g, this.f27621h, this.f27622i, this.f27623j, l10 == null ? this.f27678a : l10.longValue());
    }
}
