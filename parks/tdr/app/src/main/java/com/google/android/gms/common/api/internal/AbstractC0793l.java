package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0793l<A extends com.google.android.gms.common.api.a.b, L> {
    private final C0789h a;
    private final com.google.android.gms.common.d[] b;
    private final boolean c;
    private final int d;

    protected AbstractC0793l(C0789h<L> c0789h, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        this.a = c0789h;
        this.b = dVarArr;
        this.c = z;
        this.d = i;
    }

    public void a() {
        this.a.a();
    }

    public C0789h.a<L> b() {
        return this.a.b();
    }

    public com.google.android.gms.common.d[] c() {
        return this.b;
    }

    protected abstract void d(A a, C0767k<Void> c0767k) throws RemoteException;

    public final int e() {
        return this.d;
    }

    public final boolean f() {
        return this.c;
    }
}
