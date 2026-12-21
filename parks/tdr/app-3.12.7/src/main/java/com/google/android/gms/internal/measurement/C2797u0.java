package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2797u0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f27631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f27632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ Object f27633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ boolean f27634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ F0 f27635i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2797u0(F0 f10, String str, String str2, Object obj, boolean z10) {
        super(f10, true);
        this.f27635i = f10;
        this.f27631e = str;
        this.f27632f = str2;
        this.f27633g = obj;
        this.f27634h = z10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27635i.f27100i)).setUserProperty(this.f27631e, this.f27632f, ObjectWrapper.r4(this.f27633g), this.f27634h, this.f27678a);
    }
}
