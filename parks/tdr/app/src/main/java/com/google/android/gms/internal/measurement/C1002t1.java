package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1002t1 extends G3 implements InterfaceC0971o4 {
    private C1002t1() {
        super(C1009u1.zza);
    }

    public final C1002t1 A(C1037y1 c1037y1) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.G((C1009u1) this.b, c1037y1);
        return this;
    }

    public final C1002t1 B() {
        if (this.c) {
            u();
            this.c = false;
        }
        ((C1009u1) this.b).zzf = J3.n();
        return this;
    }

    public final C1002t1 C(int i) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.J((C1009u1) this.b, i);
        return this;
    }

    public final C1002t1 D(String str) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.K((C1009u1) this.b, str);
        return this;
    }

    public final C1002t1 F(int i, C1030x1 c1030x1) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.F((C1009u1) this.b, i, (C1037y1) c1030x1.s());
        return this;
    }

    public final C1002t1 H(int i, C1037y1 c1037y1) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.F((C1009u1) this.b, i, c1037y1);
        return this;
    }

    public final C1002t1 I(long j) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.M((C1009u1) this.b, j);
        return this;
    }

    public final C1002t1 J(long j) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.L((C1009u1) this.b, j);
        return this;
    }

    public final C1037y1 K(int i) {
        return ((C1009u1) this.b).C(i);
    }

    public final String L() {
        return ((C1009u1) this.b).D();
    }

    public final List M() {
        return Collections.unmodifiableList(((C1009u1) this.b).E());
    }

    public final boolean N() {
        return ((C1009u1) this.b).S();
    }

    public final int v() {
        return ((C1009u1) this.b).x();
    }

    public final long w() {
        return ((C1009u1) this.b).y();
    }

    public final long x() {
        return ((C1009u1) this.b).z();
    }

    public final C1002t1 y(Iterable iterable) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.H((C1009u1) this.b, iterable);
        return this;
    }

    public final C1002t1 z(C1030x1 c1030x1) {
        if (this.c) {
            u();
            this.c = false;
        }
        C1009u1.G((C1009u1) this.b, (C1037y1) c1030x1.s());
        return this;
    }

    /* synthetic */ C1002t1(C0946l1 c0946l1) {
        super(C1009u1.zza);
    }
}
