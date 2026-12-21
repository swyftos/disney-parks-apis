package com.google.android.gms.common.api.internal;

import W4.C2003k;
import com.google.android.gms.common.api.a.b;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C2583m<A extends com.google.android.gms.common.api.a.b, L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2582l<A, L> f26500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f26501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f26502c;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.m$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a<A extends com.google.android.gms.common.api.a.b, L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2584n f26503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC2584n f26504b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C2578h f26506d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.google.android.gms.common.d[] f26507e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26509g;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Runnable f26505c = new Runnable() { // from class: com.google.android.gms.common.api.internal.Z
            @Override // java.lang.Runnable
            public final void run() {
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f26508f = true;

        /* synthetic */ a(c0 c0Var) {
        }

        public C2583m<A, L> a() {
            C2608m.b(this.f26503a != null, "Must set register function");
            C2608m.b(this.f26504b != null, "Must set unregister function");
            C2608m.b(this.f26506d != null, "Must set holder");
            return new C2583m<>(new C2571a0(this, this.f26506d, this.f26507e, this.f26508f, this.f26509g), new b0(this, (C2578h.a) C2608m.m(this.f26506d.b(), "Key must not be null")), this.f26505c, null);
        }

        public a<A, L> b(InterfaceC2584n<A, C2003k<Void>> interfaceC2584n) {
            this.f26503a = interfaceC2584n;
            return this;
        }

        public a<A, L> c(boolean z10) {
            this.f26508f = z10;
            return this;
        }

        public a<A, L> d(com.google.android.gms.common.d... dVarArr) {
            this.f26507e = dVarArr;
            return this;
        }

        public a<A, L> e(int i10) {
            this.f26509g = i10;
            return this;
        }

        public a<A, L> f(InterfaceC2584n<A, C2003k<Boolean>> interfaceC2584n) {
            this.f26504b = interfaceC2584n;
            return this;
        }

        public a<A, L> g(C2578h<L> c2578h) {
            this.f26506d = c2578h;
            return this;
        }
    }

    /* synthetic */ C2583m(AbstractC2582l abstractC2582l, r rVar, Runnable runnable, d0 d0Var) {
        this.f26500a = abstractC2582l;
        this.f26501b = rVar;
        this.f26502c = runnable;
    }

    public static <A extends com.google.android.gms.common.api.a.b, L> a<A, L> a() {
        return new a<>(null);
    }
}
