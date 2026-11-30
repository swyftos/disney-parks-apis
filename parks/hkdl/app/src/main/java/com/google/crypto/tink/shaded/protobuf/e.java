package com.google.crypto.tink.shaded.protobuf;

import com.google.protobuf.Field;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class e {
    private static volatile int a = 100;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s1.b.values().length];
            a = iArr;
            try {
                iArr[s1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[s1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[s1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[s1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[s1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[s1.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[s1.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[s1.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[s1.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[s1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[s1.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[s1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[s1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[s1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[s1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[s1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[s1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[s1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static final class b {
        public int a;
        public long b;
        public Object c;
        public final p d;
        public int e;

        b(p pVar) {
            pVar.getClass();
            this.d = pVar;
        }
    }

    static int A(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        j0 j0Var = (j0) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            j0Var.f(bVar.b);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int B(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        z zVar = (z) iVar;
        int iJ = J(bArr, i2, bVar);
        zVar.e(i.c(bVar.a));
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            zVar.e(i.c(bVar.a));
        }
        return iJ;
    }

    static int C(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        j0 j0Var = (j0) iVar;
        int iM = M(bArr, i2, bVar);
        j0Var.f(i.d(bVar.b));
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            j0Var.f(i.d(bVar.b));
        }
        return iM;
    }

    static int D(byte[] bArr, int i, b bVar) throws b0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw b0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return iJ;
        }
        bVar.c = new String(bArr, iJ, i2, a0.b);
        return iJ + i2;
    }

    static int E(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) throws b0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw b0.g();
        }
        if (i4 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, iJ, i4, a0.b));
            iJ += i4;
        }
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i5 = bVar.a;
            if (i5 < 0) {
                throw b0.g();
            }
            if (i5 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, iJ, i5, a0.b));
                iJ += i5;
            }
        }
        return iJ;
    }

    static int F(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) throws b0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw b0.g();
        }
        if (i4 == 0) {
            iVar.add("");
        } else {
            int i5 = iJ + i4;
            if (!r1.m(bArr, iJ, i5)) {
                throw b0.d();
            }
            iVar.add(new String(bArr, iJ, i4, a0.b));
            iJ = i5;
        }
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i6 = bVar.a;
            if (i6 < 0) {
                throw b0.g();
            }
            if (i6 == 0) {
                iVar.add("");
            } else {
                int i7 = iJ + i6;
                if (!r1.m(bArr, iJ, i7)) {
                    throw b0.d();
                }
                iVar.add(new String(bArr, iJ, i6, a0.b));
                iJ = i7;
            }
        }
        return iJ;
    }

    static int G(byte[] bArr, int i, b bVar) throws b0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw b0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return iJ;
        }
        bVar.c = r1.e(bArr, iJ, i2);
        return iJ + i2;
    }

    static int H(int i, byte[] bArr, int i2, int i3, o1 o1Var, b bVar) throws b0 {
        if (s1.a(i) == 0) {
            throw b0.c();
        }
        int iB = s1.b(i);
        if (iB == 0) {
            int iM = M(bArr, i2, bVar);
            o1Var.n(i, Long.valueOf(bVar.b));
            return iM;
        }
        if (iB == 1) {
            o1Var.n(i, Long.valueOf(k(bArr, i2)));
            return i2 + 8;
        }
        if (iB == 2) {
            int iJ = J(bArr, i2, bVar);
            int i4 = bVar.a;
            if (i4 < 0) {
                throw b0.g();
            }
            if (i4 > bArr.length - iJ) {
                throw b0.m();
            }
            if (i4 == 0) {
                o1Var.n(i, h.b);
            } else {
                o1Var.n(i, h.g(bArr, iJ, i4));
            }
            return iJ + i4;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw b0.c();
            }
            o1Var.n(i, Integer.valueOf(i(bArr, i2)));
            return i2 + 4;
        }
        o1 o1VarK = o1.k();
        int i5 = (i & (-8)) | 4;
        int i6 = bVar.e + 1;
        bVar.e = i6;
        a(i6);
        int i7 = 0;
        while (i2 < i3) {
            int iJ2 = J(bArr, i2, bVar);
            i7 = bVar.a;
            if (i7 == i5) {
                i2 = iJ2;
                break;
            }
            i2 = H(i7, bArr, iJ2, i3, o1VarK, bVar);
        }
        bVar.e--;
        if (i2 > i3 || i7 != i5) {
            throw b0.h();
        }
        o1Var.n(i, o1VarK);
        return i2;
    }

    static int I(int i, byte[] bArr, int i2, b bVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            bVar.a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            bVar.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            bVar.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            bVar.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                bVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int J(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return I(b2, bArr, i2, bVar);
        }
        bVar.a = b2;
        return i2;
    }

    static int K(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        z zVar = (z) iVar;
        int iJ = J(bArr, i2, bVar);
        zVar.e(bVar.a);
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            zVar.e(bVar.a);
        }
        return iJ;
    }

    static int L(long j, byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i3 = 7;
        while (b2 < 0) {
            int i4 = i2 + 1;
            byte b3 = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b3 & 127)) << i3;
            i2 = i4;
            b2 = b3;
        }
        bVar.b = j2;
        return i2;
    }

    static int M(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return L(j, bArr, i2, bVar);
        }
        bVar.b = j;
        return i2;
    }

    static int N(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        j0 j0Var = (j0) iVar;
        int iM = M(bArr, i2, bVar);
        j0Var.f(bVar.b);
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            j0Var.f(bVar.b);
        }
        return iM;
    }

    static int O(Object obj, g1 g1Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        int i4 = bVar.e + 1;
        bVar.e = i4;
        a(i4);
        int iA0 = ((v0) g1Var).a0(obj, bArr, i, i2, i3, bVar);
        bVar.e--;
        bVar.c = obj;
        return iA0;
    }

    static int P(Object obj, g1 g1Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int I = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            I = I(i3, bArr, I, bVar);
            i3 = bVar.a;
        }
        int i4 = I;
        if (i3 < 0 || i3 > i2 - i4) {
            throw b0.m();
        }
        int i5 = bVar.e + 1;
        bVar.e = i5;
        a(i5);
        int i6 = i4 + i3;
        g1Var.e(obj, bArr, i4, i6, bVar);
        bVar.e--;
        bVar.c = obj;
        return i6;
    }

    static int Q(int i, byte[] bArr, int i2, int i3, b bVar) throws b0 {
        if (s1.a(i) == 0) {
            throw b0.c();
        }
        int iB = s1.b(i);
        if (iB == 0) {
            return M(bArr, i2, bVar);
        }
        if (iB == 1) {
            return i2 + 8;
        }
        if (iB == 2) {
            return J(bArr, i2, bVar) + bVar.a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i2 + 4;
            }
            throw b0.c();
        }
        int i4 = (i & (-8)) | 4;
        int i5 = 0;
        while (i2 < i3) {
            i2 = J(bArr, i2, bVar);
            i5 = bVar.a;
            if (i5 == i4) {
                break;
            }
            i2 = Q(i5, bArr, i2, i3, bVar);
        }
        if (i2 > i3 || i5 != i4) {
            throw b0.h();
        }
        return i2;
    }

    private static void a(int i) throws b0 {
        if (i >= a) {
            throw b0.i();
        }
    }

    static int b(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        f fVar = (f) iVar;
        int iM = M(bArr, i2, bVar);
        fVar.f(bVar.b != 0);
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            fVar.f(bVar.b != 0);
        }
        return iM;
    }

    static int c(byte[] bArr, int i, b bVar) throws b0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw b0.g();
        }
        if (i2 > bArr.length - iJ) {
            throw b0.m();
        }
        if (i2 == 0) {
            bVar.c = h.b;
            return iJ;
        }
        bVar.c = h.g(bArr, iJ, i2);
        return iJ + i2;
    }

    static int d(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) throws b0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw b0.g();
        }
        if (i4 > bArr.length - iJ) {
            throw b0.m();
        }
        if (i4 == 0) {
            iVar.add(h.b);
        } else {
            iVar.add(h.g(bArr, iJ, i4));
            iJ += i4;
        }
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            int i5 = bVar.a;
            if (i5 < 0) {
                throw b0.g();
            }
            if (i5 > bArr.length - iJ) {
                throw b0.m();
            }
            if (i5 == 0) {
                iVar.add(h.b);
            } else {
                iVar.add(h.g(bArr, iJ, i5));
                iJ += i5;
            }
        }
        return iJ;
    }

    static double e(byte[] bArr, int i) {
        return Double.longBitsToDouble(k(bArr, i));
    }

    static int f(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        m mVar = (m) iVar;
        mVar.e(e(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            mVar.e(e(bArr, iJ));
            i4 = iJ + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int g(int i, byte[] bArr, int i2, int i3, y.c<?, ?> cVar, y.e<?, ?> eVar, n1<o1, o1> n1Var, b bVar) throws IOException {
        int i4;
        int i5;
        u<y.d> uVar = cVar.extensions;
        int i6 = i >>> 3;
        if (eVar.b.isRepeated() && eVar.b.isPacked()) {
            switch (a.a[eVar.a().ordinal()]) {
                case 1:
                    m mVar = new m();
                    int iT = t(bArr, i2, mVar, bVar);
                    uVar.x(eVar.b, mVar);
                    return iT;
                case 2:
                    w wVar = new w();
                    int iW = w(bArr, i2, wVar, bVar);
                    uVar.x(eVar.b, wVar);
                    return iW;
                case 3:
                case 4:
                    j0 j0Var = new j0();
                    int iA = A(bArr, i2, j0Var, bVar);
                    uVar.x(eVar.b, j0Var);
                    return iA;
                case 5:
                case 6:
                    z zVar = new z();
                    int iZ = z(bArr, i2, zVar, bVar);
                    uVar.x(eVar.b, zVar);
                    return iZ;
                case 7:
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    j0 j0Var2 = new j0();
                    int iV = v(bArr, i2, j0Var2, bVar);
                    uVar.x(eVar.b, j0Var2);
                    return iV;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    z zVar2 = new z();
                    int iU = u(bArr, i2, zVar2, bVar);
                    uVar.x(eVar.b, zVar2);
                    return iU;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    f fVar = new f();
                    int iS = s(bArr, i2, fVar, bVar);
                    uVar.x(eVar.b, fVar);
                    return iS;
                case 12:
                    z zVar3 = new z();
                    int iX = x(bArr, i2, zVar3, bVar);
                    uVar.x(eVar.b, zVar3);
                    return iX;
                case 13:
                    j0 j0Var3 = new j0();
                    int iY = y(bArr, i2, j0Var3, bVar);
                    uVar.x(eVar.b, j0Var3);
                    return iY;
                case 14:
                    z zVar4 = new z();
                    int iZ2 = z(bArr, i2, zVar4, bVar);
                    i1.z(cVar, i6, zVar4, eVar.b.c(), null, n1Var);
                    uVar.x(eVar.b, zVar4);
                    return iZ2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.b.getLiteType());
            }
        }
        Object objValueOf = null;
        if (eVar.a() == s1.b.ENUM) {
            i2 = J(bArr, i2, bVar);
            if (eVar.b.c().findValueByNumber(bVar.a) == null) {
                i1.J(cVar, i6, bVar.a, null, n1Var);
                return i2;
            }
            objValueOf = Integer.valueOf(bVar.a);
        } else {
            switch (a.a[eVar.a().ordinal()]) {
                case 1:
                    i4 = i2;
                    objValueOf = Double.valueOf(e(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 2:
                    i5 = i2;
                    objValueOf = Float.valueOf(m(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 3:
                case 4:
                    i2 = M(bArr, i2, bVar);
                    objValueOf = Long.valueOf(bVar.b);
                    break;
                case 5:
                case 6:
                    i2 = J(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(bVar.a);
                    break;
                case 7:
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    i4 = i2;
                    objValueOf = Long.valueOf(k(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    i5 = i2;
                    objValueOf = Integer.valueOf(i(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    i2 = M(bArr, i2, bVar);
                    objValueOf = Boolean.valueOf(bVar.b != 0);
                    break;
                case 12:
                    i2 = J(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(i.c(bVar.a));
                    break;
                case 13:
                    i2 = M(bArr, i2, bVar);
                    objValueOf = Long.valueOf(i.d(bVar.b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = c(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case 16:
                    i2 = D(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case 17:
                    int i7 = (i6 << 3) | 4;
                    g1 g1VarC = c1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iO = o(g1VarC, bArr, i2, i3, i7, bVar);
                        uVar.a(eVar.b, bVar.c);
                        return iO;
                    }
                    Object objI = uVar.i(eVar.b);
                    if (objI == null) {
                        objI = g1VarC.newInstance();
                        uVar.x(eVar.b, objI);
                    }
                    return O(objI, g1VarC, bArr, i2, i3, i7, bVar);
                case 18:
                    g1 g1VarC2 = c1.a().c(eVar.b().getClass());
                    if (eVar.d()) {
                        int iQ = q(g1VarC2, bArr, i2, i3, bVar);
                        uVar.a(eVar.b, bVar.c);
                        return iQ;
                    }
                    Object objI2 = uVar.i(eVar.b);
                    if (objI2 == null) {
                        objI2 = g1VarC2.newInstance();
                        uVar.x(eVar.b, objI2);
                    }
                    return P(objI2, g1VarC2, bArr, i2, i3, bVar);
            }
        }
        if (eVar.d()) {
            uVar.a(eVar.b, objValueOf);
            return i2;
        }
        uVar.x(eVar.b, objValueOf);
        return i2;
    }

    static int h(int i, byte[] bArr, int i2, int i3, Object obj, s0 s0Var, n1<o1, o1> n1Var, b bVar) throws IOException {
        y.e eVarA = bVar.d.a(s0Var, i >>> 3);
        if (eVarA == null) {
            return H(i, bArr, i2, i3, v0.t(obj), bVar);
        }
        y.c cVar = (y.c) obj;
        cVar.Q();
        return g(i, bArr, i2, i3, cVar, eVarA, n1Var, bVar);
    }

    static int i(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int j(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        z zVar = (z) iVar;
        zVar.e(i(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            zVar.e(i(bArr, iJ));
            i4 = iJ + 4;
        }
        return i4;
    }

    static long k(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int l(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        j0 j0Var = (j0) iVar;
        j0Var.f(k(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            j0Var.f(k(bArr, iJ));
            i4 = iJ + 8;
        }
        return i4;
    }

    static float m(byte[] bArr, int i) {
        return Float.intBitsToFloat(i(bArr, i));
    }

    static int n(int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) {
        w wVar = (w) iVar;
        wVar.e(m(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            wVar.e(m(bArr, iJ));
            i4 = iJ + 4;
        }
        return i4;
    }

    static int o(g1 g1Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        Object objNewInstance = g1Var.newInstance();
        int iO = O(objNewInstance, g1Var, bArr, i, i2, i3, bVar);
        g1Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iO;
    }

    static int p(g1 g1Var, int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iO = o(g1Var, bArr, i2, i3, i4, bVar);
        iVar.add(bVar.c);
        while (iO < i3) {
            int iJ = J(bArr, iO, bVar);
            if (i != bVar.a) {
                break;
            }
            iO = o(g1Var, bArr, iJ, i3, i4, bVar);
            iVar.add(bVar.c);
        }
        return iO;
    }

    static int q(g1 g1Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        Object objNewInstance = g1Var.newInstance();
        int iP = P(objNewInstance, g1Var, bArr, i, i2, bVar);
        g1Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iP;
    }

    static int r(g1<?> g1Var, int i, byte[] bArr, int i2, int i3, a0.i<?> iVar, b bVar) throws IOException {
        int iQ = q(g1Var, bArr, i2, i3, bVar);
        iVar.add(bVar.c);
        while (iQ < i3) {
            int iJ = J(bArr, iQ, bVar);
            if (i != bVar.a) {
                break;
            }
            iQ = q(g1Var, bArr, iJ, i3, bVar);
            iVar.add(bVar.c);
        }
        return iQ;
    }

    static int s(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        f fVar = (f) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            fVar.f(bVar.b != 0);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int t(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        m mVar = (m) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            mVar.e(e(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int u(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        z zVar = (z) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            zVar.e(i(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int v(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        j0 j0Var = (j0) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            j0Var.f(k(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int w(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        w wVar = (w) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            wVar.e(m(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int x(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        z zVar = (z) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = J(bArr, iJ, bVar);
            zVar.e(i.c(bVar.a));
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int y(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        j0 j0Var = (j0) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            j0Var.f(i.d(bVar.b));
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }

    static int z(byte[] bArr, int i, a0.i<?> iVar, b bVar) throws IOException {
        z zVar = (z) iVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = J(bArr, iJ, bVar);
            zVar.e(bVar.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw b0.m();
    }
}
