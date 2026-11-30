package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ve1 implements b53 {
    public final boolean a;

    public ve1(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0250 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0254 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0259  */
    /* JADX WARN: Code duplicated, block: B:107:0x0261 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0274 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0288 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0290 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0298 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02a0 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02c0 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:127:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0138 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e1 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x020f A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0245 A[Catch: IOException -> 0x0109, TryCatch #0 {IOException -> 0x0109, blocks: (B:52:0x00f2, B:54:0x00fb, B:57:0x010c, B:64:0x012f, B:66:0x0138, B:67:0x0144, B:68:0x015a, B:72:0x0170, B:77:0x019c, B:92:0x0222, B:94:0x0237, B:101:0x0250, B:103:0x0254, B:107:0x0261, B:109:0x0274, B:110:0x027c, B:111:0x0286, B:96:0x0245, B:78:0x01b1, B:79:0x01b8, B:80:0x01b9, B:81:0x01c0, B:82:0x01c1, B:83:0x01c8, B:84:0x01c9, B:85:0x01e0, B:86:0x01e1, B:91:0x020f, B:113:0x0288, B:114:0x028f, B:115:0x0290, B:116:0x0297, B:117:0x0298, B:118:0x029f, B:119:0x02a0, B:120:0x02b7), top: B:127:0x00f2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x02a0, please report this as an issue */
    @Override // com.snap.camerakit.internal.b53
    public final z20 a(b94 b94Var) throws Throwable {
        ks ksVarA;
        IOException iOException;
        boolean z;
        z20 z20VarA;
        int i;
        w43 w43Var;
        qj0 qj0Var;
        int i2;
        String str;
        qo1 qo1Var;
        qo5 qo5VarA;
        z20 z20Var;
        z20 z20Var2;
        z20 z20Var3;
        long j;
        long j2;
        ki5 ki5Var;
        hl4 hl4VarC;
        z20 z20Var4;
        w43 w43Var2;
        fn0 fn0Var;
        long jN;
        boolean z2;
        ki5 ki5Var2 = b94Var.d;
        vc0.d(ki5Var2);
        w43 w43Var3 = b94Var.e;
        sp3 sp3Var = w43Var3.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z3 = true;
        try {
            ki5Var2.e(w43Var3);
            if (!rj2.a(w43Var3.b) || sp3Var == null) {
                ki5Var2.a.a(ki5Var2, true, false, null);
                ksVarA = null;
            } else {
                if ("100-continue".equalsIgnoreCase(w43Var3.c.d("Expect"))) {
                    try {
                        ki5Var2.d.c();
                        ksVarA = ki5Var2.a(true);
                        try {
                            di5 di5Var = ki5Var2.b;
                            z82 z82Var = ki5Var2.a;
                            di5Var.getClass();
                            vc0.j(z82Var, "call");
                            z2 = false;
                        } catch (IOException e) {
                            e = e;
                            if (!(e instanceof xt1) || !ki5Var2.e) {
                                throw e;
                            }
                            boolean z4 = z3;
                            iOException = e;
                            z = z4;
                            if (ksVarA == null) {
                                try {
                                    ksVarA = ki5Var2.a(false);
                                    vc0.d(ksVarA);
                                    if (z) {
                                        di5 di5Var2 = ki5Var2.b;
                                        z82 z82Var2 = ki5Var2.a;
                                        di5Var2.getClass();
                                        vc0.j(z82Var2, "call");
                                        z = false;
                                    }
                                } catch (IOException e2) {
                                    if (iOException == null) {
                                        throw e2;
                                    }
                                    lo4.a(iOException, e2);
                                    throw iOException;
                                }
                            }
                            ksVarA.a = w43Var3;
                            ksVarA.e = ki5Var2.f.e;
                            ksVarA.g = jCurrentTimeMillis;
                            ksVarA.h = System.currentTimeMillis();
                            z20VarA = ksVarA.a();
                            i = z20VarA.d;
                            if (i != 100) {
                            }
                            ks ksVarA2 = ki5Var2.a(false);
                            vc0.d(ksVarA2);
                            if (z) {
                                di5 di5Var3 = ki5Var2.b;
                                z82 z82Var3 = ki5Var2.a;
                                di5Var3.getClass();
                                vc0.j(z82Var3, "call");
                            }
                            ksVarA2.a = w43Var3;
                            ksVarA2.e = ki5Var2.f.e;
                            ksVarA2.g = jCurrentTimeMillis;
                            ksVarA2.h = System.currentTimeMillis();
                            z20VarA = ksVarA2.a();
                            i = z20VarA.d;
                            di5 di5Var4 = ki5Var2.b;
                            z82 z82Var4 = ki5Var2.a;
                            di5Var4.getClass();
                            vc0.j(z82Var4, "call");
                            if (this.a) {
                                w43Var = z20VarA.a;
                                qj0Var = z20VarA.b;
                                i2 = z20VarA.d;
                                str = z20VarA.c;
                                qo1Var = z20VarA.e;
                                qo5VarA = z20VarA.f.a();
                                z20Var = z20VarA.h;
                                z20Var2 = z20VarA.i;
                                z20Var3 = z20VarA.j;
                                j = z20VarA.k;
                                j2 = z20VarA.l;
                                ki5Var = z20VarA.m;
                                hl4VarC = ki5Var2.c(z20VarA);
                                if (i2 < 0) {
                                    throw new IllegalStateException(("code < 0: " + i2).toString());
                                }
                                if (w43Var == null) {
                                    throw new IllegalStateException("request == null");
                                }
                                if (qj0Var == null) {
                                    throw new IllegalStateException("protocol == null");
                                }
                                if (str == null) {
                                    throw new IllegalStateException("message == null");
                                }
                                z20Var4 = new z20(w43Var, qj0Var, str, i2, qo1Var, qo5VarA.a(), hl4VarC, z20Var, z20Var2, z20Var3, j, j2, ki5Var);
                            } else {
                                w43Var = z20VarA.a;
                                qj0Var = z20VarA.b;
                                i2 = z20VarA.d;
                                str = z20VarA.c;
                                qo1Var = z20VarA.e;
                                qo5VarA = z20VarA.f.a();
                                z20Var = z20VarA.h;
                                z20Var2 = z20VarA.i;
                                z20Var3 = z20VarA.j;
                                j = z20VarA.k;
                                j2 = z20VarA.l;
                                ki5Var = z20VarA.m;
                                hl4VarC = ki5Var2.c(z20VarA);
                                if (i2 < 0) {
                                    throw new IllegalStateException(("code < 0: " + i2).toString());
                                }
                                if (w43Var == null) {
                                    throw new IllegalStateException("request == null");
                                }
                                if (qj0Var == null) {
                                    throw new IllegalStateException("protocol == null");
                                }
                                if (str == null) {
                                    throw new IllegalStateException("message == null");
                                }
                                z20Var4 = new z20(w43Var, qj0Var, str, i2, qo1Var, qo5VarA.a(), hl4VarC, z20Var, z20Var2, z20Var3, j, j2, ki5Var);
                            }
                            w43Var2 = z20Var4.a;
                            w43Var2.getClass();
                            if ("close".equalsIgnoreCase(w43Var2.c.d("Connection"))) {
                                ki5Var2.g();
                            } else {
                                ki5Var2.g();
                            }
                            if (i != 204) {
                                fn0Var = z20Var4.g;
                                if (fn0Var != null) {
                                    jN = fn0Var.n();
                                } else {
                                    jN = -1;
                                }
                                if (jN > 0) {
                                    StringBuilder sb = new StringBuilder("HTTP ");
                                    sb.append(i);
                                    sb.append(" had non-zero Content-Length: ");
                                    fn0 fn0Var2 = z20Var4.g;
                                    sb.append(fn0Var2 != null ? Long.valueOf(fn0Var2.n()) : null);
                                    throw new ProtocolException(sb.toString());
                                }
                            } else {
                                fn0Var = z20Var4.g;
                                if (fn0Var != null) {
                                    jN = fn0Var.n();
                                } else {
                                    jN = -1;
                                }
                                if (jN > 0) {
                                    StringBuilder sb2 = new StringBuilder("HTTP ");
                                    sb2.append(i);
                                    sb2.append(" had non-zero Content-Length: ");
                                    fn0 fn0Var3 = z20Var4.g;
                                    sb2.append(fn0Var3 != null ? Long.valueOf(fn0Var3.n()) : null);
                                    throw new ProtocolException(sb2.toString());
                                }
                            }
                            return z20Var4;
                        }
                    } catch (IOException e3) {
                        di5 di5Var5 = ki5Var2.b;
                        z82 z82Var5 = ki5Var2.a;
                        di5Var5.getClass();
                        vc0.j(z82Var5, "call");
                        ki5Var2.f(e3);
                        throw e3;
                    }
                } else {
                    z2 = true;
                    ksVarA = null;
                }
                try {
                    if (ksVarA == null) {
                        sp3 sp3Var2 = w43Var3.d;
                        vc0.d(sp3Var2);
                        long j3 = sp3Var2.a;
                        di5 di5Var6 = ki5Var2.b;
                        z82 z82Var6 = ki5Var2.a;
                        di5Var6.getClass();
                        vc0.j(z82Var6, "call");
                        lk0 lk0Var = new lk0(new ky4(ki5Var2, ki5Var2.d.e(w43Var3, j3), j3));
                        byte[] bArr = sp3Var.b;
                        int i3 = sp3Var.c;
                        int i4 = sp3Var.a;
                        if (lk0Var.c) {
                            throw new IllegalStateException("closed");
                        }
                        lk0Var.b.W(bArr, i3, i4);
                        lk0Var.n();
                        lk0Var.close();
                    } else {
                        ki5Var2.a.a(ki5Var2, true, false, null);
                        if (ki5Var2.f.g == null) {
                            gd3 gd3VarD = ki5Var2.d.d();
                            synchronized (gd3VarD) {
                                gd3VarD.j = true;
                            }
                        }
                    }
                    z3 = z2;
                } catch (IOException e4) {
                    e = e4;
                    z3 = z2;
                    if (!(e instanceof xt1)) {
                        throw e;
                    }
                    throw e;
                }
            }
            try {
                ki5Var2.d.a();
                z = z3;
                iOException = null;
            } catch (IOException e5) {
                di5 di5Var7 = ki5Var2.b;
                z82 z82Var7 = ki5Var2.a;
                di5Var7.getClass();
                vc0.j(z82Var7, "call");
                ki5Var2.f(e5);
                throw e5;
            }
        } catch (IOException e6) {
            e = e6;
            ksVarA = null;
            if (!(e instanceof xt1)) {
                throw e;
            }
            throw e;
        }
        if (ksVarA == null) {
            ksVarA = ki5Var2.a(false);
            vc0.d(ksVarA);
            if (z) {
                di5 di5Var8 = ki5Var2.b;
                z82 z82Var8 = ki5Var2.a;
                di5Var8.getClass();
                vc0.j(z82Var8, "call");
                z = false;
            }
        }
        ksVarA.a = w43Var3;
        ksVarA.e = ki5Var2.f.e;
        ksVarA.g = jCurrentTimeMillis;
        ksVarA.h = System.currentTimeMillis();
        z20VarA = ksVarA.a();
        i = z20VarA.d;
        if (i != 100 || (102 <= i && i < 200)) {
            ks ksVarA3 = ki5Var2.a(false);
            vc0.d(ksVarA3);
            if (z) {
                di5 di5Var9 = ki5Var2.b;
                z82 z82Var9 = ki5Var2.a;
                di5Var9.getClass();
                vc0.j(z82Var9, "call");
            }
            ksVarA3.a = w43Var3;
            ksVarA3.e = ki5Var2.f.e;
            ksVarA3.g = jCurrentTimeMillis;
            ksVarA3.h = System.currentTimeMillis();
            z20VarA = ksVarA3.a();
            i = z20VarA.d;
        }
        di5 di5Var10 = ki5Var2.b;
        z82 z82Var10 = ki5Var2.a;
        di5Var10.getClass();
        vc0.j(z82Var10, "call");
        if (this.a || i != 101) {
            w43Var = z20VarA.a;
            qj0Var = z20VarA.b;
            i2 = z20VarA.d;
            str = z20VarA.c;
            qo1Var = z20VarA.e;
            qo5VarA = z20VarA.f.a();
            z20Var = z20VarA.h;
            z20Var2 = z20VarA.i;
            z20Var3 = z20VarA.j;
            j = z20VarA.k;
            j2 = z20VarA.l;
            ki5Var = z20VarA.m;
            hl4VarC = ki5Var2.c(z20VarA);
            if (i2 < 0) {
                throw new IllegalStateException(("code < 0: " + i2).toString());
            }
            if (w43Var == null) {
                throw new IllegalStateException("request == null");
            }
            if (qj0Var == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (str == null) {
                throw new IllegalStateException("message == null");
            }
            z20Var4 = new z20(w43Var, qj0Var, str, i2, qo1Var, qo5VarA.a(), hl4VarC, z20Var, z20Var2, z20Var3, j, j2, ki5Var);
        } else {
            w43 w43Var4 = z20VarA.a;
            qj0 qj0Var2 = z20VarA.b;
            int i5 = z20VarA.d;
            String str2 = z20VarA.c;
            qo1 qo1Var2 = z20VarA.e;
            qo5 qo5VarA2 = z20VarA.f.a();
            z20 z20Var5 = z20VarA.h;
            z20 z20Var6 = z20VarA.i;
            z20 z20Var7 = z20VarA.j;
            long j4 = z20VarA.k;
            long j5 = z20VarA.l;
            ki5 ki5Var3 = z20VarA.m;
            xc0 xc0Var = bf3.c;
            if (i5 < 0) {
                throw new IllegalStateException(("code < 0: " + i5).toString());
            }
            if (w43Var4 == null) {
                throw new IllegalStateException("request == null");
            }
            if (qj0Var2 == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (str2 == null) {
                throw new IllegalStateException("message == null");
            }
            z20Var4 = new z20(w43Var4, qj0Var2, str2, i5, qo1Var2, qo5VarA2.a(), xc0Var, z20Var5, z20Var6, z20Var7, j4, j5, ki5Var3);
        }
        w43Var2 = z20Var4.a;
        w43Var2.getClass();
        if ("close".equalsIgnoreCase(w43Var2.c.d("Connection")) || "close".equalsIgnoreCase(z20.a(z20Var4, "Connection"))) {
            ki5Var2.g();
        }
        if (i != 204 || i == 205) {
            fn0Var = z20Var4.g;
            if (fn0Var != null) {
                jN = fn0Var.n();
            } else {
                jN = -1;
            }
            if (jN > 0) {
                StringBuilder sb3 = new StringBuilder("HTTP ");
                sb3.append(i);
                sb3.append(" had non-zero Content-Length: ");
                fn0 fn0Var4 = z20Var4.g;
                sb3.append(fn0Var4 != null ? Long.valueOf(fn0Var4.n()) : null);
                throw new ProtocolException(sb3.toString());
            }
        }
        return z20Var4;
    }
}
