package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ez5 extends wi0 {
    public final /* synthetic */ n5 e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez5(String str, n5 n5Var, long j) {
        super(str, true);
        this.e = n5Var;
        this.f = j;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        z53 z53Var;
        n5 n5Var = this.e;
        synchronized (n5Var) {
            try {
                if (!n5Var.t && (z53Var = n5Var.j) != null) {
                    int i = n5Var.v ? n5Var.u : -1;
                    n5Var.u++;
                    n5Var.v = true;
                    if (i != -1) {
                        n5Var.e(new SocketTimeoutException("sent ping but didn't receive pong within " + n5Var.c + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
                    } else {
                        try {
                            yn3 yn3Var = yn3.d;
                            vc0.j(yn3Var, "payload");
                            z53Var.b(9, yn3Var);
                        } catch (IOException e) {
                            n5Var.e(e, null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f;
    }
}
