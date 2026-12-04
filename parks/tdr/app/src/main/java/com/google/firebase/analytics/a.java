package com.google.firebase.analytics;

import T4.u;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.F0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class a implements u {
    final /* synthetic */ F0 a;

    a(F0 f0) {
        this.a = f0;
    }

    @Override // T4.u
    public final String a() {
        return this.a.w();
    }

    @Override // T4.u
    public final String b() {
        return this.a.v();
    }

    @Override // T4.u
    public final String i() {
        return this.a.x();
    }

    @Override // T4.u
    public final String k() {
        return this.a.y();
    }

    @Override // T4.u
    public final int l(String str) {
        return this.a.o(str);
    }

    @Override // T4.u
    public final void m(String str, String str2, Bundle bundle) {
        this.a.I(str, str2, bundle);
    }

    @Override // T4.u
    public final void n(String str) {
        this.a.E(str);
    }

    @Override // T4.u
    public final void o(String str) {
        this.a.G(str);
    }

    @Override // T4.u
    public final List p(String str, String str2) {
        return this.a.z(str, str2);
    }

    @Override // T4.u
    public final Map q(String str, String str2, boolean z) {
        return this.a.A(str, str2, z);
    }

    @Override // T4.u
    public final void r(Bundle bundle) {
        this.a.c(bundle);
    }

    @Override // T4.u
    public final void s(String str, String str2, Bundle bundle) {
        this.a.F(str, str2, bundle);
    }

    @Override // T4.u
    public final long zzb() {
        return this.a.p();
    }
}
