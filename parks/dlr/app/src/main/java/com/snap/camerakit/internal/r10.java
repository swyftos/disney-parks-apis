package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class r10 {
    public final t70 a = new t70(10);

    /* JADX WARN: Code duplicated, block: B:36:0x0123  */
    /* JADX WARN: Code duplicated, block: B:42:0x013f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145  */
    /* JADX WARN: Code duplicated, block: B:45:0x0147  */
    /* JADX WARN: Code duplicated, block: B:48:0x014f  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0181  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189  */
    /* JADX WARN: Code duplicated, block: B:77:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0182 A[SYNTHETIC] */
    public final jt3 a(fj5 fj5Var, w96 w96Var) {
        boolean z;
        q6 q6Var;
        int i;
        int iU;
        boolean z2;
        cs2 cs2VarD;
        int i2 = 0;
        jt3 jt3Var = null;
        while (true) {
            try {
                ((h23) fj5Var).g(this.a.a, 0, 10, false);
                this.a.l(0);
                if (this.a.r() != 4801587) {
                    break;
                }
                t70 t70Var = this.a;
                t70Var.l(t70Var.b + 3);
                t70 t70Var2 = this.a;
                int iP = t70Var2.p() | (t70Var2.p() << 21) | (t70Var2.p() << 14) | (t70Var2.p() << 7);
                int i3 = iP + 10;
                if (jt3Var == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(this.a.a, 0, bArr, 0, 10);
                    ((h23) fj5Var).g(bArr, 10, iP, false);
                    qg qgVar = new qg(w96Var);
                    ArrayList arrayList = new ArrayList();
                    t70 t70Var3 = new t70(bArr, i3);
                    if (i3 - t70Var3.b < 10) {
                        LogInstrumentation.w("Id3Decoder", "Data too short to be an ID3 tag");
                    } else {
                        int iR = t70Var3.r();
                        if (iR != 4801587) {
                            LogInstrumentation.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iR))));
                        } else {
                            int iP2 = t70Var3.p();
                            t70Var3.l(t70Var3.b + 1);
                            int iP3 = t70Var3.p();
                            int iP4 = (t70Var3.p() << 21) | (t70Var3.p() << 14) | (t70Var3.p() << 7) | t70Var3.p();
                            if (iP2 != 2) {
                                if (iP2 == 3) {
                                    if ((iP3 & 64) != 0) {
                                        int iA = t70Var3.a();
                                        t70Var3.l(t70Var3.b + iA);
                                        iP4 -= iA + 4;
                                    }
                                } else if (iP2 == 4) {
                                    if ((iP3 & 64) != 0) {
                                        int iP5 = (t70Var3.p() << 21) | (t70Var3.p() << 14) | (t70Var3.p() << 7) | t70Var3.p();
                                        t70Var3.l(t70Var3.b + (iP5 - 4));
                                        iP4 -= iP5;
                                    }
                                    if ((iP3 & 16) != 0) {
                                        iP4 -= 10;
                                    }
                                } else {
                                    LogInstrumentation.w("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iP2);
                                }
                                int i4 = iP4;
                                if (iP2 < 4) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                q6Var = new q6(iP2, i4, z);
                            } else if ((iP3 & 64) != 0) {
                                LogInstrumentation.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                            } else {
                                int i5 = iP4;
                                if (iP2 < 4 || (iP3 & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) == 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                q6Var = new q6(iP2, i5, z);
                            }
                            if (q6Var == null) {
                                jt3Var = null;
                            } else {
                                int i6 = t70Var3.b;
                                if (q6Var.a == 2) {
                                    i = 6;
                                } else {
                                    i = 10;
                                }
                                iU = q6Var.c;
                                if (q6Var.b) {
                                    iU = qg.u(iU, t70Var3);
                                }
                                t70Var3.j(i6 + iU);
                                if (qg.k(t70Var3, q6Var.a, i, false)) {
                                    z2 = false;
                                } else if (q6Var.a == 4 || !qg.k(t70Var3, 4, i, true)) {
                                    LogInstrumentation.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + q6Var.a);
                                    jt3Var = null;
                                } else {
                                    z2 = true;
                                }
                                while (t70Var3.c - t70Var3.b >= i) {
                                    cs2VarD = qg.d(q6Var.a, t70Var3, z2, i, qgVar.a);
                                    if (cs2VarD != null) {
                                        arrayList.add(cs2VarD);
                                    }
                                }
                                jt3Var = new jt3(arrayList);
                            }
                        }
                    }
                    q6Var = null;
                    if (q6Var == null) {
                        jt3Var = null;
                    } else {
                        int i7 = t70Var3.b;
                        if (q6Var.a == 2) {
                            i = 6;
                        } else {
                            i = 10;
                        }
                        iU = q6Var.c;
                        if (q6Var.b) {
                            iU = qg.u(iU, t70Var3);
                        }
                        t70Var3.j(i7 + iU);
                        if (qg.k(t70Var3, q6Var.a, i, false)) {
                            if (q6Var.a == 4) {
                            }
                            LogInstrumentation.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + q6Var.a);
                            jt3Var = null;
                        } else {
                            z2 = false;
                        }
                        while (t70Var3.c - t70Var3.b >= i) {
                            cs2VarD = qg.d(q6Var.a, t70Var3, z2, i, qgVar.a);
                            if (cs2VarD != null) {
                                arrayList.add(cs2VarD);
                            }
                        }
                        jt3Var = new jt3(arrayList);
                    }
                } else {
                    ((h23) fj5Var).f(iP, false);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        h23 h23Var = (h23) fj5Var;
        h23Var.f = 0;
        h23Var.f(i2, false);
        return jt3Var;
    }
}
