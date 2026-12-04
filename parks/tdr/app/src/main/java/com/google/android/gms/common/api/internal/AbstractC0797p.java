package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC0797p<A extends com.google.android.gms.common.api.a.b, ResultT> {
    private final com.google.android.gms.common.d[] a;
    private final boolean b;
    private final int c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.p$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends com.google.android.gms.common.api.a.b, ResultT> {
        private InterfaceC0795n a;
        private com.google.android.gms.common.d[] c;
        private boolean b = true;
        private int d = 0;

        /* synthetic */ a(i0 i0Var) {
        }

        public AbstractC0797p<A, ResultT> a() {
            C0819m.b(this.a != null, "execute parameter required");
            return new h0(this, this.c, this.b, this.d);
        }

        public a<A, ResultT> b(InterfaceC0795n<A, C0767k<ResultT>> interfaceC0795n) {
            this.a = interfaceC0795n;
            return this;
        }

        public a<A, ResultT> c(boolean z) {
            this.b = z;
            return this;
        }

        public a<A, ResultT> d(com.google.android.gms.common.d... dVarArr) {
            this.c = dVarArr;
            return this;
        }

        public a<A, ResultT> e(int i) {
            this.d = i;
            return this;
        }
    }

    protected AbstractC0797p(com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        this.a = dVarArr;
        boolean z2 = false;
        if (dVarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static <A extends com.google.android.gms.common.api.a.b, ResultT> a<A, ResultT> a() {
        return new a<>(null);
    }

    protected abstract void b(A a2, C0767k<ResultT> c0767k) throws RemoteException;

    public boolean c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final com.google.android.gms.common.d[] e() {
        return this.a;
    }
}
