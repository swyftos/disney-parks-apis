package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2678e0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f27402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f27403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f27404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ F0 f27405h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2678e0(F0 f10, Activity activity, String str, String str2) {
        super(f10, true);
        this.f27405h = f10;
        this.f27402e = activity;
        this.f27403f = str;
        this.f27404g = str2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27405h.f27100i)).setCurrentScreen(ObjectWrapper.r4(this.f27402e), this.f27403f, this.f27404g, this.f27678a);
    }
}
