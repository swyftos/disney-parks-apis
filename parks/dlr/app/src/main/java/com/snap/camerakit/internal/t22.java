package com.snap.camerakit.internal;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t22 {
    public final Context a;
    public final dn5 b;
    public final zg2 c;
    public final zg2 d;
    public final zg2 e;
    public zg2 f;
    public final zg2 g;
    public final zg2 h;
    public final Looper i;
    public final yv1 j;
    public final int k;
    public final boolean l;
    public final in2 m;
    public final c46 n;
    public final long o;
    public final long p;
    public boolean q;

    /* JADX WARN: Illegal instructions before constructor call */
    public t22(Context context, final fw4 fw4Var) {
        final ml0 ml0Var = ew0.a;
        this(context, new zg2() { // from class: com.snap.camerakit.internal.n22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t22.d(fw4Var);
            }
        }, new zg2() { // from class: com.snap.camerakit.internal.o22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t22.b(ml0Var);
            }
        });
    }

    public static /* synthetic */ x0 a(x0 x0Var) {
        return x0Var;
    }

    public static /* synthetic */ ew0 b(ew0 ew0Var) {
        return ew0Var;
    }

    public static /* synthetic */ fw4 d(fw4 fw4Var) {
        return fw4Var;
    }

    public static /* synthetic */ ve5 e(Context context) {
        return new zh2(context);
    }

    public static rs4 g(Context context) {
        vs0 vs0Var;
        synchronized (vs0.class) {
            try {
                if (vs0.t == null) {
                    ki0 ki0Var = new ki0(context);
                    vs0.t = new vs0(ki0Var.a, ki0Var.b, ki0Var.c, ki0Var.d, ki0Var.e);
                }
                vs0Var = vs0.t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vs0Var;
    }

    public final rf4 c() {
        dn5 dn5Var = this.b;
        dn5Var.getClass();
        return new rf4(dn5Var);
    }

    public final t22 f(final x0 x0Var) {
        if (this.q) {
            throw new IllegalStateException();
        }
        this.f = new zg2() { // from class: com.snap.camerakit.internal.m22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t22.a(x0Var);
            }
        };
        return this;
    }

    public t22(final Context context, zg2 zg2Var, zg2 zg2Var2) {
        this(context, zg2Var, zg2Var2, new zg2() { // from class: com.snap.camerakit.internal.p22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t22.e(context);
            }
        }, new zg2() { // from class: com.snap.camerakit.internal.q22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return new x0();
            }
        }, new zg2() { // from class: com.snap.camerakit.internal.r22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return t22.g(context);
            }
        });
    }

    public t22(Context context, zg2 zg2Var, zg2 zg2Var2, zg2 zg2Var3, zg2 zg2Var4, zg2 zg2Var5) {
        this.a = context;
        this.c = zg2Var;
        this.d = zg2Var2;
        this.e = zg2Var3;
        this.f = zg2Var4;
        this.g = zg2Var5;
        this.h = new zg2() { // from class: com.snap.camerakit.internal.s22
            @Override // com.snap.camerakit.internal.zg2
            public final Object get() {
                return this.a.c();
            }
        };
        int i = up3.a;
        Looper looperMyLooper = Looper.myLooper();
        this.i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.j = yv1.f;
        this.k = 1;
        this.l = true;
        this.m = in2.c;
        this.n = new c46(up3.e(20L), up3.e(500L));
        this.b = vi.a;
        this.o = 500L;
        this.p = 2000L;
    }
}
