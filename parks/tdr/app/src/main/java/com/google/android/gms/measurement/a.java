package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.measurement.internal.U2;
import com.google.android.gms.measurement.internal.W1;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class a extends d {
    private final W1 a;
    private final U2 b;

    public a(W1 w1) {
        super(null);
        C0819m.l(w1);
        this.a = w1;
        this.b = w1.I();
    }

    @Override // T4.u
    public final String a() {
        return this.b.W();
    }

    @Override // T4.u
    public final String b() {
        return this.b.V();
    }

    @Override // T4.u
    public final String i() {
        return this.b.X();
    }

    @Override // T4.u
    public final String k() {
        return this.b.V();
    }

    @Override // T4.u
    public final int l(String str) {
        this.b.Q(str);
        return 25;
    }

    @Override // T4.u
    public final void m(String str, String str2, Bundle bundle) {
        this.b.r(str, str2, bundle);
    }

    @Override // T4.u
    public final void n(String str) {
        this.a.y().l(str, this.a.c().c());
    }

    @Override // T4.u
    public final void o(String str) {
        this.a.y().m(str, this.a.c().c());
    }

    @Override // T4.u
    public final List p(String str, String str2) {
        return this.b.Z(str, str2);
    }

    @Override // T4.u
    public final Map q(String str, String str2, boolean z) {
        return this.b.a0(str, str2, z);
    }

    @Override // T4.u
    public final void r(Bundle bundle) {
        this.b.D(bundle);
    }

    @Override // T4.u
    public final void s(String str, String str2, Bundle bundle) {
        this.a.I().o(str, str2, bundle);
    }

    @Override // T4.u
    public final long zzb() {
        return this.a.N().r0();
    }
}
