package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class J0 extends G3 implements InterfaceC2760o4 {
    private J0() {
        super(K0.zza);
    }

    public final int v() {
        return ((K0) this.f27124b).w();
    }

    public final J0 w(String str) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        K0.E((K0) this.f27124b, str);
        return this;
    }

    public final J0 x(int i10, M0 m10) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        K0.F((K0) this.f27124b, i10, m10);
        return this;
    }

    public final M0 y(int i10) {
        return ((K0) this.f27124b).A(i10);
    }

    public final String z() {
        return ((K0) this.f27124b).C();
    }

    /* synthetic */ J0(G0 g10) {
        super(K0.zza);
    }
}
