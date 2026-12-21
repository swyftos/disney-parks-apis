package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2791t1 extends G3 implements InterfaceC2760o4 {
    private C2791t1() {
        super(C2798u1.zza);
    }

    public final C2791t1 A(C2826y1 c2826y1) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.G((C2798u1) this.f27124b, c2826y1);
        return this;
    }

    public final C2791t1 B() {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        ((C2798u1) this.f27124b).zzf = J3.n();
        return this;
    }

    public final C2791t1 C(int i10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.J((C2798u1) this.f27124b, i10);
        return this;
    }

    public final C2791t1 E(String str) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.L((C2798u1) this.f27124b, str);
        return this;
    }

    public final C2791t1 F(int i10, C2819x1 c2819x1) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.F((C2798u1) this.f27124b, i10, (C2826y1) c2819x1.s());
        return this;
    }

    public final C2791t1 G(int i10, C2826y1 c2826y1) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.F((C2798u1) this.f27124b, i10, c2826y1);
        return this;
    }

    public final C2791t1 J(long j10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.N((C2798u1) this.f27124b, j10);
        return this;
    }

    public final C2791t1 L(long j10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.M((C2798u1) this.f27124b, j10);
        return this;
    }

    public final C2826y1 M(int i10) {
        return ((C2798u1) this.f27124b).C(i10);
    }

    public final String N() {
        return ((C2798u1) this.f27124b).D();
    }

    public final List O() {
        return Collections.unmodifiableList(((C2798u1) this.f27124b).E());
    }

    public final boolean P() {
        return ((C2798u1) this.f27124b).Q();
    }

    public final int v() {
        return ((C2798u1) this.f27124b).x();
    }

    public final long w() {
        return ((C2798u1) this.f27124b).y();
    }

    public final long x() {
        return ((C2798u1) this.f27124b).z();
    }

    public final C2791t1 y(Iterable iterable) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.H((C2798u1) this.f27124b, iterable);
        return this;
    }

    public final C2791t1 z(C2819x1 c2819x1) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2798u1.G((C2798u1) this.f27124b, (C2826y1) c2819x1.s());
        return this;
    }

    /* synthetic */ C2791t1(C2735l1 c2735l1) {
        super(C2798u1.zza);
    }
}
