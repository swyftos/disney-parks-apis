package com.snap.camerakit.internal;

import java.net.Socket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eo3 extends wi0 {
    public final /* synthetic */ jy3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo3(jy3 jy3Var, String str) {
        super(str, true);
        this.e = jy3Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        jy3 jy3Var = this.e;
        long jNanoTime = System.nanoTime();
        int i = 0;
        long j = Long.MIN_VALUE;
        gd3 gd3Var = null;
        int i2 = 0;
        for (gd3 gd3Var2 : jy3Var.d) {
            vc0.i(gd3Var2, "connection");
            synchronized (gd3Var2) {
                if (jy3Var.a(gd3Var2, jNanoTime) > 0) {
                    i2++;
                } else {
                    i++;
                    long j2 = jNanoTime - gd3Var2.q;
                    if (j2 > j) {
                        gd3Var = gd3Var2;
                        j = j2;
                    }
                }
            }
        }
        long j3 = jy3Var.a;
        if (j < j3 && i <= 5) {
            if (i > 0) {
                return j3 - j;
            }
            if (i2 > 0) {
                return j3;
            }
            return -1L;
        }
        vc0.d(gd3Var);
        synchronized (gd3Var) {
            if (!gd3Var.p.isEmpty()) {
                return 0L;
            }
            if (gd3Var.q + j != jNanoTime) {
                return 0L;
            }
            gd3Var.j = true;
            jy3Var.d.remove(gd3Var);
            Socket socket = gd3Var.d;
            vc0.d(socket);
            bf3.p(socket);
            if (jy3Var.d.isEmpty()) {
                jy3Var.b.a();
            }
            return 0L;
        }
    }
}
