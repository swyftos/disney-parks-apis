package com.snap.camerakit.internal;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kl1 extends ax2 implements fl3 {
    public static final sw0 M = yq1.a(":status", new s00());
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public final qg3 E;
    public final bs4 F;
    public final qk3 G;
    public boolean H;
    public final yn I;
    public av3 J;
    public int K;
    public final /* synthetic */ fv1 L;
    public lg2 r;
    public jg1 s;
    public Charset t;
    public boolean u;
    public final int v;
    public final Object w;
    public ArrayList x;
    public final ox3 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl1(fv1 fv1Var, int i, hc1 hc1Var, Object obj, qg3 qg3Var, bs4 bs4Var, qk3 qk3Var, int i2, v41 v41Var) {
        super(i, hc1Var, fv1Var.a, v41Var);
        this.L = fv1Var;
        this.t = ox0.b;
        this.y = new ox3();
        this.z = false;
        this.A = false;
        this.B = false;
        this.H = true;
        this.K = -1;
        this.w = gt0.a(obj, "lock");
        this.E = qg3Var;
        this.F = bs4Var;
        this.G = qk3Var;
        this.C = i2;
        this.D = i2;
        this.v = i2;
        l25.a.getClass();
        this.I = oa4.a;
    }

    public static void i(kl1 kl1Var, jg1 jg1Var, String str) {
        fv1 fv1Var = kl1Var.L;
        String str2 = fv1Var.k;
        String str3 = fv1Var.i;
        boolean z = fv1Var.o;
        boolean z2 = kl1Var.G.B == null;
        se5 se5Var = qp.a;
        gt0.a(jg1Var, "headers");
        gt0.a(str, "defaultPath");
        gt0.a(str2, "authority");
        jg1Var.a(hi2.i);
        jg1Var.a(hi2.j);
        mr mrVar = hi2.k;
        jg1Var.a(mrVar);
        ArrayList arrayList = new ArrayList(jg1Var.b + 7);
        if (z2) {
            arrayList.add(qp.b);
        } else {
            arrayList.add(qp.a);
        }
        if (z) {
            arrayList.add(qp.d);
        } else {
            arrayList.add(qp.c);
        }
        arrayList.add(new se5(se5.h, str2));
        arrayList.add(new se5(se5.f, str));
        arrayList.add(new se5(mrVar.a, str3));
        arrayList.add(qp.e);
        arrayList.add(qp.f);
        byte[][] bArrB = cf5.b(jg1Var);
        for (int i = 0; i < bArrB.length; i += 2) {
            byte[] bArr = bArrB[i];
            yn3 yn3Var = yn3.d;
            yn3 yn3VarB = si2.b(bArr);
            byte[] bArr2 = yn3VarB.a;
            if (bArr2.length != 0 && bArr2[0] != 58) {
                arrayList.add(new se5(yn3VarB, si2.b(bArrB[i + 1])));
            }
        }
        kl1Var.x = arrayList;
        qk3 qk3Var = kl1Var.G;
        fv1 fv1Var2 = kl1Var.L;
        lg2 lg2Var = qk3Var.v;
        if (lg2Var != null) {
            fv1Var2.l.d(lg2Var, ug3.MISCARRIED, true, new jg1());
            return;
        }
        if (qk3Var.n.size() < qk3Var.C) {
            qk3Var.n(fv1Var2);
            return;
        }
        qk3Var.D.add(fv1Var2);
        if (!qk3Var.z) {
            qk3Var.z = true;
            e85 e85Var = qk3Var.F;
            if (e85Var != null) {
                e85Var.b();
            }
        }
        if (fv1Var2.c) {
            qk3Var.M.b(fv1Var2, true);
        }
    }

    public static void j(kl1 kl1Var, ox3 ox3Var, boolean z, boolean z2) {
        if (kl1Var.B) {
            return;
        }
        if (!kl1Var.H) {
            gt0.f("streamId should be set", kl1Var.K != -1);
            kl1Var.F.b(z, kl1Var.J, ox3Var, z2);
        } else {
            kl1Var.y.Z1((int) ox3Var.b, ox3Var);
            kl1Var.z |= z;
            kl1Var.A |= z2;
        }
    }

    public static Charset n(jg1 jg1Var) {
        String str = (String) jg1Var.d(hi2.i);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return ox0.b;
    }

    public static lg2 o(jg1 jg1Var) {
        char cCharAt;
        Integer num = (Integer) jg1Var.d(M);
        if (num == null) {
            return lg2.n.e("Missing HTTP status code");
        }
        String str = (String) jg1Var.d(hi2.i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        return hi2.a(num.intValue()).a("invalid content-type: " + str);
    }

    @Override // com.snap.camerakit.internal.ax2
    public final void a(int i) {
        int i2 = this.D - i;
        this.D = i2;
        float f = i2;
        int i3 = this.v;
        if (f <= i3 * 0.5f) {
            int i4 = i3 - i2;
            this.C += i4;
            this.D = i2 + i4;
            this.E.d(this.K, i4);
        }
    }

    @Override // com.snap.camerakit.internal.ax2
    public final void e(boolean z) {
        if (this.o) {
            this.G.i(this.K, null, ug3.PROCESSED, false, null, null);
        } else {
            this.G.i(this.K, null, ug3.PROCESSED, false, aw2.CANCEL, null);
        }
        gt0.f("status should have been reported on deframer closed", this.p);
        this.m = true;
        if (this.q && z) {
            d(lg2.n.e("Encountered end-of-stream mid-frame"), ug3.PROCESSED, true, new jg1());
        }
        um2 um2Var = this.n;
        if (um2Var != null) {
            um2Var.run();
            this.n = null;
        }
    }

    public final void h(int i, ox3 ox3Var, boolean z) throws Throwable {
        Throwable th;
        int i2 = this.C - (((int) ox3Var.b) + i);
        this.C = i2;
        this.D -= i;
        if (i2 < 0) {
            this.E.Y1(this.K, aw2.FLOW_CONTROL_ERROR);
            this.G.i(this.K, lg2.n.e("Received data size exceeded our receiving window size"), ug3.PROCESSED, false, null, null);
            return;
        }
        d2 d2Var = new d2(ox3Var);
        lg2 lg2Var = this.r;
        boolean z2 = false;
        if (lg2Var != null) {
            this.r = lg2Var.a("DATA-----------------------------\n".concat(la0.a(d2Var, this.t)));
            d2Var.close();
            if (this.r.b.length() > 1000 || z) {
                k(this.r, false, this.s);
                return;
            }
            return;
        }
        if (!this.u) {
            k(lg2.n.e("headers not received before payload"), false, new jg1());
            return;
        }
        int iH = d2Var.H();
        boolean z3 = true;
        try {
            if (this.p) {
                u63.g.log(Level.INFO, "Received data on closed stream");
                d2Var.close();
            } else {
                try {
                    gk2 gk2Var = this.a;
                    gk2Var.getClass();
                    try {
                        if (gk2Var.n() || gk2Var.m) {
                            d2Var.close();
                        } else {
                            gk2Var.j.P(d2Var);
                            try {
                                gk2Var.b();
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = false;
                                if (z3) {
                                    d2Var.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        l(th4);
                    } catch (Throwable th5) {
                        th = th5;
                        if (!z2) {
                            throw th;
                        }
                        d2Var.close();
                        throw th;
                    }
                }
            }
            if (z) {
                if (iH > 0) {
                    this.r = lg2.n.e("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.r = lg2.n.e("Received unexpected EOS on empty DATA frame from server");
                }
                jg1 jg1Var = new jg1();
                this.s = jg1Var;
                d(this.r, ug3.PROCESSED, false, jg1Var);
            }
        } catch (Throwable th6) {
            th = th6;
            z2 = true;
        }
    }

    public final void k(lg2 lg2Var, boolean z, jg1 jg1Var) throws EOFException {
        if (this.B) {
            return;
        }
        this.B = true;
        if (!this.H) {
            this.G.i(this.K, lg2Var, ug3.PROCESSED, z, aw2.CANCEL, jg1Var);
            return;
        }
        qk3 qk3Var = this.G;
        fv1 fv1Var = this.L;
        qk3Var.D.remove(fv1Var);
        qk3Var.k(fv1Var);
        this.x = null;
        ox3 ox3Var = this.y;
        ox3Var.v0(ox3Var.b);
        this.H = false;
        if (jg1Var == null) {
            jg1Var = new jg1();
        }
        d(lg2Var, ug3.PROCESSED, true, jg1Var);
    }

    public final void l(Throwable th) throws EOFException {
        lg2 lg2VarB;
        List list = lg2.d;
        for (Throwable cause = (Throwable) gt0.a(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof yq2) {
                lg2VarB = ((yq2) cause).a;
            } else if (cause instanceof rv3) {
                lg2VarB = ((rv3) cause).a;
            }
            k(lg2VarB, true, new jg1());
        }
        lg2VarB = lg2.g.b(th);
        k(lg2VarB, true, new jg1());
    }

    public final void m(ArrayList arrayList, boolean z) throws EOFException {
        lg2 lg2VarE;
        StringBuilder sb;
        lg2 lg2VarA;
        int i = 0;
        if (z) {
            int i2 = a04.a;
            byte[][] bArr = new byte[arrayList.size() * 2][];
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                se5 se5Var = (se5) it.next();
                int i4 = i3 + 1;
                bArr[i3] = se5Var.a.l();
                i3 += 2;
                bArr[i4] = se5Var.b.l();
            }
            byte[][] bArrC = cf5.c(bArr);
            Charset charset = yq1.a;
            jg1 jg1Var = new jg1(bArrC);
            if (this.r == null && !this.u) {
                lg2 lg2VarO = o(jg1Var);
                this.r = lg2VarO;
                if (lg2VarO != null) {
                    this.s = jg1Var;
                }
            }
            lg2 lg2Var = this.r;
            if (lg2Var != null) {
                lg2 lg2VarA2 = lg2Var.a("trailers: " + jg1Var);
                this.r = lg2VarA2;
                k(lg2VarA2, false, this.s);
                return;
            }
            sw0 sw0Var = bb2.b;
            lg2 lg2Var2 = (lg2) jg1Var.d(sw0Var);
            if (lg2Var2 != null) {
                lg2VarA = lg2Var2.e((String) jg1Var.d(bb2.a));
            } else if (this.u) {
                lg2VarA = lg2.g.e("missing GRPC status in response");
            } else {
                Integer num = (Integer) jg1Var.d(M);
                lg2VarA = (num != null ? hi2.a(num.intValue()) : lg2.n.e("missing HTTP status code")).a("missing GRPC status, inferred error from HTTP status code");
            }
            jg1Var.a(M);
            jg1Var.a(sw0Var);
            jg1Var.a(bb2.a);
            if (this.p) {
                u63.g.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{lg2VarA, jg1Var});
                return;
            }
            for (d24 d24Var : this.i.a) {
                d24Var.getClass();
            }
            d(lg2VarA, ug3.PROCESSED, false, jg1Var);
            return;
        }
        int i5 = a04.a;
        byte[][] bArr2 = new byte[arrayList.size() * 2][];
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            se5 se5Var2 = (se5) it2.next();
            int i6 = i + 1;
            bArr2[i] = se5Var2.a.l();
            i += 2;
            bArr2[i6] = se5Var2.b.l();
        }
        byte[][] bArrC2 = cf5.c(bArr2);
        Charset charset2 = yq1.a;
        jg1 jg1Var2 = new jg1(bArrC2);
        lg2 lg2Var3 = this.r;
        if (lg2Var3 != null) {
            this.r = lg2Var3.a("headers: " + jg1Var2);
            return;
        }
        try {
            if (this.u) {
                lg2VarE = lg2.n.e("Received headers twice");
                this.r = lg2VarE;
                sb = new StringBuilder("headers: ");
            } else {
                sw0 sw0Var2 = M;
                Integer num2 = (Integer) jg1Var2.d(sw0Var2);
                if (num2 == null || num2.intValue() < 100 || num2.intValue() >= 200) {
                    this.u = true;
                    lg2 lg2VarO2 = o(jg1Var2);
                    this.r = lg2VarO2;
                    if (lg2VarO2 != null) {
                        sb = new StringBuilder("headers: ");
                        lg2VarE = lg2VarO2;
                    } else {
                        jg1Var2.a(sw0Var2);
                        jg1Var2.a(bb2.b);
                        jg1Var2.a(bb2.a);
                        b(jg1Var2);
                        lg2VarE = this.r;
                        if (lg2VarE == null) {
                            return;
                        } else {
                            sb = new StringBuilder("headers: ");
                        }
                    }
                } else {
                    lg2VarE = this.r;
                    if (lg2VarE == null) {
                        return;
                    } else {
                        sb = new StringBuilder("headers: ");
                    }
                }
            }
            sb.append(jg1Var2);
            this.r = lg2VarE.a(sb.toString());
            this.s = jg1Var2;
            this.t = n(jg1Var2);
        } catch (Throwable th) {
            lg2 lg2Var4 = this.r;
            if (lg2Var4 != null) {
                this.r = lg2Var4.a("headers: " + jg1Var2);
                this.s = jg1Var2;
                this.t = n(jg1Var2);
            }
            throw th;
        }
    }

    public final av3 p() {
        av3 av3Var;
        synchronized (this.w) {
            av3Var = this.J;
        }
        return av3Var;
    }
}
