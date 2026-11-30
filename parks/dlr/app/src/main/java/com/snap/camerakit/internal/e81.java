package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class e81 {
    public static final ti a(final og1 og1Var, final z40 z40Var) {
        return gc0.a(new Runnable() { // from class: com.snap.camerakit.internal.d81
            @Override // java.lang.Runnable
            public final void run() {
                e81.e(og1Var, z40Var);
            }
        });
    }

    public static final ti b(y22 y22Var, Runnable runnable, og1 og1Var) {
        vc0.j(y22Var, "<this>");
        vc0.j(runnable, "runnable");
        z40 z40Var = new z40();
        if (og1Var != null) {
            og1Var.a(z40Var);
        }
        d04.a(z40Var.a, y22Var.l(d(runnable, og1Var, z40Var)));
        return a(og1Var, z40Var);
    }

    public static final gc0 c(bd4 bd4Var, mo2 mo2Var, og1 og1Var) {
        vc0.j(bd4Var, "<this>");
        return og1Var != null ? bd4Var.j(mo2Var, og1Var) : bd4Var.i(mo2Var, oi4.e, oi4.c);
    }

    public static final Runnable d(final Runnable runnable, final og1 og1Var, final z40 z40Var) {
        return new Runnable() { // from class: com.snap.camerakit.internal.c81
            @Override // java.lang.Runnable
            public final void run() {
                e81.f(runnable, og1Var, z40Var);
            }
        };
    }

    public static final void e(og1 og1Var, z40 z40Var) {
        vc0.j(z40Var, "$disposable");
        if (og1Var == null) {
            d04.a(z40Var.a);
        } else {
            og1Var.c(z40Var);
        }
    }

    public static final void f(Runnable runnable, og1 og1Var, z40 z40Var) {
        vc0.j(runnable, "$this_toSafe");
        vc0.j(z40Var, "$disposable");
        try {
            runnable.run();
        } finally {
            if (og1Var != null) {
                og1Var.b(z40Var);
            }
        }
    }
}
