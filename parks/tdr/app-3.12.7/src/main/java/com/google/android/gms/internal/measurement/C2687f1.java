package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2687f1 extends G3 implements InterfaceC2760o4 {
    private C2687f1() {
        super(C2695g1.zza);
    }

    public final List A() {
        return Collections.unmodifiableList(((C2695g1) this.f27124b).F());
    }

    public final List B() {
        return Collections.unmodifiableList(((C2695g1) this.f27124b).G());
    }

    public final int v() {
        return ((C2695g1) this.f27124b).x();
    }

    public final C2679e1 w(int i10) {
        return ((C2695g1) this.f27124b).z(i10);
    }

    public final C2687f1 x() {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        ((C2695g1) this.f27124b).zzk = J3.n();
        return this;
    }

    public final C2687f1 y(int i10, C2671d1 c2671d1) {
        if (this.f27125c) {
            u();
            this.f27125c = false;
        }
        C2695g1.J((C2695g1) this.f27124b, i10, (C2679e1) c2671d1.s());
        return this;
    }

    public final String z() {
        return ((C2695g1) this.f27124b).E();
    }

    /* synthetic */ C2687f1(Z0 z10) {
        super(C2695g1.zza);
    }
}
