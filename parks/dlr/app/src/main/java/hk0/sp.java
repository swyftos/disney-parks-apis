package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sp {
    public static final qn a(final j2 j2Var, final tm tmVar) {
        qn qnVarA = p4.a(new Runnable() { // from class: hk0.rp
            @Override // java.lang.Runnable
            public final void run() {
                sp.c(j2Var, tmVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(qnVarA, "fromRunnable {\n        i…sposable)\n        }\n    }");
        return qnVarA;
    }

    public static final Runnable b(final Runnable runnable, final j2 j2Var, final tm tmVar) {
        return new Runnable() { // from class: hk0.qp
            @Override // java.lang.Runnable
            public final void run() {
                sp.d(runnable, j2Var, tmVar);
            }
        };
    }

    public static final void c(f8 f8Var, tm disposable) {
        Intrinsics.checkNotNullParameter(disposable, "$disposable");
        if (f8Var == null) {
            d9.a(disposable.a);
        } else {
            f8Var.b(disposable);
        }
    }

    public static final void d(Runnable this_toSafe, f8 f8Var, tm disposable) {
        Intrinsics.checkNotNullParameter(this_toSafe, "$this_toSafe");
        Intrinsics.checkNotNullParameter(disposable, "$disposable");
        try {
            this_toSafe.run();
        } finally {
            if (f8Var != null) {
                f8Var.c(disposable);
            }
        }
    }
}
