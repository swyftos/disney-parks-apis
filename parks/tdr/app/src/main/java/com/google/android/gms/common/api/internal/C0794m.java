package com.google.android.gms.common.api.internal;

import X4.C0767k;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0794m<A extends com.google.android.gms.common.api.a.b, L> {
    public final AbstractC0793l<A, L> a;
    public final r b;
    public final Runnable c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.m$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends com.google.android.gms.common.api.a.b, L> {
        private InterfaceC0795n a;
        private InterfaceC0795n b;
        private C0789h d;
        private com.google.android.gms.common.d[] e;
        private int g;
        private Runnable c = new Runnable() { // from class: com.google.android.gms.common.api.internal.Z
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        private boolean f = true;

        /* synthetic */ a(c0 c0Var) {
        }

        public C0794m<A, L> a() {
            C0819m.b(this.a != null, "Must set register function");
            C0819m.b(this.b != null, "Must set unregister function");
            C0819m.b(this.d != null, "Must set holder");
            return new C0794m<>(new C0782a0(this, this.d, this.e, this.f, this.g), new b0(this, (C0789h.a) C0819m.m(this.d.b(), "Key must not be null")), this.c, null);
        }

        public a<A, L> b(InterfaceC0795n<A, C0767k<Void>> interfaceC0795n) {
            this.a = interfaceC0795n;
            return this;
        }

        public a<A, L> c(boolean z) {
            this.f = z;
            return this;
        }

        public a<A, L> d(com.google.android.gms.common.d... dVarArr) {
            this.e = dVarArr;
            return this;
        }

        public a<A, L> e(int i) {
            this.g = i;
            return this;
        }

        public a<A, L> f(InterfaceC0795n<A, C0767k<Boolean>> interfaceC0795n) {
            this.b = interfaceC0795n;
            return this;
        }

        public a<A, L> g(C0789h<L> c0789h) {
            this.d = c0789h;
            return this;
        }
    }

    /* synthetic */ C0794m(AbstractC0793l abstractC0793l, r rVar, Runnable runnable, d0 d0Var) {
        this.a = abstractC0793l;
        this.b = rVar;
        this.c = runnable;
    }

    public static <A extends com.google.android.gms.common.api.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
