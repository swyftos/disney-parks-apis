package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class X3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f28913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b4 f28914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d4 f28915c = d4.h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28916d;

    X3() {
    }

    final void a() {
        this.f28913a = null;
        this.f28914b = null;
        this.f28915c.c(null);
    }

    public final boolean b(Object obj) {
        this.f28916d = true;
        b4 b4Var = this.f28914b;
        boolean z10 = b4Var != null && b4Var.a(obj);
        if (z10) {
            this.f28913a = null;
            this.f28914b = null;
            this.f28915c = null;
        }
        return z10;
    }

    protected final void finalize() {
        d4 d4Var;
        b4 b4Var = this.f28914b;
        if (b4Var != null && !b4Var.isDone()) {
            b4Var.b(new Y3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f28913a))));
        }
        if (this.f28916d || (d4Var = this.f28915c) == null) {
            return;
        }
        d4Var.c(null);
    }
}
