package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.bundle.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l86 implements cs1 {
    public final String a;
    public final a7 b;
    public final ur0 c;
    public final cs1 d;
    public final Locale e;
    public final hc f;
    public final hc g;
    public final hc h;
    public final hc i;

    public l86(String str, a7 a7Var, ur0 ur0Var, cs1 cs1Var, xp2 xp2Var, hc hcVar, hc hcVar2) {
        tf2 tf2Var = tf2.b;
        Locale locale = Locale.getDefault();
        vc0.i(locale, "getDefault()");
        vc0.j(ur0Var, "appVendorUuid");
        this.a = str;
        this.b = a7Var;
        this.c = ur0Var;
        this.d = cs1Var;
        this.e = locale;
        this.f = tf2Var;
        this.g = xp2Var;
        this.h = hcVar;
        this.i = hcVar2;
    }

    @Override // com.snap.camerakit.internal.cs1
    public final void a(Object obj) {
        j51 j51Var;
        e6 e6Var;
        zv1 zv1Var;
        rt2 rt2Var;
        aw4 aw4Var;
        c5 c5Var = (c5) obj;
        co0 co0VarZ = fy0.z();
        String string = this.e.toString();
        co0VarZ.c();
        fy0.v((fy0) co0VarZ.b, string);
        ds1 ds1Var = ds1.CAMERA_KIT;
        co0VarZ.c();
        fy0.t((fy0) co0VarZ.b, ds1Var);
        this.b.a.getClass();
        String strW = rn.w("+", rn.x(rn.w("-", rn.x(BuildConfig.VERSION_NAME, "-")), "+"));
        co0VarZ.c();
        fy0.u((fy0) co0VarZ.b, strW);
        long timestamp = c5Var.getTimestamp();
        co0VarZ.c();
        fy0.s((fy0) co0VarZ.b, timestamp);
        pp1 pp1VarH = nz1.H();
        pp1VarH.c();
        nz1.u((nz1) pp1VarH.b, (fy0) co0VarZ.a());
        long jIntValue = ((Number) this.f.a()).intValue();
        pp1VarH.c();
        nz1.t((nz1) pp1VarH.b, jIntValue);
        this.b.a.getClass();
        pp1VarH.c();
        nz1.s((nz1) pp1VarH.b);
        yf1 yf1Var = yf1.CAMERA_KIT_VARIANT_PARTNER;
        pp1VarH.c();
        nz1.w((nz1) pp1VarH.b, yf1Var);
        u55 u55Var = u55.CAMERA_KIT_FLAVOR_RELEASE;
        pp1VarH.c();
        nz1.x((nz1) pp1VarH.b, u55Var);
        this.b.a.getClass();
        String strValueOf = String.valueOf(321L);
        pp1VarH.c();
        nz1.D((nz1) pp1VarH.b, strValueOf);
        String str = this.b.c;
        pp1VarH.c();
        nz1.y((nz1) pp1VarH.b, str);
        String str2 = this.b.b.b;
        pp1VarH.c();
        nz1.z((nz1) pp1VarH.b, str2);
        int i = cf.a[((ny0) this.h.a()).ordinal()];
        if (i == 1) {
            j51Var = j51.CAMERA_KIT_CONNECTIVITY_TYPE_MOBILE;
        } else if (i == 2) {
            j51Var = j51.CAMERA_KIT_CONNECTIVITY_TYPE_WIFI;
        } else if (i == 3) {
            j51Var = j51.CAMERA_KIT_CONNECTIVITY_TYPE_UNREACHABLE;
        } else {
            if (i != 4) {
                throw new vh3();
            }
            j51Var = j51.CAMERA_KIT_CONNECTIVITY_TYPE_UNKNOWN;
        }
        pp1VarH.c();
        nz1.v((nz1) pp1VarH.b, j51Var);
        String str3 = this.a;
        pp1VarH.c();
        nz1.A((nz1) pp1VarH.b, str3);
        String str4 = (String) this.c.e();
        if (str4 != null) {
            pp1VarH.c();
            nz1.B((nz1) pp1VarH.b, str4);
        }
        String str5 = (String) this.i.a();
        if (str5 != null) {
            pp1VarH.c();
            nz1.C((nz1) pp1VarH.b, str5);
        }
        m34 m34VarZ = pf4.z();
        m34VarZ.c();
        pf4.t((pf4) m34VarZ.b);
        String str6 = this.b.d;
        m34VarZ.c();
        pf4.w((pf4) m34VarZ.b, str6);
        long jLongValue = ((Number) this.g.a()).longValue();
        m34VarZ.c();
        pf4.u((pf4) m34VarZ.b, jLongValue);
        mt5 mt5VarI = n36.I();
        if (c5Var instanceof zj0) {
            pj2 pj2VarC = yt2.C();
            pj2VarC.c();
            yt2.s((yt2) pj2VarC.b, (nz1) pp1VarH.a());
            zj0 zj0Var = (zj0) c5Var;
            String str7 = zj0Var.b;
            if (str7 != null) {
                pj2VarC.c();
                yt2.u((yt2) pj2VarC.b, str7);
            }
            String str8 = zj0Var.c;
            if (str8 != null) {
                pj2VarC.c();
                yt2.t((yt2) pj2VarC.b, str8);
            }
            String str9 = zj0Var.a;
            pj2VarC.c();
            yt2.v((yt2) pj2VarC.b, str9);
            mt5VarI.c();
            n36.S((n36) mt5VarI.b, (yt2) pj2VarC.a());
        } else if (c5Var instanceof rn3) {
            yf5 yf5VarA = vp5.A();
            yf5VarA.c();
            vp5.s((vp5) yf5VarA.b, (nz1) pp1VarH.a());
            rn3 rn3Var = (rn3) c5Var;
            String strA = np.a(rn3Var.a);
            yf5VarA.c();
            vp5.t((vp5) yf5VarA.b, strA);
            String strA2 = np.a(rn3Var.b);
            yf5VarA.c();
            vp5.u((vp5) yf5VarA.b, strA2);
            mt5VarI.c();
            n36.X((n36) mt5VarI.b, (vp5) yf5VarA.a());
        } else if (c5Var instanceof n82) {
            rf1 rf1VarE = up1.E();
            rf1VarE.c();
            up1.u((up1) rf1VarE.b, (nz1) pp1VarH.a());
            n82 n82Var = (n82) c5Var;
            String str10 = n82Var.a;
            rf1VarE.c();
            up1.v((up1) rf1VarE.b, str10);
            double d = n82Var.b;
            rf1VarE.c();
            up1.s((up1) rf1VarE.b, d);
            long j = n82Var.c;
            rf1VarE.c();
            up1.t((up1) rf1VarE.b, j);
            boolean z = n82Var.d;
            rf1VarE.c();
            up1.w((up1) rf1VarE.b, z);
            mt5VarI.c();
            n36.Q((n36) mt5VarI.b, (up1) rf1VarE.a());
        } else if (c5Var instanceof li2) {
            hl0 hl0VarY = aw0.y();
            hl0VarY.c();
            aw0.s((aw0) hl0VarY.b, (nz1) pp1VarH.a());
            String str11 = ((li2) c5Var).a;
            hl0VarY.c();
            aw0.t((aw0) hl0VarY.b, str11);
            mt5VarI.c();
            n36.N((n36) mt5VarI.b, (aw0) hl0VarY.a());
        } else if (c5Var instanceof no1) {
            iv0 iv0VarE = c51.E();
            iv0VarE.c();
            c51.u((c51) iv0VarE.b, (nz1) pp1VarH.a());
            no1 no1Var = (no1) c5Var;
            String str12 = no1Var.a;
            iv0VarE.c();
            c51.v((c51) iv0VarE.b, str12);
            double d2 = no1Var.b;
            iv0VarE.c();
            c51.s((c51) iv0VarE.b, d2);
            long j2 = no1Var.c;
            iv0VarE.c();
            c51.t((c51) iv0VarE.b, j2);
            boolean z2 = no1Var.d;
            iv0VarE.c();
            c51.w((c51) iv0VarE.b, z2);
            mt5VarI.c();
            n36.P((n36) mt5VarI.b, (c51) iv0VarE.a());
        } else if (c5Var instanceof ly1) {
            ip1 ip1VarY = gz1.y();
            ip1VarY.c();
            gz1.s((gz1) ip1VarY.b, (nz1) pp1VarH.a());
            String str13 = ((ly1) c5Var).a;
            ip1VarY.c();
            gz1.t((gz1) ip1VarY.b, str13);
            mt5VarI.c();
            n36.R((n36) mt5VarI.b, (gz1) ip1VarY.a());
        } else if (c5Var instanceof uc3) {
            hz3 hz3VarQ = y94.Q();
            hz3VarQ.c();
            y94.t((y94) hz3VarQ.b, (nz1) pp1VarH.a());
            uc3 uc3Var = (uc3) c5Var;
            String str14 = uc3Var.a;
            hz3VarQ.c();
            y94.x((y94) hz3VarQ.b, str14);
            String str15 = uc3Var.b;
            hz3VarQ.c();
            y94.u((y94) hz3VarQ.b, str15);
            double d3 = uc3Var.c;
            hz3VarQ.c();
            y94.B((y94) hz3VarQ.b, d3);
            double d4 = uc3Var.d;
            hz3VarQ.c();
            y94.C((y94) hz3VarQ.b, d4);
            double d5 = uc3Var.e;
            hz3VarQ.c();
            y94.A((y94) hz3VarQ.b, d5);
            double d6 = uc3Var.f;
            hz3VarQ.c();
            y94.s((y94) hz3VarQ.b, d6);
            double d7 = uc3Var.g;
            hz3VarQ.c();
            y94.w((y94) hz3VarQ.b, d7);
            double d8 = uc3Var.h;
            hz3VarQ.c();
            y94.z((y94) hz3VarQ.b, d8);
            boolean z3 = uc3Var.i;
            hz3VarQ.c();
            y94.v((y94) hz3VarQ.b, z3);
            boolean z4 = uc3Var.j;
            hz3VarQ.c();
            y94.y((y94) hz3VarQ.b, z4);
            mt5VarI.c();
            n36.U((n36) mt5VarI.b, (y94) hz3VarQ.a());
        } else if (c5Var instanceof t23) {
            d43 d43VarC = fe3.C();
            d43VarC.c();
            fe3.t((fe3) d43VarC.b, (nz1) pp1VarH.a());
            t23 t23Var = (t23) c5Var;
            String str16 = t23Var.a;
            d43VarC.c();
            fe3.u((fe3) d43VarC.b, str16);
            String str17 = t23Var.b;
            d43VarC.c();
            fe3.v((fe3) d43VarC.b, str17);
            double d9 = t23Var.c;
            d43VarC.c();
            fe3.s((fe3) d43VarC.b, d9);
            mt5VarI.c();
            n36.T((n36) mt5VarI.b, (fe3) d43VarC.a());
        } else if (c5Var instanceof su4) {
            pl0 pl0VarE = hw0.E();
            pl0VarE.c();
            hw0.t((hw0) pl0VarE.b, (nz1) pp1VarH.a());
            su4 su4Var = (su4) c5Var;
            int i2 = sy5.a[su4Var.a.ordinal()];
            if (i2 == 1) {
                rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_FRONT;
            } else if (i2 == 2) {
                rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_BACK;
            } else {
                if (i2 != 3) {
                    throw new vh3();
                }
                rt2Var = rt2.CAMERA_KIT_CAMERA_TYPE_UNKNOWN;
            }
            pl0VarE.c();
            hw0.u((hw0) pl0VarE.b, rt2Var);
            int i3 = sy5.b[su4Var.c.ordinal()];
            if (i3 == 1) {
                aw4Var = aw4.CAMERA_KIT_MEDIA_TYPE_IMAGE;
            } else if (i3 == 2) {
                aw4Var = aw4.CAMERA_KIT_MEDIA_TYPE_VIDEO;
            } else {
                if (i3 != 3) {
                    throw new vh3();
                }
                aw4Var = aw4.CAMERA_KIT_MEDIA_TYPE_UNKNOWN;
            }
            pl0VarE.c();
            hw0.v((hw0) pl0VarE.b, aw4Var);
            double d10 = su4Var.b;
            pl0VarE.c();
            hw0.s((hw0) pl0VarE.b, d10);
            String strA3 = np.a(su4Var.d);
            pl0VarE.c();
            hw0.w((hw0) pl0VarE.b, strA3);
            mt5VarI.c();
            n36.O((n36) mt5VarI.b, (hw0) pl0VarE.a());
        } else if (c5Var instanceof ws2) {
            t96 t96VarX = l6.x();
            t96VarX.c();
            l6.z((l6) t96VarX.b, (nz1) pp1VarH.a());
            ws2 ws2Var = (ws2) c5Var;
            String str18 = ws2Var.a;
            t96VarX.c();
            l6.A((l6) t96VarX.b, str18);
            boolean z5 = ws2Var.b;
            t96VarX.c();
            l6.B((l6) t96VarX.b, z5);
            double d11 = ws2Var.c;
            t96VarX.c();
            l6.c0((l6) t96VarX.b, d11);
            double d12 = ws2Var.e;
            t96VarX.c();
            l6.y((l6) t96VarX.b, d12);
            double d13 = ws2Var.g;
            t96VarX.c();
            l6.C((l6) t96VarX.b, d13);
            double d14 = ws2Var.h;
            t96VarX.c();
            l6.D((l6) t96VarX.b, d14);
            double d15 = ws2Var.i;
            t96VarX.c();
            l6.E((l6) t96VarX.b, d15);
            double d16 = ws2Var.j;
            t96VarX.c();
            l6.F((l6) t96VarX.b, d16);
            double d17 = ws2Var.k;
            t96VarX.c();
            l6.G((l6) t96VarX.b, d17);
            double d18 = ws2Var.l;
            t96VarX.c();
            l6.H((l6) t96VarX.b, d18);
            double d19 = ws2Var.m;
            t96VarX.c();
            l6.I((l6) t96VarX.b, d19);
            double d20 = ws2Var.n;
            t96VarX.c();
            l6.Y((l6) t96VarX.b, d20);
            double d21 = ws2Var.o;
            t96VarX.c();
            l6.a0((l6) t96VarX.b, d21);
            double d22 = ws2Var.p;
            t96VarX.c();
            l6.K((l6) t96VarX.b, d22);
            double d23 = ws2Var.d;
            t96VarX.c();
            l6.M((l6) t96VarX.b, d23);
            double d24 = ws2Var.f;
            t96VarX.c();
            l6.O((l6) t96VarX.b, d24);
            double d25 = ws2Var.q;
            t96VarX.c();
            l6.Q((l6) t96VarX.b, d25);
            double d26 = ws2Var.r;
            t96VarX.c();
            l6.S((l6) t96VarX.b, d26);
            double d27 = ws2Var.s;
            t96VarX.c();
            l6.U((l6) t96VarX.b, d27);
            double d28 = ws2Var.t;
            t96VarX.c();
            l6.W((l6) t96VarX.b, d28);
            mt5VarI.c();
            n36.K((n36) mt5VarI.b, (l6) t96VarX.a());
        } else if (c5Var instanceof vx3) {
            cr crVarG = p10.G();
            crVarG.c();
            p10.u((p10) crVarG.b, (nz1) pp1VarH.a());
            vx3 vx3Var = (vx3) c5Var;
            long j3 = vx3Var.a;
            if (j3 <= 0 || j3 == 0) {
                zv1Var = zv1.NO_SESSION_BUCKET;
            } else if (j3 == 1) {
                zv1Var = zv1.ONE_SESSION;
            } else if (j3 == 2) {
                zv1Var = zv1.TWO_SESSION;
            } else if (j3 == 3) {
                zv1Var = zv1.THREE_SESSION;
            } else if (j3 == 4) {
                zv1Var = zv1.FOUR_SESSION;
            } else if (j3 == 5) {
                zv1Var = zv1.FIVE_SESSION;
            } else if (j3 == 6) {
                zv1Var = zv1.SIX_SESSION;
            } else if (j3 == 7) {
                zv1Var = zv1.SEVEN_SESSION;
            } else if (j3 == 8) {
                zv1Var = zv1.EIGHT_SESSION;
            } else {
                zv1Var = j3 == 9 ? zv1.NINE_SESSION : zv1.TEN_OR_MORE_SESSION;
            }
            crVarG.c();
            p10.t((p10) crVarG.b, zv1Var);
            boolean z6 = vx3Var.b;
            crVarG.c();
            p10.v((p10) crVarG.b, z6);
            long j4 = vx3Var.c;
            crVarG.c();
            p10.x((p10) crVarG.b, j4);
            long j5 = vx3Var.d;
            crVarG.c();
            p10.s((p10) crVarG.b, j5);
            long j6 = vx3Var.e;
            crVarG.c();
            p10.w((p10) crVarG.b, j6);
            mt5VarI.c();
            n36.M((n36) mt5VarI.b, (p10) crVarG.a());
        } else if (c5Var instanceof g41) {
            op5 op5VarA = uz5.A();
            op5VarA.c();
            uz5.t((uz5) op5VarA.b, (nz1) pp1VarH.a());
            g41 g41Var = (g41) c5Var;
            String str19 = g41Var.a;
            op5VarA.c();
            uz5.u((uz5) op5VarA.b, str19);
            int i4 = sy5.c[g41Var.b.ordinal()];
            if (i4 == 1) {
                e6Var = e6.CAMERA_KIT_LEGAL_PROMPT_MISSING;
            } else if (i4 == 2) {
                e6Var = e6.CAMERA_KIT_LEGAL_PROMPT_ACCEPTED;
            } else {
                if (i4 != 3) {
                    throw new vh3();
                }
                e6Var = e6.CAMERA_KIT_LEGAL_PROMPT_DISMISSED;
            }
            op5VarA.c();
            uz5.s((uz5) op5VarA.b, e6Var);
            mt5VarI.c();
            n36.Y((n36) mt5VarI.b, (uz5) op5VarA.a());
        } else if (c5Var instanceof gp) {
            jl4 jl4VarA = fv4.A();
            jl4VarA.c();
            fv4.s((fv4) jl4VarA.b, (nz1) pp1VarH.a());
            gp gpVar = (gp) c5Var;
            String str20 = gpVar.a;
            jl4VarA.c();
            fv4.t((fv4) jl4VarA.b, str20);
            String strA4 = np.a(gpVar.b);
            jl4VarA.c();
            fv4.u((fv4) jl4VarA.b, strA4);
            mt5VarI.c();
            n36.V((n36) mt5VarI.b, (fv4) jl4VarA.a());
        } else if (c5Var instanceof vz) {
            df5 df5VarE = ap5.E();
            df5VarE.c();
            ap5.s((ap5) df5VarE.b, (nz1) pp1VarH.a());
            vz vzVar = (vz) c5Var;
            String str21 = vzVar.a;
            df5VarE.c();
            ap5.v((ap5) df5VarE.b, str21);
            String strA5 = np.a(vzVar.b);
            df5VarE.c();
            ap5.w((ap5) df5VarE.b, strA5);
            String str22 = vzVar.c;
            df5VarE.c();
            ap5.t((ap5) df5VarE.b, str22);
            String str23 = vzVar.d;
            df5VarE.c();
            ap5.u((ap5) df5VarE.b, str23);
            mt5VarI.c();
            n36.W((n36) mt5VarI.b, (ap5) df5VarE.a());
        } else if (c5Var instanceof ba0) {
            y86 y86VarA = p5.A();
            y86VarA.c();
            p5.s((p5) y86VarA.b, (nz1) pp1VarH.a());
            ba0 ba0Var = (ba0) c5Var;
            String str24 = ba0Var.a;
            y86VarA.c();
            p5.t((p5) y86VarA.b, str24);
            String strA6 = np.a(ba0Var.b);
            y86VarA.c();
            p5.u((p5) y86VarA.b, strA6);
            mt5VarI.c();
            n36.J((n36) mt5VarI.b, (p5) y86VarA.a());
        } else {
            if (!(c5Var instanceof he1)) {
                throw new vh3();
            }
            uq uqVarI = d10.I();
            uqVarI.c();
            d10.t((d10) uqVarI.b, (nz1) pp1VarH.a());
            he1 he1Var = (he1) c5Var;
            String strA7 = np.a(he1Var.a);
            uqVarI.c();
            d10.x((d10) uqVarI.b, strA7);
            String str25 = he1Var.b;
            uqVarI.c();
            d10.y((d10) uqVarI.b, str25);
            String str26 = he1Var.c;
            uqVarI.c();
            d10.v((d10) uqVarI.b, str26);
            long j7 = he1Var.d;
            uqVarI.c();
            d10.s((d10) uqVarI.b, j7);
            long j8 = he1Var.e;
            uqVarI.c();
            d10.w((d10) uqVarI.b, j8);
            rt2 rt2Var2 = he1Var.f;
            uqVarI.c();
            d10.u((d10) uqVarI.b, rt2Var2);
            mt5VarI.c();
            n36.L((n36) mt5VarI.b, (d10) uqVarI.a());
        }
        m34VarZ.c();
        pf4.v((pf4) m34VarZ.b, (n36) mt5VarI.a());
        this.d.a(new no5(c5Var, (pf4) m34VarZ.a()));
    }
}
