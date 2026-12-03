package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class J0 extends G3 implements InterfaceC0971o4 {
    private J0() {
        super(K0.zza);
    }

    public final int v() {
        return ((K0) this.b).w();
    }

    public final J0 w(String str) {
        if (this.c) {
            u();
            this.c = false;
        }
        K0.E((K0) this.b, str);
        return this;
    }

    public final J0 x(int i, M0 m0) {
        if (this.c) {
            u();
            this.c = false;
        }
        K0.F((K0) this.b, i, m0);
        return this;
    }

    public final M0 y(int i) {
        return ((K0) this.b).A(i);
    }

    public final String z() {
        return ((K0) this.b).C();
    }

    /* synthetic */ J0(G0 g0) {
        super(K0.zza);
    }
}
