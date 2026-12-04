package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class l0 extends j0 {
    public final Y c;

    public l0(Y y, C0767k c0767k) {
        super(3, c0767k);
        this.c = y;
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final boolean f(I i) {
        return this.c.a.f();
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final com.google.android.gms.common.d[] g(I i) {
        return this.c.a.c();
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void h(I i) throws RemoteException {
        this.c.a.d(i.t(), this.b);
        C0789h.a aVarB = this.c.a.b();
        if (aVarB != null) {
            i.v().put(aVarB, this.c);
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final /* bridge */ /* synthetic */ void d(C0800t c0800t, boolean z) {
    }
}
