package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class n0 extends j0 {
    public final C0789h.a c;

    public n0(C0789h.a aVar, C0767k c0767k) {
        super(4, c0767k);
        this.c = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final boolean f(I i) {
        Y y = (Y) i.v().get(this.c);
        return y != null && y.a.f();
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final com.google.android.gms.common.d[] g(I i) {
        Y y = (Y) i.v().get(this.c);
        if (y == null) {
            return null;
        }
        return y.a.c();
    }

    @Override // com.google.android.gms.common.api.internal.j0
    public final void h(I i) throws RemoteException {
        Y y = (Y) i.v().remove(this.c);
        if (y == null) {
            this.b.e(Boolean.FALSE);
            return;
        }
        y.b.b(i.t(), this.b);
        y.a.a();
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final /* bridge */ /* synthetic */ void d(C0800t c0800t, boolean z) {
    }
}
