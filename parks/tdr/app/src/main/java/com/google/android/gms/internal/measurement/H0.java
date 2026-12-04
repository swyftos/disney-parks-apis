package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class H0 extends G3 implements InterfaceC0971o4 {
    private H0() {
        super(I0.zza);
    }

    public final T0 A(int i) {
        return ((I0) this.b).B(i);
    }

    public final int v() {
        return ((I0) this.b).x();
    }

    public final int w() {
        return ((I0) this.b).y();
    }

    public final H0 x(int i, J0 j0) {
        if (this.c) {
            u();
            this.c = false;
        }
        I0.F((I0) this.b, i, (K0) j0.s());
        return this;
    }

    public final H0 y(int i, S0 s0) {
        if (this.c) {
            u();
            this.c = false;
        }
        I0.E((I0) this.b, i, (T0) s0.s());
        return this;
    }

    public final K0 z(int i) {
        return ((I0) this.b).A(i);
    }

    /* synthetic */ H0(G0 g0) {
        super(I0.zza);
    }
}
