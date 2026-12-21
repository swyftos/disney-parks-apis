package com.google.android.gms.measurement.internal;

import S4.C1796b;
import S4.EnumC1795a;
import com.google.android.gms.common.internal.C2608m;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class g4 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y4 f29944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m4 f29945b;

    g4(m4 m4Var, y4 y4Var) {
        this.f29945b = m4Var;
        this.f29944a = y4Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        C1796b c1796bV = this.f29945b.V((String) C2608m.l(this.f29944a.f30392a));
        EnumC1795a enumC1795a = EnumC1795a.ANALYTICS_STORAGE;
        if (c1796bV.i(enumC1795a) && C1796b.b(this.f29944a.f30413v).i(enumC1795a)) {
            return this.f29945b.S(this.f29944a).e0();
        }
        this.f29945b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
