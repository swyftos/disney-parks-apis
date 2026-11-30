package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v96 implements ey4 {
    public static final v96 a = new v96();

    public static tf1 b(sb0 sb0Var) {
        qp5 qp5Var;
        f10 f10Var;
        vc0.j(sb0Var, "value");
        r51 r51VarW = tf1.w();
        nk4 nk4VarA = ku4.a(sb0Var.getTimestamp());
        r51VarW.c();
        tf1.G((tf1) r51VarW.b, nk4VarA);
        if (sb0Var instanceof jz3) {
            zt2 zt2VarC = y33.C();
            jz3 jz3Var = (jz3) sb0Var;
            String str = jz3Var.a;
            zt2VarC.c();
            y33.s((y33) zt2VarC.b, str);
            String str2 = jz3Var.b;
            zt2VarC.c();
            y33.t((y33) zt2VarC.b, str2);
            String str3 = jz3Var.c;
            zt2VarC.c();
            y33.u((y33) zt2VarC.b, str3);
            String str4 = jz3Var.d;
            if (str4 != null) {
                zt2VarC.c();
                y33.v((y33) zt2VarC.b, str4);
            }
            y33 y33Var = (y33) zt2VarC.a();
            r51VarW.c();
            tf1.D((tf1) r51VarW.b, y33Var);
        } else if (sb0Var instanceof dr) {
            jl0 jl0VarG = cw0.G();
            dr drVar = (dr) sb0Var;
            String str5 = drVar.a;
            jl0VarG.c();
            cw0.s((cw0) jl0VarG.b, str5);
            String str6 = drVar.c;
            jl0VarG.c();
            cw0.u((cw0) jl0VarG.b, str6);
            String str7 = drVar.b;
            jl0VarG.c();
            cw0.t((cw0) jl0VarG.b, str7);
            String str8 = drVar.d;
            jl0VarG.c();
            cw0.v((cw0) jl0VarG.b, str8);
            String str9 = drVar.e;
            jl0VarG.c();
            cw0.w((cw0) jl0VarG.b, str9);
            String str10 = drVar.f;
            jl0VarG.c();
            cw0.x((cw0) jl0VarG.b, str10);
            cw0 cw0Var = (cw0) jl0VarG.a();
            r51VarW.c();
            tf1.A((tf1) r51VarW.b, cw0Var);
        } else if (sb0Var instanceof aa4) {
            ae3 ae3VarY = wo3.y();
            aa4 aa4Var = (aa4) sb0Var;
            String str11 = aa4Var.a;
            ae3VarY.c();
            wo3.t((wo3) ae3VarY.b, str11);
            int i = aa4Var.b;
            ae3VarY.c();
            wo3.s((wo3) ae3VarY.b, i);
            wo3 wo3Var = (wo3) ae3VarY.a();
            r51VarW.c();
            tf1.E((tf1) r51VarW.b, wo3Var);
        } else if (sb0Var instanceof cw4) {
            am4 am4VarE = vv4.E();
            cw4 cw4Var = (cw4) sb0Var;
            String str12 = cw4Var.a;
            am4VarE.c();
            vv4.v((vv4) am4VarE.b, str12);
            float f = cw4Var.b;
            am4VarE.c();
            vv4.s((vv4) am4VarE.b, f);
            wp1 wp1VarY = uz1.y();
            int i2 = cw4Var.c.a;
            wp1VarY.c();
            uz1.s((uz1) wp1VarY.b, i2);
            int i3 = cw4Var.c.b;
            wp1VarY.c();
            uz1.t((uz1) wp1VarY.b, i3);
            uz1 uz1Var = (uz1) wp1VarY.a();
            am4VarE.c();
            vv4.u((vv4) am4VarE.b, uz1Var);
            int i4 = cw4Var.d;
            am4VarE.c();
            vv4.t((vv4) am4VarE.b, i4);
            int i5 = cw4Var.e;
            am4VarE.c();
            vv4.w((vv4) am4VarE.b, i5);
            vv4 vv4Var = (vv4) am4VarE.a();
            r51VarW.c();
            tf1.H((tf1) r51VarW.b, vv4Var);
        } else if (sb0Var instanceof xp5) {
            o96 o96VarA = g6.A();
            xp5 xp5Var = (xp5) sb0Var;
            String str13 = xp5Var.a;
            o96VarA.c();
            g6.t((g6) o96VarA.b, str13);
            long j = xp5Var.b;
            o96VarA.c();
            g6.s((g6) o96VarA.b, j);
            long j2 = xp5Var.c;
            o96VarA.c();
            g6.u((g6) o96VarA.b, j2);
            g6 g6Var = (g6) o96VarA.a();
            r51VarW.c();
            tf1.y((tf1) r51VarW.b, g6Var);
        } else if (sb0Var instanceof q10) {
            x92 x92VarA = xj2.A();
            q10 q10Var = (q10) sb0Var;
            String str14 = q10Var.a;
            x92VarA.c();
            xj2.t((xj2) x92VarA.b, str14);
            long j3 = q10Var.b;
            x92VarA.c();
            xj2.s((xj2) x92VarA.b, j3);
            long j4 = q10Var.c;
            x92VarA.c();
            xj2.u((xj2) x92VarA.b, j4);
            xj2 xj2Var = (xj2) x92VarA.a();
            r51VarW.c();
            tf1.C((tf1) r51VarW.b, xj2Var);
        } else if (sb0Var instanceof hm4) {
            cz3 cz3VarC = t94.C();
            hm4 hm4Var = (hm4) sb0Var;
            String str15 = hm4Var.a;
            cz3VarC.c();
            t94.s((t94) cz3VarC.b, str15);
            String str16 = hm4Var.b;
            cz3VarC.c();
            t94.t((t94) cz3VarC.b, str16);
            String str17 = hm4Var.c;
            cz3VarC.c();
            t94.u((t94) cz3VarC.b, str17);
            String str18 = hm4Var.d;
            cz3VarC.c();
            t94.v((t94) cz3VarC.b, str18);
            t94 t94Var = (t94) cz3VarC.a();
            r51VarW.c();
            tf1.F((tf1) r51VarW.b, t94Var);
        } else if (sb0Var instanceof dp3) {
            oz1 oz1VarY = q92.y();
            dp3 dp3Var = (dp3) sb0Var;
            int i6 = dp3Var.a;
            oz1VarY.c();
            q92.s((q92) oz1VarY.b, i6);
            boolean z = dp3Var.b;
            oz1VarY.c();
            q92.t((q92) oz1VarY.b, z);
            q92 q92Var = (q92) oz1VarY.a();
            r51VarW.c();
            tf1.B((tf1) r51VarW.b, q92Var);
        } else if (sb0Var instanceof og) {
            ig igVarW = lb0.w();
            int i7 = d06.c[((og) sb0Var).a.ordinal()];
            if (i7 == 1) {
                f10Var = f10.UNSET;
            } else if (i7 == 2) {
                f10Var = f10.MOBILE;
            } else if (i7 == 3) {
                f10Var = f10.WIFI;
            } else {
                if (i7 != 4) {
                    throw new vh3();
                }
                f10Var = f10.UNREACHABLE;
            }
            igVarW.c();
            lb0.s((lb0) igVarW.b, f10Var);
            lb0 lb0Var = (lb0) igVarW.a();
            r51VarW.c();
            tf1.z((tf1) r51VarW.b, lb0Var);
        } else if (sb0Var instanceof ag5) {
            w55 w55VarA = wz5.A();
            ag5 ag5Var = (ag5) sb0Var;
            int i8 = d06.d[ag5Var.a.ordinal()];
            if (i8 == 1) {
                qp5Var = qp5.VERBOSE;
            } else if (i8 == 2) {
                qp5Var = qp5.DEBUG;
            } else if (i8 == 3) {
                qp5Var = qp5.INFO;
            } else if (i8 == 4) {
                qp5Var = qp5.WARN;
            } else {
                if (i8 != 5) {
                    throw new vh3();
                }
                qp5Var = qp5.ERROR;
            }
            w55VarA.c();
            wz5.s((wz5) w55VarA.b, qp5Var);
            String str19 = ag5Var.b;
            w55VarA.c();
            wz5.t((wz5) w55VarA.b, str19);
            String str20 = ag5Var.c;
            w55VarA.c();
            wz5.u((wz5) w55VarA.b, str20);
            wz5 wz5Var = (wz5) w55VarA.a();
            r51VarW.c();
            tf1.I((tf1) r51VarW.b, wz5Var);
        }
        return (tf1) r51VarW.a();
    }

    @Override // com.snap.camerakit.internal.ey4
    public final Object a(byte[] bArr) throws IOException {
        Object ag5Var;
        d65 d65Var;
        p6 p6Var;
        vc0.j(bArr, "byteArray");
        if (bArr.length == 0) {
            throw new IOException("Cannot parse diagnostics Record from an empty bytes array");
        }
        try {
            tf1 tf1VarX = tf1.x(bArr);
            nk4 nk4VarT = tf1VarX.T();
            vc0.i(nk4VarT, "recordedAt");
            long jW = (((long) nk4VarT.w()) / 1000000) + (nk4VarT.x() * 1000);
            if (tf1VarX.W()) {
                y33 y33VarL = tf1VarX.L();
                String strA = y33VarL.A();
                vc0.i(strA, "sessionId");
                String strB = y33VarL.B();
                vc0.i(strB, Constants.userAgentKey);
                String strX = y33VarL.x();
                vc0.i(strX, "apiToken");
                ag5Var = new jz3(strA, strB, strX, y33VarL.y(), jW);
            } else if (tf1VarX.u()) {
                cw0 cw0VarS = tf1VarX.S();
                String strF = cw0VarS.F();
                String strE = cw0VarS.E();
                String strB2 = cw0VarS.B();
                String strC = cw0VarS.C();
                String strD = cw0VarS.D();
                String strA2 = cw0VarS.A();
                vc0.i(strF, Constants.versionKey);
                vc0.i(strB2, "renderer");
                vc0.i(strE, "vendor");
                vc0.i(strC, "shaderVersion");
                vc0.i(strD, "shadingLanguageVersion");
                vc0.i(strA2, "extensions");
                ag5Var = new dr(strF, strB2, strE, strC, strD, strA2, jW);
            } else if (tf1VarX.X()) {
                wo3 wo3VarM = tf1VarX.M();
                String strX2 = wo3VarM.x();
                vc0.i(strX2, "tag");
                ag5Var = new aa4(strX2, wo3VarM.v(), jW);
            } else if (tf1VarX.Z()) {
                vv4 vv4VarO = tf1VarX.O();
                String strD2 = vv4VarO.D();
                vc0.i(strD2, "tag");
                ag5Var = new cw4(strD2, vv4VarO.C(), new vz2(vv4VarO.A().x(), vv4VarO.A().w()), vv4VarO.z(), vv4VarO.B(), jW);
            } else if (tf1VarX.s()) {
                g6 g6VarQ = tf1VarX.Q();
                String strY = g6VarQ.y();
                vc0.i(strY, "tag");
                ag5Var = new xp5(strY, g6VarQ.z(), g6VarQ.w(), jW);
            } else if (tf1VarX.v()) {
                xj2 xj2VarU = tf1VarX.U();
                String strY2 = xj2VarU.y();
                vc0.i(strY2, "tag");
                ag5Var = new q10(strY2, xj2VarU.z(), xj2VarU.w(), jW);
            } else if (tf1VarX.Y()) {
                t94 t94VarN = tf1VarX.N();
                String strB3 = t94VarN.B();
                vc0.i(strB3, "model");
                String strA3 = t94VarN.A();
                vc0.i(strA3, "manufacturer");
                String strY3 = t94VarN.y();
                vc0.i(strY3, "brand");
                String strX3 = t94VarN.x();
                vc0.i(strX3, "board");
                ag5Var = new hm4(strB3, strA3, strY3, strX3, jW);
            } else if (tf1VarX.V()) {
                q92 q92VarK = tf1VarX.K();
                ag5Var = new dp3(jW, q92VarK.x(), q92VarK.v());
            } else {
                int i = -1;
                if (tf1VarX.t()) {
                    lb0 lb0VarR = tf1VarX.R();
                    f10 f10VarU = lb0VarR.u();
                    if (f10VarU != null) {
                        i = d06.a[f10VarU.ordinal()];
                    }
                    if (i == 1 || i == 2) {
                        p6Var = p6.UNKNOWN;
                    } else if (i == 3) {
                        p6Var = p6.MOBILE;
                    } else if (i == 4) {
                        p6Var = p6.WIFI;
                    } else {
                        if (i != 5) {
                            throw new IllegalArgumentException("Unexpected [" + lb0VarR.u() + "] connectivity");
                        }
                        p6Var = p6.UNREACHABLE;
                    }
                    ag5Var = new og(p6Var, jW);
                } else if (tf1VarX.a0()) {
                    wz5 wz5VarP = tf1VarX.P();
                    qp5 qp5VarX = wz5VarP.x();
                    if (qp5VarX != null) {
                        i = d06.b[qp5VarX.ordinal()];
                    }
                    if (i == 1) {
                        d65Var = d65.VERBOSE;
                    } else if (i == 2) {
                        d65Var = d65.DEBUG;
                    } else if (i == 3) {
                        d65Var = d65.INFO;
                    } else if (i == 4) {
                        d65Var = d65.WARN;
                    } else {
                        if (i != 5) {
                            throw new IllegalArgumentException("Unexpected [" + wz5VarP.x() + "] log level");
                        }
                        d65Var = d65.ERROR;
                    }
                    d65 d65Var2 = d65Var;
                    String strZ = wz5VarP.z();
                    vc0.i(strZ, "tag");
                    String strY4 = wz5VarP.y();
                    vc0.i(strY4, "message");
                    ag5Var = new ag5(d65Var2, strZ, strY4, jW);
                } else {
                    ag5Var = null;
                }
            }
            if (ag5Var != null) {
                return ag5Var;
            }
            throw new IOException("Could not decode expected diagnostics Record from: " + tf1VarX);
        } catch (hr1 e) {
            throw new IOException("Failure while trying to parse diagnostics Record", e);
        } catch (IllegalStateException e2) {
            throw new IOException("Failure while trying to construct diagnostics Record from a parsed proto", e2);
        }
    }

    @Override // com.snap.camerakit.internal.ey4
    public final void a(Object obj, OutputStream outputStream) throws IOException {
        sb0 sb0Var = (sb0) obj;
        vc0.j(sb0Var, "value");
        vc0.j(outputStream, "outputStream");
        b(sb0Var).c(outputStream);
    }
}
