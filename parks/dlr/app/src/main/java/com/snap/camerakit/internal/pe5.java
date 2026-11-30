package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pe5 implements ey4 {
    public static final pe5 a = new pe5();

    @Override // com.snap.camerakit.internal.ey4
    public final Object a(byte[] bArr) throws IOException {
        c5 ba0Var;
        c5 he1Var;
        c5 vzVar;
        int i;
        nu0 nu0Var;
        long j;
        q84 q84Var;
        vk4 vk4Var;
        vc0.j(bArr, "byteArray");
        if (bArr.length == 0) {
            throw new IOException("Cannot parse BusinessMetric from an empty bytes array");
        }
        pf4 pf4VarS = pf4.s(bArr);
        n36 n36VarY = pf4VarS.y();
        if (n36VarY.x()) {
            yt2 yt2VarF0 = n36VarY.f0();
            String strB = yt2VarF0.B();
            String strA = yt2VarF0.A();
            String strZ = yt2VarF0.z();
            long jY = yt2VarF0.x().G().y();
            vc0.i(strB, "type");
            ba0Var = new zj0(jY, strB, strZ, strA);
        } else if (n36VarY.E()) {
            vp5 vp5VarM0 = n36VarY.m0();
            ba0Var = new rn3(vp5VarM0.y(), vp5VarM0.z(), vp5VarM0.w().G().y());
        } else {
            if (n36VarY.B()) {
                up1 up1VarJ0 = n36VarY.j0();
                String strC = up1VarJ0.C();
                vc0.i(strC, "lensId");
                he1Var = new n82(strC, up1VarJ0.B(), up1VarJ0.D(), up1VarJ0.y(), up1VarJ0.z().G().y());
            } else if (n36VarY.A()) {
                aw0 aw0VarI0 = n36VarY.i0();
                String strX = aw0VarI0.x();
                vc0.i(strX, "lensId");
                ba0Var = new li2(strX, aw0VarI0.v().G().y());
            } else {
                if (n36VarY.v()) {
                    c51 c51VarD0 = n36VarY.d0();
                    String strY = c51VarD0.y();
                    vc0.i(strY, "assetId");
                    vzVar = new no1(strY, c51VarD0.C(), c51VarD0.D(), c51VarD0.z(), c51VarD0.A().G().y());
                } else if (n36VarY.w()) {
                    gz1 gz1VarE0 = n36VarY.e0();
                    String strV = gz1VarE0.v();
                    vc0.i(strV, "assetId");
                    ba0Var = new ly1(strV, gz1VarE0.w().G().y());
                } else if (n36VarY.D()) {
                    y94 y94VarL0 = n36VarY.l0();
                    String strN = y94VarL0.N();
                    vc0.i(strN, "lensId");
                    he1Var = new uc3(strN, y94VarL0.M(), y94VarL0.K(), y94VarL0.L(), y94VarL0.F(), y94VarL0.P(), y94VarL0.O(), y94VarL0.E(), y94VarL0.I(), y94VarL0.J(), y94VarL0.G().G().y());
                } else if (n36VarY.C()) {
                    fe3 fe3VarK0 = n36VarY.k0();
                    String strA2 = fe3VarK0.A();
                    vc0.i(strA2, "lensId");
                    he1Var = new t23(strA2, fe3VarK0.z(), fe3VarK0.B(), fe3VarK0.x().G().y());
                } else {
                    if (n36VarY.H()) {
                        hw0 hw0VarP0 = n36VarY.p0();
                        rt2 rt2VarY = hw0VarP0.y();
                        int i2 = rt2VarY == null ? -1 : s45.a[rt2VarY.ordinal()];
                        if (i2 != 1) {
                            q84Var = i2 != 2 ? q84.UNKNOWN : q84.BACK;
                        } else {
                            q84Var = q84.FRONT;
                        }
                        q84 q84Var2 = q84Var;
                        aw4 aw4VarC = hw0VarP0.C();
                        i = aw4VarC != null ? s45.b[aw4VarC.ordinal()] : -1;
                        if (i != 1) {
                            vk4Var = i != 2 ? vk4.UNKNOWN : vk4.VIDEO;
                        } else {
                            vk4Var = vk4.IMAGE;
                        }
                        ba0Var = new su4(q84Var2, hw0VarP0.D(), vk4Var, hw0VarP0.B(), hw0VarP0.z().G().y());
                    } else if (n36VarY.F()) {
                        l6 l6VarN0 = n36VarY.n0();
                        String strF0 = l6VarN0.f0();
                        boolean zW = l6VarN0.w();
                        double dZ = l6VarN0.Z();
                        double dB0 = l6VarN0.b0();
                        double dU = l6VarN0.u();
                        double dR = l6VarN0.R();
                        double dJ0 = l6VarN0.j0();
                        double dP = l6VarN0.P();
                        double dT = l6VarN0.T();
                        double dK0 = l6VarN0.k0();
                        double dI0 = l6VarN0.i0();
                        double dG0 = l6VarN0.g0();
                        double dH0 = l6VarN0.h0();
                        double dV = l6VarN0.v();
                        double dS = l6VarN0.s();
                        double dT2 = l6VarN0.t();
                        double dD0 = l6VarN0.d0();
                        double dE0 = l6VarN0.e0();
                        double dV2 = l6VarN0.V();
                        double dX = l6VarN0.X();
                        long jY2 = l6VarN0.L().G().y();
                        vc0.i(strF0, "lensId");
                        he1Var = new ws2(strF0, zW, dZ, dS, dB0, dT2, dU, dR, dJ0, dP, dT, dK0, dI0, dG0, dH0, dV, dD0, dE0, dV2, dX, jY2);
                    } else if (n36VarY.G()) {
                        p10 p10VarO0 = n36VarY.o0();
                        zv1 zv1VarA = p10VarO0.A();
                        vc0.i(zv1VarA, "dailySessionBucket");
                        switch (cf.b[zv1VarA.ordinal()]) {
                            case 1:
                            case 2:
                                j = 0;
                                break;
                            case 3:
                                j = 1;
                                break;
                            case 4:
                                j = 2;
                                break;
                            case 5:
                                j = 3;
                                break;
                            case 6:
                                j = 4;
                                break;
                            case 7:
                                j = 5;
                                break;
                            case 8:
                                j = 6;
                                break;
                            case 9:
                                j = 7;
                                break;
                            case 10:
                                j = 8;
                                break;
                            case 11:
                                j = 9;
                                break;
                            case 12:
                                j = 10;
                                break;
                            default:
                                throw new vh3();
                        }
                        ba0Var = new vx3(j, p10VarO0.D(), (int) p10VarO0.B(), (int) p10VarO0.E(), (int) p10VarO0.F(), p10VarO0.z().G().y());
                    } else if (n36VarY.y()) {
                        uz5 uz5VarG0 = n36VarY.g0();
                        String strY2 = uz5VarG0.y();
                        vc0.i(strY2, "legalPromptId");
                        e6 e6VarZ = uz5VarG0.z();
                        i = e6VarZ != null ? s45.c[e6VarZ.ordinal()] : -1;
                        if (i != 1) {
                            nu0Var = i != 2 ? nu0.MISSING : nu0.DISMISSED;
                        } else {
                            nu0Var = nu0.ACCEPTED;
                        }
                        ba0Var = new g41(strY2, nu0Var, uz5VarG0.w().G().y());
                    } else if (n36VarY.s()) {
                        fv4 fv4VarA0 = n36VarY.a0();
                        String strZ2 = fv4VarA0.z();
                        vc0.i(strZ2, "name");
                        ba0Var = new gp(strZ2, fv4VarA0.y(), fv4VarA0.w().G().y());
                    } else if (n36VarY.t()) {
                        ap5 ap5VarB0 = n36VarY.b0();
                        String strB2 = ap5VarB0.B();
                        vc0.i(strB2, "name");
                        String strA3 = ap5VarB0.A();
                        String strC2 = ap5VarB0.C();
                        vc0.i(strC2, "propertyKey");
                        String strD = ap5VarB0.D();
                        vc0.i(strD, "propertyValue");
                        vzVar = new vz(strB2, strA3, strC2, strD, ap5VarB0.y().G().y());
                    } else if (n36VarY.u()) {
                        p5 p5VarC0 = n36VarY.c0();
                        String strZ3 = p5VarC0.z();
                        vc0.i(strZ3, "name");
                        ba0Var = new ba0(strZ3, p5VarC0.y(), p5VarC0.w().G().y());
                    } else if (n36VarY.z()) {
                        d10 d10VarH0 = n36VarY.h0();
                        String strG = d10VarH0.G();
                        vc0.i(strG, "lensId");
                        String strE = d10VarH0.E();
                        vc0.i(strE, "interactionName");
                        String strF = d10VarH0.F();
                        vc0.i(strF, "interactionValue");
                        int iH = (int) d10VarH0.H();
                        int iA = (int) d10VarH0.A();
                        rt2 rt2VarC = d10VarH0.C();
                        vc0.i(rt2VarC, "cameraType");
                        he1Var = new he1(strG, strE, strF, iH, iA, rt2VarC, d10VarH0.B().G().y());
                    } else {
                        ba0Var = null;
                    }
                }
                ba0Var = vzVar;
            }
            ba0Var = he1Var;
        }
        if (ba0Var != null) {
            return new no5(ba0Var, pf4VarS);
        }
        throw new IOException("Could not decode expected BusinessMetric from: " + pf4VarS);
    }

    @Override // com.snap.camerakit.internal.ey4
    public final void a(Object obj, OutputStream outputStream) throws IOException {
        no5 no5Var = (no5) obj;
        vc0.j(no5Var, "value");
        vc0.j(outputStream, "outputStream");
        no5Var.b.c(outputStream);
    }
}
