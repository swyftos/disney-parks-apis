package org.chromium.net.impl;

import android.content.Context;
import android.os.Build;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public final class u0 {
    private static final String a = "u0";
    private static t0 b;

    private u0() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0013, B:15:0x001f, B:16:0x0026, B:18:0x002a, B:19:0x0031, B:20:0x0033), top: B:26:0x0003, inners: #0 }] */
    public static t0 a(Context context, t0.d dVar) {
        t0 t0Var;
        synchronized (u0.class) {
            if (b == null && Build.VERSION.SDK_INT >= 30 && v0.b(context, dVar)) {
                try {
                    b = new ko0.a(1);
                } catch (Exception e) {
                    LogInstrumentation.e(a, "Exception creating an instance of CronetLoggerImpl", e);
                }
                if (b == null) {
                    b = new o1();
                }
                t0Var = b;
            } else {
                if (b == null) {
                    b = new o1();
                }
                t0Var = b;
            }
            throw th;
        }
        return t0Var;
    }
}
