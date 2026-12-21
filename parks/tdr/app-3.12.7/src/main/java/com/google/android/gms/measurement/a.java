package com.google.android.gms.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.measurement.internal.U2;
import com.google.android.gms.measurement.internal.W1;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W1 f29472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U2 f29473b;

    public a(W1 w10) {
        super(null);
        C2608m.l(w10);
        this.f29472a = w10;
        this.f29473b = w10.I();
    }

    @Override // S4.u
    public final String a() {
        return this.f29473b.W();
    }

    @Override // S4.u
    public final String b() {
        return this.f29473b.V();
    }

    @Override // S4.u
    public final String i() {
        return this.f29473b.X();
    }

    @Override // S4.u
    public final String k() {
        return this.f29473b.V();
    }

    @Override // S4.u
    public final int l(String str) {
        this.f29473b.Q(str);
        return 25;
    }

    @Override // S4.u
    public final void m(String str, String str2, Bundle bundle) {
        this.f29473b.r(str, str2, bundle);
    }

    @Override // S4.u
    public final void n(String str) {
        this.f29472a.y().l(str, this.f29472a.c().c());
    }

    @Override // S4.u
    public final void o(String str) {
        this.f29472a.y().m(str, this.f29472a.c().c());
    }

    @Override // S4.u
    public final List p(String str, String str2) {
        return this.f29473b.Z(str, str2);
    }

    @Override // S4.u
    public final Map q(String str, String str2, boolean z10) {
        return this.f29473b.a0(str, str2, z10);
    }

    @Override // S4.u
    public final void r(Bundle bundle) {
        this.f29473b.D(bundle);
    }

    @Override // S4.u
    public final void s(String str, String str2, Bundle bundle) {
        this.f29472a.I().o(str, str2, bundle);
    }

    @Override // S4.u
    public final long zzb() {
        return this.f29472a.N().r0();
    }
}
