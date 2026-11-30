package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yo5 implements zi2 {
    public final /* synthetic */ n5 a;
    public final /* synthetic */ w43 b;

    public yo5(n5 n5Var, w43 w43Var) {
        this.a = n5Var;
        this.b = w43Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x017f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0127 A[PHI: r11 r13 r15
  0x0127: PHI (r11v6 java.lang.Integer) = (r11v3 java.lang.Integer), (r11v7 java.lang.Integer) binds: [B:54:0x0124, B:36:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r13v7 java.lang.Integer) = (r13v4 java.lang.Integer), (r13v3 java.lang.Integer) binds: [B:54:0x0124, B:36:0x00f6] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r15v17 boolean) = (r15v9 boolean), (r15v18 boolean) binds: [B:54:0x0124, B:36:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    @Override // com.snap.camerakit.internal.zi2
    public final void a(z82 z82Var, z20 z20Var) {
        n5 n5Var;
        Consumer consumer;
        String strSubstring;
        vc0.j(z82Var, "call");
        ki5 ki5Var = z20Var.m;
        try {
            this.a.c(z20Var, ki5Var);
            f33 f33VarB = ki5Var.b();
            ff ffVar = z20Var.f;
            char c = 2;
            int length = ffVar.a.length / 2;
            int i = 0;
            boolean z = false;
            Integer num = null;
            boolean z2 = false;
            Integer num2 = null;
            boolean z3 = false;
            boolean z4 = false;
            while (i < length) {
                if (rn.q(ffVar.a[i * 2], "Sec-WebSocket-Extensions")) {
                    String strE = ffVar.e(i);
                    int i2 = 0;
                    while (i2 < strE.length()) {
                        byte[] bArr = bf3.a;
                        int i3 = 1;
                        int iD = bf3.d(strE, ',', i2, strE.length());
                        int iD2 = bf3.d(strE, ';', i2, iD);
                        int iE = bf3.e(strE, i2, iD2);
                        String strSubstring2 = strE.substring(iE, bf3.u(strE, iE, iD2));
                        vc0.i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        i2 = iD2 + 1;
                        if (strSubstring2.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            while (i2 < iD) {
                                int iD3 = bf3.d(strE, ';', i2, iD);
                                int iD4 = bf3.d(strE, '=', i2, iD3);
                                int iE2 = bf3.e(strE, i2, iD4);
                                String strSubstring3 = strE.substring(iE2, bf3.u(strE, iE2, iD4));
                                vc0.i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                if (iD4 < iD3) {
                                    int iE3 = bf3.e(strE, iD4 + 1, iD3);
                                    String strSubstring4 = strE.substring(iE3, bf3.u(strE, iE3, iD3));
                                    vc0.i(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                                    ffVar = ffVar;
                                    length = length;
                                    if (strSubstring4.length() >= 2 && rn.z(strSubstring4, "\"") && rn.u("\"", strSubstring4)) {
                                        strSubstring = strSubstring4.substring(i3, strSubstring4.length() - 1);
                                        vc0.i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    } else {
                                        strSubstring = strSubstring4;
                                    }
                                } else {
                                    ffVar = ffVar;
                                    length = length;
                                    strSubstring = null;
                                }
                                i2 = iD3 + 1;
                                if (strSubstring3.equalsIgnoreCase("client_max_window_bits")) {
                                    if (num != null) {
                                        z4 = true;
                                    }
                                    Integer numS = strSubstring != null ? rn.s(strSubstring) : null;
                                    num = numS;
                                    if (numS == null) {
                                        z4 = true;
                                    }
                                } else if (strSubstring3.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (strSubstring != null) {
                                        z4 = true;
                                    }
                                    z2 = true;
                                } else {
                                    if (strSubstring3.equalsIgnoreCase("server_max_window_bits")) {
                                        if (num2 != null) {
                                            z4 = true;
                                        }
                                        Integer numS2 = strSubstring != null ? rn.s(strSubstring) : null;
                                        num2 = numS2;
                                        if (numS2 == null) {
                                        }
                                    } else if (strSubstring3.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (strSubstring != null) {
                                            z4 = true;
                                        }
                                        z3 = true;
                                    }
                                    z4 = true;
                                }
                                i3 = 1;
                            }
                            c = 2;
                            z = true;
                        } else {
                            c = 2;
                            z4 = true;
                        }
                    }
                }
                i++;
                c = c;
                ffVar = ffVar;
                length = length;
            }
            this.a.d = new jb6(z, num, z2, num2, z3, z4);
            if (z4 || num != null) {
                n5Var = this.a;
                synchronized (n5Var) {
                    n5Var.o.clear();
                    n5Var.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            } else if (num2 != null) {
                ev2 ev2Var = new ev2(8, 15);
                int iIntValue = num2.intValue();
                if (8 > iIntValue || iIntValue > ev2Var.b) {
                    n5Var = this.a;
                    synchronized (n5Var) {
                        n5Var.o.clear();
                        n5Var.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
            }
            try {
                this.a.f(bf3.g + " WebSocket " + this.b.a.e(), f33VarB);
                n5 n5Var2 = this.a;
                ew2 ew2VarA = n5Var2.a.a(n5Var2);
                if (ew2VarA != null && (consumer = ew2VarA.d) != null) {
                    consumer.accept(new fi(ew2VarA.b, 0, "WebSocket Open", bi.a, x84.a, "application/json"));
                }
                this.a.a();
            } catch (Exception e) {
                this.a.e(e, null);
            }
        } catch (IOException e2) {
            this.a.e(e2, z20Var);
            bf3.o(z20Var);
            if (ki5Var != null) {
                ki5Var.d(true, true, null);
            }
        }
    }

    @Override // com.snap.camerakit.internal.zi2
    public final void b(z82 z82Var, IOException iOException) {
        vc0.j(z82Var, "call");
        this.a.e(iOException, null);
    }
}
