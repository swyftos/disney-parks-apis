package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class H0 extends G3 implements InterfaceC2760o4 {
    private H0() {
        super(I0.zza);
    }

    public final T0 A(int i10) {
        return ((I0) this.f27124b).B(i10);
    }

    public final int v() {
        return ((I0) this.f27124b).x();
    }

    public final int w() {
        return ((I0) this.f27124b).y();
    }

    public final H0 x(int i10, J0 j10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        I0.F((I0) this.f27124b, i10, (K0) j10.s());
        return this;
    }

    public final H0 y(int i10, S0 s10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        I0.E((I0) this.f27124b, i10, (T0) s10.s());
        return this;
    }

    public final K0 z(int i10) {
        return ((I0) this.f27124b).A(i10);
    }

    /* synthetic */ H0(G0 g10) {
        super(I0.zza);
    }
}
