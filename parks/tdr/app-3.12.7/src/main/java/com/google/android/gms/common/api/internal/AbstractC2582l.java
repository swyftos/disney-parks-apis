package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2582l<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2578h f26495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.d[] f26496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f26498d;

    protected AbstractC2582l(C2578h<L> c2578h, com.google.android.gms.common.d[] dVarArr, boolean z10, int i10) {
        this.f26495a = c2578h;
        this.f26496b = dVarArr;
        this.f26497c = z10;
        this.f26498d = i10;
    }

    public void a() {
        this.f26495a.a();
    }

    public C2578h.a<L> b() {
        return this.f26495a.b();
    }

    public com.google.android.gms.common.d[] c() {
        return this.f26496b;
    }

    protected abstract void d(A a10, C2003k<Void> c2003k) throws RemoteException;

    public final int e() {
        return this.f26498d;
    }

    public final boolean f() {
        return this.f26497c;
    }
}
