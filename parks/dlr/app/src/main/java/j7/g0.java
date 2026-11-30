package j7;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g0 {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final float n;
    public final int o;
    public final String p;
    public final i6.g.k q;

    private g0(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f, int i17, String str, i6.g.k kVar) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i10;
        this.h = i11;
        this.i = i12;
        this.j = i13;
        this.k = i14;
        this.l = i15;
        this.m = i16;
        this.n = f;
        this.o = i17;
        this.p = str;
        this.q = kVar;
    }

    public static g0 a(h6.c0 c0Var) throws e6.w {
        return b(c0Var, false, null);
    }

    private static g0 b(h6.c0 c0Var, boolean z, i6.g.k kVar) throws e6.w {
        boolean z2;
        int i;
        i6.g.C0232g c0232gU;
        try {
            if (z) {
                c0Var.g0(4);
            } else {
                c0Var.g0(21);
            }
            int iQ = c0Var.Q() & 3;
            int iQ2 = c0Var.Q();
            int iG = c0Var.g();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                z2 = true;
                if (i3 >= iQ2) {
                    break;
                }
                c0Var.g0(1);
                int iY = c0Var.Y();
                for (int i5 = 0; i5 < iY; i5++) {
                    int iY2 = c0Var.Y();
                    i4 += iY2 + 4;
                    c0Var.g0(iY2);
                }
                i3++;
            }
            c0Var.f0(iG);
            byte[] bArr = new byte[i4];
            i6.g.k kVar2 = kVar;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            float f = 1.0f;
            String strI = null;
            int i22 = 0;
            int i23 = 0;
            while (i22 < iQ2) {
                int iQ3 = c0Var.Q() & 63;
                int iY3 = c0Var.Y();
                int i24 = i2;
                i6.g.k kVarZ = kVar2;
                while (i24 < iY3) {
                    int iY4 = c0Var.Y();
                    boolean z3 = z2;
                    byte[] bArr2 = i6.g.a;
                    int i25 = iQ;
                    System.arraycopy(bArr2, i2, bArr, i23, bArr2.length);
                    int length = i23 + bArr2.length;
                    System.arraycopy(c0Var.f(), c0Var.g(), bArr, length, iY4);
                    if (iQ3 == 32 && i24 == 0) {
                        kVarZ = i6.g.z(bArr, length, length + iY4);
                        i = iQ2;
                    } else {
                        if (iQ3 == 33 && i24 == 0) {
                            i6.g.h hVarV = i6.g.v(bArr, length, length + iY4, kVarZ);
                            i10 = hVarV.b + 1;
                            i11 = hVarV.h;
                            int i26 = hVarV.i;
                            int i27 = hVarV.j;
                            i = iQ2;
                            int i28 = hVarV.k;
                            i15 = hVarV.e + 8;
                            i16 = hVarV.f + 8;
                            int i29 = hVarV.n;
                            int i30 = hVarV.o;
                            int i31 = hVarV.p;
                            float f2 = hVarV.l;
                            int i32 = hVarV.m;
                            i6.g.c cVar = hVarV.c;
                            if (cVar != null) {
                                strI = h6.h.i(cVar.a, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f);
                            }
                            f = f2;
                            i21 = i32;
                            i18 = i30;
                            i19 = i31;
                            i14 = i28;
                            i17 = i29;
                            i13 = i27;
                            i12 = i26;
                        } else {
                            i = iQ2;
                            if (iQ3 == 39 && i24 == 0 && (c0232gU = i6.g.u(bArr, length, length + iY4)) != null && kVarZ != null) {
                                i2 = 0;
                                i20 = c0232gU.d == ((i6.g.a) kVarZ.b.get(0)).b ? 4 : 5;
                            }
                        }
                        i2 = 0;
                    }
                    i23 = length + iY4;
                    c0Var.g0(iY4);
                    i24++;
                    z2 = z3;
                    iQ = i25;
                    iQ2 = i;
                }
                i22++;
                kVar2 = kVarZ;
            }
            return new g0(i4 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iQ + 1, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, f, i21, strI, kVar2);
        } catch (ArrayIndexOutOfBoundsException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error parsing");
            sb.append(z ? "L-HEVC config" : "HEVC config");
            throw e6.w.a(sb.toString(), e);
        }
    }

    public static g0 c(h6.c0 c0Var, i6.g.k kVar) throws e6.w {
        return b(c0Var, true, kVar);
    }
}
