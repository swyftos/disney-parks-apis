package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class r<A extends com.google.android.gms.common.api.a.b, L> {
    private final C0789h.a a;

    protected r(C0789h.a<L> aVar) {
        this.a = aVar;
    }

    public C0789h.a<L> a() {
        return this.a;
    }

    protected abstract void b(A a, C0767k<Boolean> c0767k) throws RemoteException;
}
