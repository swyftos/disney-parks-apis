package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class r<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2578h.a f26529a;

    protected r(C2578h.a<L> aVar) {
        this.f26529a = aVar;
    }

    public C2578h.a<L> a() {
        return this.f26529a;
    }

    protected abstract void b(A a10, C2003k<Boolean> c2003k) throws RemoteException;
}
