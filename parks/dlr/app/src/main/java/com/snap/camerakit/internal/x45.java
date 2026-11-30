package com.snap.camerakit.internal;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x45 implements cc4 {
    public final String a;
    public final hc b;
    public final Locale c;
    public final hc d;
    public final AtomicReference e;

    public x45(String str, hc hcVar) {
        Locale locale = Locale.getDefault();
        vc0.i(locale, "getDefault()");
        v84 v84Var = v84.b;
        this.a = str;
        this.b = hcVar;
        this.c = locale;
        this.d = v84Var;
        this.e = new AtomicReference();
    }

    @Override // com.snap.camerakit.internal.cc4
    public final nd0 a(rp3 rp3Var, v41 v41Var, m53 m53Var) {
        vc0.j(rp3Var, "method");
        vc0.j(v41Var, "callOptions");
        vc0.j(m53Var, "next");
        return new xu4(rp3Var, this, m53Var.e(rp3Var, v41Var));
    }
}
