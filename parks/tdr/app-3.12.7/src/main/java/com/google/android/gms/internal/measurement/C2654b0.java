package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2654b0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f27358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f27359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Bundle f27360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ F0 f27361h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2654b0(F0 f10, String str, String str2, Bundle bundle) {
        super(f10, true);
        this.f27361h = f10;
        this.f27358e = str;
        this.f27359f = str2;
        this.f27360g = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27361h.f27100i)).clearConditionalUserProperty(this.f27358e, this.f27359f, this.f27360g);
    }
}
