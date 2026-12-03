package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X3 {
    Object a;
    b4 b;
    private d4 c = d4.i();
    private boolean d;

    X3() {
    }

    final void a() {
        this.a = null;
        this.b = null;
        this.c.d(null);
    }

    public final boolean b(Object obj) {
        this.d = true;
        b4 b4Var = this.b;
        boolean z = b4Var != null && b4Var.a(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    protected final void finalize() {
        d4 d4Var;
        b4 b4Var = this.b;
        if (b4Var != null && !b4Var.isDone()) {
            b4Var.c(new Y3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a))));
        }
        if (this.d || (d4Var = this.c) == null) {
            return;
        }
        d4Var.d(null);
    }
}
