package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ny2 {
    public static final ny2 e;
    public final boolean a;
    public final String[] b;
    public final String[] c;
    public final boolean d;

    static {
        yd2 yd2VarB = new yd2(true).b(q14.TLS_AES_128_GCM_SHA256, q14.TLS_AES_256_GCM_SHA384, q14.TLS_CHACHA20_POLY1305_SHA256, q14.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, q14.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, q14.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, q14.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, q14.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, q14.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, q14.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, q14.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, q14.TLS_RSA_WITH_AES_128_GCM_SHA256, q14.TLS_RSA_WITH_AES_256_GCM_SHA384, q14.TLS_RSA_WITH_AES_128_CBC_SHA, q14.TLS_RSA_WITH_AES_256_CBC_SHA, q14.TLS_RSA_WITH_3DES_EDE_CBC_SHA);
        yj0 yj0Var = yj0.TLS_1_3;
        yj0 yj0Var2 = yj0.TLS_1_2;
        yd2 yd2VarA = yd2VarB.a(yj0Var, yj0Var2);
        if (!yd2VarA.a) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
        yd2VarA.d = true;
        ny2 ny2Var = new ny2(yd2VarA);
        e = ny2Var;
        boolean z = ny2Var.a;
        yj0[] yj0VarArr = {yj0Var, yj0Var2, yj0.TLS_1_1, yj0.TLS_1_0};
        if (!z) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = yj0VarArr[i].javaName;
        }
        if (!z) {
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }
    }

    public ny2(yd2 yd2Var) {
        this.a = yd2Var.a;
        this.b = yd2Var.b;
        this.c = yd2Var.c;
        this.d = yd2Var.d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ny2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ny2 ny2Var = (ny2) obj;
        boolean z = this.a;
        if (z != ny2Var.a) {
            return false;
        }
        return !z || (Arrays.equals(this.b, ny2Var.b) && Arrays.equals(this.c, ny2Var.c) && this.d == ny2Var.d);
    }

    public final int hashCode() {
        if (this.a) {
            return ((((Arrays.hashCode(this.b) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + Arrays.hashCode(this.c)) * 31) + (!this.d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        q14 q14VarValueOf;
        yj0 yj0Var;
        if (!this.a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.b;
        int i = 0;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            q14[] q14VarArr = new q14[strArr.length];
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.b;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str.startsWith("SSL_")) {
                    q14VarValueOf = q14.valueOf("TLS_" + str.substring(4));
                } else {
                    q14VarValueOf = q14.valueOf(str);
                }
                q14VarArr[i2] = q14VarValueOf;
                i2++;
            }
            String[] strArr3 = x43.a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) q14VarArr.clone()));
        }
        String string = listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString();
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb.append(string);
        sb.append(", tlsVersions=");
        yj0[] yj0VarArr = new yj0[this.c.length];
        while (true) {
            String[] strArr4 = this.c;
            if (i >= strArr4.length) {
                String[] strArr5 = x43.a;
                sb.append(Collections.unmodifiableList(Arrays.asList((Object[]) yj0VarArr.clone())));
                sb.append(", supportsTlsExtensions=");
                sb.append(this.d);
                sb.append(")");
                return sb.toString();
            }
            String str2 = strArr4[i];
            if ("TLSv1.3".equals(str2)) {
                yj0Var = yj0.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                yj0Var = yj0.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                yj0Var = yj0.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                yj0Var = yj0.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    throw new IllegalArgumentException("Unexpected TLS version: " + str2);
                }
                yj0Var = yj0.SSL_3_0;
            }
            yj0VarArr[i] = yj0Var;
            i++;
        }
    }
}
