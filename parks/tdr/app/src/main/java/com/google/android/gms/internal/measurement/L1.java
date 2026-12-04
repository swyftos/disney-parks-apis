package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L1 extends G3 implements InterfaceC0971o4 {
    private L1() {
        super(M1.zza);
    }

    public final L1 v(Iterable iterable) {
        if (this.c) {
            u();
            this.c = false;
        }
        M1.D((M1) this.b, iterable);
        return this;
    }

    public final L1 w(int i) {
        if (this.c) {
            u();
            this.c = false;
        }
        M1.C((M1) this.b, i);
        return this;
    }

    /* synthetic */ L1(C0946l1 c0946l1) {
        super(M1.zza);
    }
}
