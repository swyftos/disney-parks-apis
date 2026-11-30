package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q90 {
    public static qj0 a(String str) throws IOException {
        qj0 qj0Var = qj0.HTTP_1_0;
        if (str.equals(qj0Var.protocol)) {
            return qj0Var;
        }
        qj0 qj0Var2 = qj0.HTTP_1_1;
        if (str.equals(qj0Var2.protocol)) {
            return qj0Var2;
        }
        qj0 qj0Var3 = qj0.H2_PRIOR_KNOWLEDGE;
        if (str.equals(qj0Var3.protocol)) {
            return qj0Var3;
        }
        qj0 qj0Var4 = qj0.HTTP_2;
        if (str.equals(qj0Var4.protocol)) {
            return qj0Var4;
        }
        qj0 qj0Var5 = qj0.SPDY_3;
        if (str.equals(qj0Var5.protocol)) {
            return qj0Var5;
        }
        qj0 qj0Var6 = qj0.QUIC;
        if (str.equals(qj0Var6.protocol)) {
            return qj0Var6;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }
}
