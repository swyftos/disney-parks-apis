package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0898f1 extends G3 implements InterfaceC0971o4 {
    private C0898f1() {
        super(C0906g1.zza);
    }

    public final List A() {
        return Collections.unmodifiableList(((C0906g1) this.b).F());
    }

    public final List B() {
        return Collections.unmodifiableList(((C0906g1) this.b).G());
    }

    public final int v() {
        return ((C0906g1) this.b).x();
    }

    public final C0890e1 w(int i) {
        return ((C0906g1) this.b).z(i);
    }

    public final C0898f1 x() {
        if (this.c) {
            u();
            this.c = false;
        }
        ((C0906g1) this.b).zzk = J3.n();
        return this;
    }

    public final C0898f1 y(int i, C0882d1 c0882d1) {
        if (this.c) {
            u();
            this.c = false;
        }
        C0906g1.J((C0906g1) this.b, i, (C0890e1) c0882d1.s());
        return this;
    }

    public final String z() {
        return ((C0906g1) this.b).E();
    }

    /* synthetic */ C0898f1(Z0 z0) {
        super(C0906g1.zza);
    }
}
