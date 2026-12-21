package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class l0 extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y f26499c;

    public l0(Y y10, C2003k c2003k) {
        super(3, c2003k);
        this.f26499c = y10;
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final boolean f(I i10) {
        return this.f26499c.f26439a.f();
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final com.google.android.gms.common.d[] g(I i10) {
        return this.f26499c.f26439a.c();
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void h(I i10) throws RemoteException {
        this.f26499c.f26439a.d(i10.t(), this.f26494b);
        C2578h.a aVarB = this.f26499c.f26439a.b();
        if (aVarB != null) {
            i10.v().put(aVarB, this.f26499c);
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final /* bridge */ /* synthetic */ void d(C2589t c2589t, boolean z10) {
    }
}
