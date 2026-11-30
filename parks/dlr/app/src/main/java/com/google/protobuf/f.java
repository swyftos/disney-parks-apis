package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class f {
    private static volatile int a = 100;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e3.b.values().length];
            a = iArr;
            try {
                iArr[e3.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e3.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e3.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e3.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e3.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e3.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e3.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e3.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e3.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e3.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e3.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e3.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[e3.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[e3.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[e3.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[e3.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[e3.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[e3.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static final class b {
        public int a;
        public long b;
        public Object c;
        public final z d;
        public int e;

        b(z zVar) {
            zVar.getClass();
            this.d = zVar;
        }
    }

    static int A(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        w0 w0Var = (w0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            w0Var.g(bVar.b);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int B(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        l0 l0Var = (l0) jVar;
        int iJ = J(bArr, i2, bVar);
        l0Var.addInt(k.c(bVar.a));
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            l0Var.addInt(k.c(bVar.a));
        }
        return iJ;
    }

    static int C(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        w0 w0Var = (w0) jVar;
        int iM = M(bArr, i2, bVar);
        w0Var.g(k.d(bVar.b));
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            w0Var.g(k.d(bVar.b));
        }
        return iM;
    }

    static int D(byte[] bArr, int i, b bVar) throws n0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw n0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return iJ;
        }
        bVar.c = new String(bArr, iJ, i2, m0.b);
        return iJ + i2;
    }

    static int E(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) throws n0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw n0.g();
        }
        if (i4 == 0) {
            jVar.add("");
        } else {
            jVar.add(new String(bArr, iJ, i4, m0.b));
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
                throw n0.g();
            }
            if (i5 == 0) {
                jVar.add("");
            } else {
                jVar.add(new String(bArr, iJ, i5, m0.b));
                iJ += i5;
            }
        }
        return iJ;
    }

    static int F(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) throws n0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw n0.g();
        }
        if (i4 == 0) {
            jVar.add("");
        } else {
            int i5 = iJ + i4;
            if (!d3.t(bArr, iJ, i5)) {
                throw n0.d();
            }
            jVar.add(new String(bArr, iJ, i4, m0.b));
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
                throw n0.g();
            }
            if (i6 == 0) {
                jVar.add("");
            } else {
                int i7 = iJ + i6;
                if (!d3.t(bArr, iJ, i7)) {
                    throw n0.d();
                }
                jVar.add(new String(bArr, iJ, i6, m0.b));
                iJ = i7;
            }
        }
        return iJ;
    }

    static int G(byte[] bArr, int i, b bVar) throws n0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw n0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return iJ;
        }
        bVar.c = d3.h(bArr, iJ, i2);
        return iJ + i2;
    }

    static int H(int i, byte[] bArr, int i2, int i3, y2 y2Var, b bVar) throws n0 {
        if (e3.a(i) == 0) {
            throw n0.c();
        }
        int iB = e3.b(i);
        if (iB == 0) {
            int iM = M(bArr, i2, bVar);
            y2Var.n(i, Long.valueOf(bVar.b));
            return iM;
        }
        if (iB == 1) {
            y2Var.n(i, Long.valueOf(k(bArr, i2)));
            return i2 + 8;
        }
        if (iB == 2) {
            int iJ = J(bArr, i2, bVar);
            int i4 = bVar.a;
            if (i4 < 0) {
                throw n0.g();
            }
            if (i4 > bArr.length - iJ) {
                throw n0.m();
            }
            if (i4 == 0) {
                y2Var.n(i, j.b);
            } else {
                y2Var.n(i, j.p(bArr, iJ, i4));
            }
            return iJ + i4;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw n0.c();
            }
            y2Var.n(i, Integer.valueOf(i(bArr, i2)));
            return i2 + 4;
        }
        y2 y2VarK = y2.k();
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
            i2 = H(i7, bArr, iJ2, i3, y2VarK, bVar);
        }
        bVar.e--;
        if (i2 > i3 || i7 != i5) {
            throw n0.h();
        }
        y2Var.n(i, y2VarK);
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

    static int K(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        l0 l0Var = (l0) jVar;
        int iJ = J(bArr, i2, bVar);
        l0Var.addInt(bVar.a);
        while (iJ < i3) {
            int iJ2 = J(bArr, iJ, bVar);
            if (i != bVar.a) {
                break;
            }
            iJ = J(bArr, iJ2, bVar);
            l0Var.addInt(bVar.a);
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

    static int N(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        w0 w0Var = (w0) jVar;
        int iM = M(bArr, i2, bVar);
        w0Var.g(bVar.b);
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            w0Var.g(bVar.b);
        }
        return iM;
    }

    static int O(Object obj, i2 i2Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        int i4 = bVar.e + 1;
        bVar.e = i4;
        a(i4);
        int iB0 = ((p1) i2Var).b0(obj, bArr, i, i2, i3, bVar);
        bVar.e--;
        bVar.c = obj;
        return iB0;
    }

    static int P(Object obj, i2 i2Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int I = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            I = I(i3, bArr, I, bVar);
            i3 = bVar.a;
        }
        int i4 = I;
        if (i3 < 0 || i3 > i2 - i4) {
            throw n0.m();
        }
        int i5 = bVar.e + 1;
        bVar.e = i5;
        a(i5);
        int i6 = i4 + i3;
        i2Var.f(obj, bArr, i4, i6, bVar);
        bVar.e--;
        bVar.c = obj;
        return i6;
    }

    static int Q(int i, byte[] bArr, int i2, int i3, b bVar) throws n0 {
        if (e3.a(i) == 0) {
            throw n0.c();
        }
        int iB = e3.b(i);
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
            throw n0.c();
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
            throw n0.h();
        }
        return i2;
    }

    private static void a(int i) throws n0 {
        if (i >= a) {
            throw n0.i();
        }
    }

    static int b(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        h hVar = (h) jVar;
        int iM = M(bArr, i2, bVar);
        hVar.g(bVar.b != 0);
        while (iM < i3) {
            int iJ = J(bArr, iM, bVar);
            if (i != bVar.a) {
                break;
            }
            iM = M(bArr, iJ, bVar);
            hVar.g(bVar.b != 0);
        }
        return iM;
    }

    static int c(byte[] bArr, int i, b bVar) throws n0 {
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw n0.g();
        }
        if (i2 > bArr.length - iJ) {
            throw n0.m();
        }
        if (i2 == 0) {
            bVar.c = j.b;
            return iJ;
        }
        bVar.c = j.p(bArr, iJ, i2);
        return iJ + i2;
    }

    static int d(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) throws n0 {
        int iJ = J(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw n0.g();
        }
        if (i4 > bArr.length - iJ) {
            throw n0.m();
        }
        if (i4 == 0) {
            jVar.add(j.b);
        } else {
            jVar.add(j.p(bArr, iJ, i4));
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
                throw n0.g();
            }
            if (i5 > bArr.length - iJ) {
                throw n0.m();
            }
            if (i5 == 0) {
                jVar.add(j.b);
            } else {
                jVar.add(j.p(bArr, iJ, i5));
                iJ += i5;
            }
        }
        return iJ;
    }

    static double e(byte[] bArr, int i) {
        return Double.longBitsToDouble(k(bArr, i));
    }

    static int f(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        r rVar = (r) jVar;
        rVar.f(e(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            rVar.f(e(bArr, iJ));
            i4 = iJ + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int g(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.d<?, ?> dVar, w2<y2, y2> w2Var, b bVar) throws IOException {
        int i4;
        int i5;
        f0<GeneratedMessageLite.c> f0Var = extendableMessage.extensions;
        int i6 = i >>> 3;
        if (dVar.b.isRepeated() && dVar.b.isPacked()) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    r rVar = new r();
                    int iT = t(bArr, i2, rVar, bVar);
                    f0Var.M(dVar.b, rVar);
                    return iT;
                case 2:
                    h0 h0Var = new h0();
                    int iW = w(bArr, i2, h0Var, bVar);
                    f0Var.M(dVar.b, h0Var);
                    return iW;
                case 3:
                case 4:
                    w0 w0Var = new w0();
                    int iA = A(bArr, i2, w0Var, bVar);
                    f0Var.M(dVar.b, w0Var);
                    return iA;
                case 5:
                case 6:
                    l0 l0Var = new l0();
                    int iZ = z(bArr, i2, l0Var, bVar);
                    f0Var.M(dVar.b, l0Var);
                    return iZ;
                case 7:
                case 8:
                    w0 w0Var2 = new w0();
                    int iV = v(bArr, i2, w0Var2, bVar);
                    f0Var.M(dVar.b, w0Var2);
                    return iV;
                case 9:
                case 10:
                    l0 l0Var2 = new l0();
                    int iU = u(bArr, i2, l0Var2, bVar);
                    f0Var.M(dVar.b, l0Var2);
                    return iU;
                case TYPE_MESSAGE_VALUE:
                    h hVar = new h();
                    int iS = s(bArr, i2, hVar, bVar);
                    f0Var.M(dVar.b, hVar);
                    return iS;
                case TYPE_BYTES_VALUE:
                    l0 l0Var3 = new l0();
                    int iX = x(bArr, i2, l0Var3, bVar);
                    f0Var.M(dVar.b, l0Var3);
                    return iX;
                case TYPE_UINT32_VALUE:
                    w0 w0Var3 = new w0();
                    int iY = y(bArr, i2, w0Var3, bVar);
                    f0Var.M(dVar.b, w0Var3);
                    return iY;
                case 14:
                    l0 l0Var4 = new l0();
                    int iZ2 = z(bArr, i2, l0Var4, bVar);
                    k2.z(extendableMessage, i6, l0Var4, dVar.b.c(), null, w2Var);
                    f0Var.M(dVar.b, l0Var4);
                    return iZ2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.b.getLiteType());
            }
        }
        Object objValueOf = null;
        if (dVar.a() == e3.b.ENUM) {
            i2 = J(bArr, i2, bVar);
            if (dVar.b.c().findValueByNumber(bVar.a) == null) {
                k2.K(extendableMessage, i6, bVar.a, null, w2Var);
                return i2;
            }
            objValueOf = Integer.valueOf(bVar.a);
        } else {
            switch (a.a[dVar.a().ordinal()]) {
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
                case 8:
                    i4 = i2;
                    objValueOf = Long.valueOf(k(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 9:
                case 10:
                    i5 = i2;
                    objValueOf = Integer.valueOf(i(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case TYPE_MESSAGE_VALUE:
                    i2 = M(bArr, i2, bVar);
                    objValueOf = Boolean.valueOf(bVar.b != 0);
                    break;
                case TYPE_BYTES_VALUE:
                    i2 = J(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(k.c(bVar.a));
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = M(bArr, i2, bVar);
                    objValueOf = Long.valueOf(k.d(bVar.b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case TYPE_SFIXED32_VALUE:
                    i2 = c(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case 16:
                    i2 = D(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case TYPE_SINT32_VALUE:
                    int i7 = (i6 << 3) | 4;
                    i2 i2VarD = b2.a().d(dVar.b().getClass());
                    if (dVar.d()) {
                        int iO = o(i2VarD, bArr, i2, i3, i7, bVar);
                        f0Var.g(dVar.b, bVar.c);
                        return iO;
                    }
                    Object objR = f0Var.r(dVar.b);
                    if (objR == null) {
                        objR = i2VarD.newInstance();
                        f0Var.M(dVar.b, objR);
                    }
                    return O(objR, i2VarD, bArr, i2, i3, i7, bVar);
                case TYPE_SINT64_VALUE:
                    i2 i2VarD2 = b2.a().d(dVar.b().getClass());
                    if (dVar.d()) {
                        int iQ = q(i2VarD2, bArr, i2, i3, bVar);
                        f0Var.g(dVar.b, bVar.c);
                        return iQ;
                    }
                    Object objR2 = f0Var.r(dVar.b);
                    if (objR2 == null) {
                        objR2 = i2VarD2.newInstance();
                        f0Var.M(dVar.b, objR2);
                    }
                    return P(objR2, i2VarD2, bArr, i2, i3, bVar);
            }
        }
        if (dVar.d()) {
            f0Var.g(dVar.b, objValueOf);
            return i2;
        }
        f0Var.M(dVar.b, objValueOf);
        return i2;
    }

    static int h(int i, byte[] bArr, int i2, int i3, Object obj, k1 k1Var, w2<y2, y2> w2Var, b bVar) throws IOException {
        GeneratedMessageLite.d dVarA = bVar.d.a(k1Var, i >>> 3);
        if (dVarA == null) {
            return H(i, bArr, i2, i3, p1.u(obj), bVar);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.a();
        return g(i, bArr, i2, i3, extendableMessage, dVarA, w2Var, bVar);
    }

    static int i(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int j(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        l0 l0Var = (l0) jVar;
        l0Var.addInt(i(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            l0Var.addInt(i(bArr, iJ));
            i4 = iJ + 4;
        }
        return i4;
    }

    static long k(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int l(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        w0 w0Var = (w0) jVar;
        w0Var.g(k(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            w0Var.g(k(bArr, iJ));
            i4 = iJ + 8;
        }
        return i4;
    }

    static float m(byte[] bArr, int i) {
        return Float.intBitsToFloat(i(bArr, i));
    }

    static int n(int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) {
        h0 h0Var = (h0) jVar;
        h0Var.f(m(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iJ = J(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            h0Var.f(m(bArr, iJ));
            i4 = iJ + 4;
        }
        return i4;
    }

    static int o(i2 i2Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        Object objNewInstance = i2Var.newInstance();
        int iO = O(objNewInstance, i2Var, bArr, i, i2, i3, bVar);
        i2Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iO;
    }

    static int p(i2 i2Var, int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iO = o(i2Var, bArr, i2, i3, i4, bVar);
        jVar.add(bVar.c);
        while (iO < i3) {
            int iJ = J(bArr, iO, bVar);
            if (i != bVar.a) {
                break;
            }
            iO = o(i2Var, bArr, iJ, i3, i4, bVar);
            jVar.add(bVar.c);
        }
        return iO;
    }

    static int q(i2 i2Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        Object objNewInstance = i2Var.newInstance();
        int iP = P(objNewInstance, i2Var, bArr, i, i2, bVar);
        i2Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iP;
    }

    static int r(i2<?> i2Var, int i, byte[] bArr, int i2, int i3, m0.j<?> jVar, b bVar) throws IOException {
        int iQ = q(i2Var, bArr, i2, i3, bVar);
        jVar.add(bVar.c);
        while (iQ < i3) {
            int iJ = J(bArr, iQ, bVar);
            if (i != bVar.a) {
                break;
            }
            iQ = q(i2Var, bArr, iJ, i3, bVar);
            jVar.add(bVar.c);
        }
        return iQ;
    }

    static int s(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        h hVar = (h) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            hVar.g(bVar.b != 0);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int t(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        r rVar = (r) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            rVar.f(e(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int u(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        l0 l0Var = (l0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            l0Var.addInt(i(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int v(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        w0 w0Var = (w0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            w0Var.g(k(bArr, iJ));
            iJ += 8;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int w(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        h0 h0Var = (h0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            h0Var.f(m(bArr, iJ));
            iJ += 4;
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int x(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        l0 l0Var = (l0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = J(bArr, iJ, bVar);
            l0Var.addInt(k.c(bVar.a));
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int y(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        w0 w0Var = (w0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = M(bArr, iJ, bVar);
            w0Var.g(k.d(bVar.b));
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }

    static int z(byte[] bArr, int i, m0.j<?> jVar, b bVar) throws IOException {
        l0 l0Var = (l0) jVar;
        int iJ = J(bArr, i, bVar);
        int i2 = bVar.a + iJ;
        while (iJ < i2) {
            iJ = J(bArr, iJ, bVar);
            l0Var.addInt(bVar.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw n0.m();
    }
}
