package e7;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d {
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
    public final float k;
    public final String l;

    private d(List<byte[]> list, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, int i13, float f, String str) {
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
        this.k = f;
        this.l = str;
    }

    private static byte[] a(z5.e0 e0Var) {
        int iY = e0Var.Y();
        int iG = e0Var.g();
        e0Var.g0(iY);
        return z5.j.k(e0Var.f(), iG, iY);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static d b(z5.e0 e0Var) throws x5.w {
        String strG;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i10;
        float f;
        int i11;
        int i12;
        try {
            e0Var.g0(4);
            int iQ = (e0Var.Q() & 3) + 1;
            if (iQ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iQ2 = e0Var.Q() & 31;
            for (int i13 = 0; i13 < iQ2; i13++) {
                arrayList.add(a(e0Var));
            }
            int iQ3 = e0Var.Q();
            for (int i14 = 0; i14 < iQ3; i14++) {
                arrayList.add(a(e0Var));
            }
            if (iQ2 > 0) {
                a6.g.m mVarD = a6.g.D((byte[]) arrayList.get(0), a6.g.a.length, ((byte[]) arrayList.get(0)).length);
                int i15 = mVarD.f;
                int i16 = mVarD.g;
                int i17 = mVarD.i + 8;
                int i18 = mVarD.j + 8;
                int i19 = mVarD.q;
                int i20 = mVarD.r;
                int i21 = mVarD.s;
                int i22 = mVarD.t;
                float f2 = mVarD.h;
                strG = z5.j.g(mVarD.a, mVarD.b, mVarD.c);
                i5 = i21;
                i10 = i22;
                f = f2;
                i4 = i18;
                i11 = i19;
                i12 = i20;
                i = i15;
                i2 = i16;
                i3 = i17;
            } else {
                strG = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i10 = 16;
                f = 1.0f;
                i11 = -1;
                i12 = -1;
            }
            return new d(arrayList, iQ, i, i2, i3, i4, i11, i12, i5, i10, f, strG);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw x5.w.a("Error parsing AVC config", e);
        }
    }
}
