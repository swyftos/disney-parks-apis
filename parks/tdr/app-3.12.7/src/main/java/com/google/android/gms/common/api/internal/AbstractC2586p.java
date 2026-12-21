package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC2586p<A extends com.google.android.gms.common.api.a.b, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.d[] f26515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26517c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.p$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends com.google.android.gms.common.api.a.b, ResultT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2584n f26518a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.gms.common.d[] f26520c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26519b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f26521d = 0;

        /* synthetic */ a(i0 i0Var) {
        }

        public AbstractC2586p<A, ResultT> a() {
            C2608m.b(this.f26518a != null, "execute parameter required");
            return new h0(this, this.f26520c, this.f26519b, this.f26521d);
        }

        public a<A, ResultT> b(InterfaceC2584n<A, C2003k<ResultT>> interfaceC2584n) {
            this.f26518a = interfaceC2584n;
            return this;
        }

        public a<A, ResultT> c(boolean z10) {
            this.f26519b = z10;
            return this;
        }

        public a<A, ResultT> d(com.google.android.gms.common.d... dVarArr) {
            this.f26520c = dVarArr;
            return this;
        }

        public a<A, ResultT> e(int i10) {
            this.f26521d = i10;
            return this;
        }
    }

    protected AbstractC2586p(com.google.android.gms.common.d[] dVarArr, boolean z10, int i10) {
        this.f26515a = dVarArr;
        boolean z11 = false;
        if (dVarArr != null && z10) {
            z11 = true;
        }
        this.f26516b = z11;
        this.f26517c = i10;
    }

    public static <A extends com.google.android.gms.common.api.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a10, C2003k<ResultT> c2003k) throws RemoteException;

    public boolean c() {
        return this.f26516b;
    }

    public final int d() {
        return this.f26517c;
    }

    public final com.google.android.gms.common.d[] e() {
        return this.f26515a;
    }
}
