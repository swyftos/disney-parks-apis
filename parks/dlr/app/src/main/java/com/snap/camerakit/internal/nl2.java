package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class nl2 {
    public static nb2 a(int i, fj5 fj5Var, t70 t70Var) throws z11, EOFException, InterruptedIOException {
        nb2 nb2VarA = nb2.a(fj5Var, t70Var);
        while (nb2VarA.a != i) {
            LogInstrumentation.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + nb2VarA.a);
            long j = nb2VarA.b + 8;
            if (j > 2147483647L) {
                throw new z11("Chunk is too large (~2GB+) to skip; id: " + nb2VarA.a, null, false, 1);
            }
            int i2 = (int) j;
            h23 h23Var = (h23) fj5Var;
            h23Var.h(i2);
            nb2VarA = nb2.a(h23Var, t70Var);
        }
        return nb2VarA;
    }

    public static boolean b(fj5 fj5Var) {
        t70 t70Var = new t70(8);
        int i = nb2.a(fj5Var, t70Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        ((h23) fj5Var).g(t70Var.a, 0, 4, false);
        t70Var.l(0);
        int iA = t70Var.a();
        if (iA == 1463899717) {
            return true;
        }
        LogInstrumentation.e("WavHeaderReader", "Unsupported form type: " + iA);
        return false;
    }
}
