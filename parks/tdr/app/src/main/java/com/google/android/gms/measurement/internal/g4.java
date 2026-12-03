package com.google.android.gms.measurement.internal;

import T4.C0755b;
import T4.EnumC0754a;
import com.google.android.gms.common.internal.C0819m;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class g4 implements Callable {
    final /* synthetic */ y4 a;
    final /* synthetic */ m4 b;

    g4(m4 m4Var, y4 y4Var) {
        this.b = m4Var;
        this.a = y4Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        C0755b c0755bV = this.b.V((String) C0819m.l(this.a.a));
        EnumC0754a enumC0754a = EnumC0754a.ANALYTICS_STORAGE;
        if (c0755bV.i(enumC0754a) && C0755b.b(this.a.v).i(enumC0754a)) {
            return this.b.S(this.a).e0();
        }
        this.b.b().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
