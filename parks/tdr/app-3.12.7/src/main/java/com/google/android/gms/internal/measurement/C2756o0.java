package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2756o0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f27540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Object f27541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ F0 f27542g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2756o0(F0 f10, boolean z10, int i10, String str, Object obj, Object obj2, Object obj3) {
        super(f10, false);
        this.f27542g = f10;
        this.f27540e = str;
        this.f27541f = obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        ((zzcc) C2608m.l(this.f27542g.f27100i)).logHealthData(5, this.f27540e, ObjectWrapper.r4(this.f27541f), ObjectWrapper.r4(null), ObjectWrapper.r4(null));
    }
}
