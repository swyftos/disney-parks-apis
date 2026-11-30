package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.server.HybridContentServer;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mf0 implements b53 {
    public static final mf0 a = new mf0();

    @Override // com.snap.camerakit.internal.b53
    public final z20 a(b94 b94Var) throws IOException {
        z82 z82Var = b94Var.a;
        z82Var.getClass();
        synchronized (z82Var) {
            try {
                if (!z82Var.o) {
                    throw new IllegalStateException("released");
                }
                if (z82Var.n) {
                    throw new IllegalStateException("Check failed.");
                }
                if (z82Var.m) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g26 g26Var = z82Var.i;
        vc0.d(g26Var);
        e11 e11Var = z82Var.a;
        vc0.j(e11Var, "client");
        try {
            ki5 ki5Var = new ki5(z82Var, z82Var.e, g26Var, g26Var.a(b94Var.f, b94Var.g, b94Var.h, e11Var.f, !vc0.f(b94Var.e.b, HybridContentServer.WebRequestMethodType.GET)).c(e11Var, b94Var));
            z82Var.l = ki5Var;
            z82Var.q = ki5Var;
            synchronized (z82Var) {
                z82Var.m = true;
                z82Var.n = true;
            }
            if (z82Var.p) {
                throw new IOException("Canceled");
            }
            return b94.b(b94Var, 0, ki5Var, null, 61).a(b94Var.e);
        } catch (gi5 e) {
            g26Var.b(e.b);
            throw e;
        } catch (IOException e2) {
            g26Var.b(e2);
            throw new gi5(e2);
        }
    }
}
