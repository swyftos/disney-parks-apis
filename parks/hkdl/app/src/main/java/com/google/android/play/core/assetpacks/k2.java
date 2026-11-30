package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class k2 {
    private static final xa0.h0 d = new xa0.h0("ExtractorTaskFinder");
    private final h2 a;
    private final n0 b;
    private final x0 c;

    k2(h2 h2Var, n0 n0Var, x0 x0Var) {
        this.a = h2Var;
        this.b = n0Var;
        this.c = x0Var;
    }

    private final boolean b(e2 e2Var, f2 f2Var) {
        n0 n0Var = this.b;
        d2 d2Var = e2Var.c;
        return new o3(n0Var, d2Var.a, e2Var.b, d2Var.b, f2Var.a).m();
    }

    private static boolean c(f2 f2Var) {
        int i = f2Var.f;
        return i == 1 || i == 2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0376 A[PHI: r8
  0x0376: PHI (r8v2 com.google.android.play.core.assetpacks.j2) = (r8v1 com.google.android.play.core.assetpacks.j2), (r8v5 com.google.android.play.core.assetpacks.j2) binds: [B:47:0x0179, B:62:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    final j2 a() {
        j2 j2Var;
        j2 x2Var;
        j2 g3Var;
        h2 h2Var;
        g1 g1Var;
        int iA;
        try {
            this.a.j();
            ArrayList arrayList = new ArrayList();
            for (e2 e2Var : this.a.g().values()) {
                if (m0.b(e2Var.c.d)) {
                    arrayList.add(e2Var);
                }
            }
            if (!arrayList.isEmpty()) {
                Map mapG = this.b.G();
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        x2Var = null;
                        break;
                    }
                    e2 e2Var2 = (e2) it.next();
                    Long l = (Long) mapG.get(e2Var2.c.a);
                    if (l != null && e2Var2.c.b == l.longValue()) {
                        d.a("Found promote pack task for session %s with pack %s.", Integer.valueOf(e2Var2.a), e2Var2.c.a);
                        int i = e2Var2.a;
                        String str = e2Var2.c.a;
                        x2Var = new j3(i, str, this.b.q(str), e2Var2.b, e2Var2.c.b);
                        break;
                    }
                }
                if (x2Var == null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            x2Var = null;
                            break;
                        }
                        e2 e2Var3 = (e2) it2.next();
                        try {
                            n0 n0Var = this.b;
                            d2 d2Var = e2Var3.c;
                            if (n0Var.r(d2Var.a, e2Var3.b, d2Var.b) == e2Var3.c.f.size()) {
                                d.a("Found final move task for session %s with pack %s.", Integer.valueOf(e2Var3.a), e2Var3.c.a);
                                int i2 = e2Var3.a;
                                d2 d2Var2 = e2Var3.c;
                                x2Var = new x2(i2, d2Var2.a, e2Var3.b, d2Var2.b, d2Var2.c);
                                break;
                            }
                        } catch (IOException e) {
                            throw new m1(String.format("Failed to check number of completed merges for session %s, pack %s", Integer.valueOf(e2Var3.a), e2Var3.c.a), e, e2Var3.a);
                        }
                    }
                    if (x2Var == null) {
                        Iterator it3 = arrayList.iterator();
                        loop3: while (true) {
                            if (!it3.hasNext()) {
                                g3Var = null;
                                break;
                            }
                            e2 e2Var4 = (e2) it3.next();
                            d2 d2Var3 = e2Var4.c;
                            if (m0.b(d2Var3.d)) {
                                for (f2 f2Var : d2Var3.f) {
                                    n0 n0Var2 = this.b;
                                    d2 d2Var4 = e2Var4.c;
                                    if (n0Var2.E(d2Var4.a, e2Var4.b, d2Var4.b, f2Var.a).exists()) {
                                        d.a("Found merge task for session %s with pack %s and slice %s.", Integer.valueOf(e2Var4.a), e2Var4.c.a, f2Var.a);
                                        int i3 = e2Var4.a;
                                        d2 d2Var5 = e2Var4.c;
                                        g3Var = new u2(i3, d2Var5.a, e2Var4.b, d2Var5.b, f2Var.a);
                                        break loop3;
                                    }
                                }
                            }
                        }
                        if (g3Var == null) {
                            Iterator it4 = arrayList.iterator();
                            loop5: while (true) {
                                if (!it4.hasNext()) {
                                    g3Var = null;
                                    break;
                                }
                                e2 e2Var5 = (e2) it4.next();
                                d2 d2Var6 = e2Var5.c;
                                if (m0.b(d2Var6.d)) {
                                    for (f2 f2Var2 : d2Var6.f) {
                                        if (b(e2Var5, f2Var2)) {
                                            n0 n0Var3 = this.b;
                                            d2 d2Var7 = e2Var5.c;
                                            if (n0Var3.D(d2Var7.a, e2Var5.b, d2Var7.b, f2Var2.a).exists()) {
                                                d.a("Found verify task for session %s with pack %s and slice %s.", Integer.valueOf(e2Var5.a), e2Var5.c.a, f2Var2.a);
                                                int i4 = e2Var5.a;
                                                d2 d2Var8 = e2Var5.c;
                                                g3Var = new r3(i4, d2Var8.a, e2Var5.b, d2Var8.b, f2Var2.a, f2Var2.b, f2Var2.c);
                                                break loop5;
                                            }
                                        }
                                    }
                                }
                            }
                            if (g3Var == null) {
                                Iterator it5 = arrayList.iterator();
                                loop7: while (true) {
                                    if (!it5.hasNext()) {
                                        j2Var = null;
                                        g1Var = null;
                                        break;
                                    }
                                    e2 e2Var6 = (e2) it5.next();
                                    d2 d2Var9 = e2Var6.c;
                                    if (m0.b(d2Var9.d)) {
                                        for (f2 f2Var3 : d2Var9.f) {
                                            if (!c(f2Var3)) {
                                                n0 n0Var4 = this.b;
                                                d2 d2Var10 = e2Var6.c;
                                                try {
                                                    iA = new o3(n0Var4, d2Var10.a, e2Var6.b, d2Var10.b, f2Var3.a).a();
                                                } catch (IOException e2) {
                                                    d.b("Slice checkpoint corrupt, restarting extraction. %s", e2);
                                                    iA = 0;
                                                }
                                                if (iA != -1 && ((b2) f2Var3.d.get(iA)).a) {
                                                    d.a("Found extraction task using compression format %s for session %s, pack %s, slice %s, chunk %s.", Integer.valueOf(f2Var3.e), Integer.valueOf(e2Var6.a), e2Var6.c.a, f2Var3.a, Integer.valueOf(iA));
                                                    InputStream inputStreamA = this.c.a(e2Var6.a, e2Var6.c.a, f2Var3.a, iA);
                                                    int i5 = e2Var6.a;
                                                    d2 d2Var11 = e2Var6.c;
                                                    String str2 = d2Var11.a;
                                                    int i6 = e2Var6.b;
                                                    long j = d2Var11.b;
                                                    String str3 = d2Var11.c;
                                                    String str4 = f2Var3.a;
                                                    int i7 = f2Var3.e;
                                                    int size = f2Var3.d.size();
                                                    d2 d2Var12 = e2Var6.c;
                                                    j2Var = null;
                                                    g1Var = new g1(i5, str2, i6, j, str3, str4, i7, iA, size, d2Var12.e, d2Var12.d, inputStreamA);
                                                    break loop7;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (g1Var != null) {
                                    this.a.l();
                                    return g1Var;
                                }
                                Iterator it6 = arrayList.iterator();
                                loop9: while (true) {
                                    if (!it6.hasNext()) {
                                        g3Var = j2Var;
                                        break;
                                    }
                                    e2 e2Var7 = (e2) it6.next();
                                    d2 d2Var13 = e2Var7.c;
                                    if (m0.b(d2Var13.d)) {
                                        for (f2 f2Var4 : d2Var13.f) {
                                            if (c(f2Var4) && ((b2) f2Var4.d.get(0)).a && !b(e2Var7, f2Var4)) {
                                                d.a("Found patch slice task using patch format %s for session %s, pack %s, slice %s.", Integer.valueOf(f2Var4.f), Integer.valueOf(e2Var7.a), e2Var7.c.a, f2Var4.a);
                                                InputStream inputStreamA2 = this.c.a(e2Var7.a, e2Var7.c.a, f2Var4.a, 0);
                                                int i8 = e2Var7.a;
                                                String str5 = e2Var7.c.a;
                                                g3Var = new g3(i8, str5, this.b.q(str5), this.b.s(e2Var7.c.a), e2Var7.b, e2Var7.c.b, f2Var4.f, f2Var4.a, f2Var4.c, inputStreamA2);
                                                break loop9;
                                            }
                                        }
                                    }
                                }
                                if (g3Var != null) {
                                    h2Var = this.a;
                                }
                            } else {
                                h2Var = this.a;
                            }
                        } else {
                            h2Var = this.a;
                        }
                        h2Var.l();
                        return g3Var;
                    }
                }
                this.a.l();
                return x2Var;
            }
            j2Var = null;
            this.a.l();
            return j2Var;
        } catch (Throwable th) {
            this.a.l();
            throw th;
        }
    }
}
