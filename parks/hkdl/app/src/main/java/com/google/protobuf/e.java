package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class e {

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

        b(p pVar) {
            pVar.getClass();
            this.d = pVar;
        }
    }

    static int A(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        int I = I(bArr, i2, bVar);
        yVar.e(i.b(bVar.a));
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.a) {
                break;
            }
            I = I(bArr, I2, bVar);
            yVar.e(i.b(bVar.a));
        }
        return I;
    }

    static int B(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        h0 h0Var = (h0) iVar;
        int iL = L(bArr, i2, bVar);
        h0Var.f(i.c(bVar.b));
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.a) {
                break;
            }
            iL = L(bArr, I, bVar);
            h0Var.f(i.c(bVar.b));
        }
        return iL;
    }

    static int C(byte[] bArr, int i, b bVar) throws a0 {
        int I = I(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw a0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return I;
        }
        bVar.c = new String(bArr, I, i2, z.b);
        return I + i2;
    }

    static int D(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) throws a0 {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw a0.g();
        }
        if (i4 == 0) {
            iVar.add("");
        } else {
            iVar.add(new String(bArr, I, i4, z.b));
            I += i4;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i5 = bVar.a;
            if (i5 < 0) {
                throw a0.g();
            }
            if (i5 == 0) {
                iVar.add("");
            } else {
                iVar.add(new String(bArr, I, i5, z.b));
                I += i5;
            }
        }
        return I;
    }

    static int E(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) throws a0 {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw a0.g();
        }
        if (i4 == 0) {
            iVar.add("");
        } else {
            int i5 = I + i4;
            if (!r1.n(bArr, I, i5)) {
                throw a0.d();
            }
            iVar.add(new String(bArr, I, i4, z.b));
            I = i5;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i6 = bVar.a;
            if (i6 < 0) {
                throw a0.g();
            }
            if (i6 == 0) {
                iVar.add("");
            } else {
                int i7 = I + i6;
                if (!r1.n(bArr, I, i7)) {
                    throw a0.d();
                }
                iVar.add(new String(bArr, I, i6, z.b));
                I = i7;
            }
        }
        return I;
    }

    static int F(byte[] bArr, int i, b bVar) throws a0 {
        int I = I(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw a0.g();
        }
        if (i2 == 0) {
            bVar.c = "";
            return I;
        }
        bVar.c = r1.e(bArr, I, i2);
        return I + i2;
    }

    static int G(int i, byte[] bArr, int i2, int i3, n1 n1Var, b bVar) throws a0 {
        if (s1.a(i) == 0) {
            throw a0.c();
        }
        int iB = s1.b(i);
        if (iB == 0) {
            int iL = L(bArr, i2, bVar);
            n1Var.n(i, Long.valueOf(bVar.b));
            return iL;
        }
        if (iB == 1) {
            n1Var.n(i, Long.valueOf(j(bArr, i2)));
            return i2 + 8;
        }
        if (iB == 2) {
            int I = I(bArr, i2, bVar);
            int i4 = bVar.a;
            if (i4 < 0) {
                throw a0.g();
            }
            if (i4 > bArr.length - I) {
                throw a0.m();
            }
            if (i4 == 0) {
                n1Var.n(i, h.b);
            } else {
                n1Var.n(i, h.h(bArr, I, i4));
            }
            return I + i4;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw a0.c();
            }
            n1Var.n(i, Integer.valueOf(h(bArr, i2)));
            return i2 + 4;
        }
        n1 n1VarK = n1.k();
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            int I2 = I(bArr, i2, bVar);
            i6 = bVar.a;
            if (i6 == i5) {
                i2 = I2;
                break;
            }
            i2 = G(i6, bArr, I2, i3, n1VarK, bVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw a0.h();
        }
        n1Var.n(i, n1VarK);
        return i2;
    }

    static int H(int i, byte[] bArr, int i2, b bVar) {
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

    static int I(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return H(b2, bArr, i2, bVar);
        }
        bVar.a = b2;
        return i2;
    }

    static int J(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        int I = I(bArr, i2, bVar);
        yVar.e(bVar.a);
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.a) {
                break;
            }
            I = I(bArr, I2, bVar);
            yVar.e(bVar.a);
        }
        return I;
    }

    static int K(long j, byte[] bArr, int i, b bVar) {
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

    static int L(byte[] bArr, int i, b bVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j < 0) {
            return K(j, bArr, i2, bVar);
        }
        bVar.b = j;
        return i2;
    }

    static int M(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        h0 h0Var = (h0) iVar;
        int iL = L(bArr, i2, bVar);
        h0Var.f(bVar.b);
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.a) {
                break;
            }
            iL = L(bArr, I, bVar);
            h0Var.f(bVar.b);
        }
        return iL;
    }

    static int N(Object obj, f1 f1Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        int iE0 = ((t0) f1Var).e0(obj, bArr, i, i2, i3, bVar);
        bVar.c = obj;
        return iE0;
    }

    static int O(Object obj, f1 f1Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        int iH = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iH = H(i3, bArr, iH, bVar);
            i3 = bVar.a;
        }
        int i4 = iH;
        if (i3 < 0 || i3 > i2 - i4) {
            throw a0.m();
        }
        int i5 = i4 + i3;
        f1Var.f(obj, bArr, i4, i5, bVar);
        bVar.c = obj;
        return i5;
    }

    static int P(int i, byte[] bArr, int i2, int i3, b bVar) throws a0 {
        if (s1.a(i) == 0) {
            throw a0.c();
        }
        int iB = s1.b(i);
        if (iB == 0) {
            return L(bArr, i2, bVar);
        }
        if (iB == 1) {
            return i2 + 8;
        }
        if (iB == 2) {
            return I(bArr, i2, bVar) + bVar.a;
        }
        if (iB != 3) {
            if (iB == 5) {
                return i2 + 4;
            }
            throw a0.c();
        }
        int i4 = (i & (-8)) | 4;
        int i5 = 0;
        while (i2 < i3) {
            i2 = I(bArr, i2, bVar);
            i5 = bVar.a;
            if (i5 == i4) {
                break;
            }
            i2 = P(i5, bArr, i2, i3, bVar);
        }
        if (i2 > i3 || i5 != i4) {
            throw a0.h();
        }
        return i2;
    }

    static int a(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        f fVar = (f) iVar;
        int iL = L(bArr, i2, bVar);
        fVar.f(bVar.b != 0);
        while (iL < i3) {
            int I = I(bArr, iL, bVar);
            if (i != bVar.a) {
                break;
            }
            iL = L(bArr, I, bVar);
            fVar.f(bVar.b != 0);
        }
        return iL;
    }

    static int b(byte[] bArr, int i, b bVar) throws a0 {
        int I = I(bArr, i, bVar);
        int i2 = bVar.a;
        if (i2 < 0) {
            throw a0.g();
        }
        if (i2 > bArr.length - I) {
            throw a0.m();
        }
        if (i2 == 0) {
            bVar.c = h.b;
            return I;
        }
        bVar.c = h.h(bArr, I, i2);
        return I + i2;
    }

    static int c(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) throws a0 {
        int I = I(bArr, i2, bVar);
        int i4 = bVar.a;
        if (i4 < 0) {
            throw a0.g();
        }
        if (i4 > bArr.length - I) {
            throw a0.m();
        }
        if (i4 == 0) {
            iVar.add(h.b);
        } else {
            iVar.add(h.h(bArr, I, i4));
            I += i4;
        }
        while (I < i3) {
            int I2 = I(bArr, I, bVar);
            if (i != bVar.a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i5 = bVar.a;
            if (i5 < 0) {
                throw a0.g();
            }
            if (i5 > bArr.length - I) {
                throw a0.m();
            }
            if (i5 == 0) {
                iVar.add(h.b);
            } else {
                iVar.add(h.h(bArr, I, i5));
                I += i5;
            }
        }
        return I;
    }

    static double d(byte[] bArr, int i) {
        return Double.longBitsToDouble(j(bArr, i));
    }

    static int e(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        m mVar = (m) iVar;
        mVar.e(d(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            mVar.e(d(bArr, I));
            i4 = I + 8;
        }
        return i4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int f(int i, byte[] bArr, int i2, int i3, GeneratedMessageLite.ExtendableMessage<?, ?> extendableMessage, GeneratedMessageLite.d<?, ?> dVar, m1<n1, n1> m1Var, b bVar) throws IOException {
        int i4;
        int i5;
        u<GeneratedMessageLite.c> uVar = extendableMessage.extensions;
        int i6 = i >>> 3;
        if (dVar.b.isRepeated() && dVar.b.isPacked()) {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    m mVar = new m();
                    int iS = s(bArr, i2, mVar, bVar);
                    uVar.y(dVar.b, mVar);
                    return iS;
                case 2:
                    w wVar = new w();
                    int iV = v(bArr, i2, wVar, bVar);
                    uVar.y(dVar.b, wVar);
                    return iV;
                case 3:
                case 4:
                    h0 h0Var = new h0();
                    int iZ = z(bArr, i2, h0Var, bVar);
                    uVar.y(dVar.b, h0Var);
                    return iZ;
                case 5:
                case 6:
                    y yVar = new y();
                    int iY = y(bArr, i2, yVar, bVar);
                    uVar.y(dVar.b, yVar);
                    return iY;
                case 7:
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    h0 h0Var2 = new h0();
                    int iU = u(bArr, i2, h0Var2, bVar);
                    uVar.y(dVar.b, h0Var2);
                    return iU;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    y yVar2 = new y();
                    int iT = t(bArr, i2, yVar2, bVar);
                    uVar.y(dVar.b, yVar2);
                    return iT;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    f fVar = new f();
                    int iR = r(bArr, i2, fVar, bVar);
                    uVar.y(dVar.b, fVar);
                    return iR;
                case 12:
                    y yVar3 = new y();
                    int iW = w(bArr, i2, yVar3, bVar);
                    uVar.y(dVar.b, yVar3);
                    return iW;
                case 13:
                    h0 h0Var3 = new h0();
                    int iX = x(bArr, i2, h0Var3, bVar);
                    uVar.y(dVar.b, h0Var3);
                    return iX;
                case 14:
                    y yVar4 = new y();
                    int iY2 = y(bArr, i2, yVar4, bVar);
                    h1.z(extendableMessage, i6, yVar4, dVar.b.c(), null, m1Var);
                    uVar.y(dVar.b, yVar4);
                    return iY2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + dVar.b.getLiteType());
            }
        }
        Object objValueOf = null;
        if (dVar.a() == s1.b.ENUM) {
            i2 = I(bArr, i2, bVar);
            if (dVar.b.c().findValueByNumber(bVar.a) == null) {
                h1.L(extendableMessage, i6, bVar.a, null, m1Var);
                return i2;
            }
            objValueOf = Integer.valueOf(bVar.a);
        } else {
            switch (a.a[dVar.a().ordinal()]) {
                case 1:
                    i4 = i2;
                    objValueOf = Double.valueOf(d(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case 2:
                    i5 = i2;
                    objValueOf = Float.valueOf(l(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case 3:
                case 4:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Long.valueOf(bVar.b);
                    break;
                case 5:
                case 6:
                    i2 = I(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(bVar.a);
                    break;
                case 7:
                case Field.PACKED_FIELD_NUMBER /* 8 */:
                    i4 = i2;
                    objValueOf = Long.valueOf(j(bArr, i4));
                    i2 = i4 + 8;
                    break;
                case Field.OPTIONS_FIELD_NUMBER /* 9 */:
                case Field.JSON_NAME_FIELD_NUMBER /* 10 */:
                    i5 = i2;
                    objValueOf = Integer.valueOf(h(bArr, i5));
                    i2 = i5 + 4;
                    break;
                case Field.DEFAULT_VALUE_FIELD_NUMBER /* 11 */:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Boolean.valueOf(bVar.b != 0);
                    break;
                case 12:
                    i2 = I(bArr, i2, bVar);
                    objValueOf = Integer.valueOf(i.b(bVar.a));
                    break;
                case 13:
                    i2 = L(bArr, i2, bVar);
                    objValueOf = Long.valueOf(i.c(bVar.b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = b(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case 16:
                    i2 = C(bArr, i2, bVar);
                    objValueOf = bVar.c;
                    break;
                case 17:
                    int i7 = (i6 << 3) | 4;
                    f1 f1VarC = b1.a().c(dVar.b().getClass());
                    if (dVar.d()) {
                        int iN = n(f1VarC, bArr, i2, i3, i7, bVar);
                        uVar.a(dVar.b, bVar.c);
                        return iN;
                    }
                    Object objI = uVar.i(dVar.b);
                    if (objI == null) {
                        objI = f1VarC.newInstance();
                        uVar.y(dVar.b, objI);
                    }
                    return N(objI, f1VarC, bArr, i2, i3, i7, bVar);
                case 18:
                    f1 f1VarC2 = b1.a().c(dVar.b().getClass());
                    if (dVar.d()) {
                        int iP = p(f1VarC2, bArr, i2, i3, bVar);
                        uVar.a(dVar.b, bVar.c);
                        return iP;
                    }
                    Object objI2 = uVar.i(dVar.b);
                    if (objI2 == null) {
                        objI2 = f1VarC2.newInstance();
                        uVar.y(dVar.b, objI2);
                    }
                    return O(objI2, f1VarC2, bArr, i2, i3, bVar);
            }
        }
        if (dVar.d()) {
            uVar.a(dVar.b, objValueOf);
            return i2;
        }
        uVar.y(dVar.b, objValueOf);
        return i2;
    }

    static int g(int i, byte[] bArr, int i2, int i3, Object obj, q0 q0Var, m1<n1, n1> m1Var, b bVar) throws IOException {
        GeneratedMessageLite.d dVarA = bVar.d.a(q0Var, i >>> 3);
        if (dVarA == null) {
            return G(i, bArr, i2, i3, t0.u(obj), bVar);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.a();
        return f(i, bArr, i2, i3, extendableMessage, dVarA, m1Var, bVar);
    }

    static int h(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int i(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        y yVar = (y) iVar;
        yVar.e(h(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            yVar.e(h(bArr, I));
            i4 = I + 4;
        }
        return i4;
    }

    static long j(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int k(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        h0 h0Var = (h0) iVar;
        h0Var.f(j(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            h0Var.f(j(bArr, I));
            i4 = I + 8;
        }
        return i4;
    }

    static float l(byte[] bArr, int i) {
        return Float.intBitsToFloat(h(bArr, i));
    }

    static int m(int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) {
        w wVar = (w) iVar;
        wVar.e(l(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int I = I(bArr, i4, bVar);
            if (i != bVar.a) {
                break;
            }
            wVar.e(l(bArr, I));
            i4 = I + 4;
        }
        return i4;
    }

    static int n(f1 f1Var, byte[] bArr, int i, int i2, int i3, b bVar) throws IOException {
        Object objNewInstance = f1Var.newInstance();
        int iN = N(objNewInstance, f1Var, bArr, i, i2, i3, bVar);
        f1Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iN;
    }

    static int o(f1 f1Var, int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iN = n(f1Var, bArr, i2, i3, i4, bVar);
        iVar.add(bVar.c);
        while (iN < i3) {
            int I = I(bArr, iN, bVar);
            if (i != bVar.a) {
                break;
            }
            iN = n(f1Var, bArr, I, i3, i4, bVar);
            iVar.add(bVar.c);
        }
        return iN;
    }

    static int p(f1 f1Var, byte[] bArr, int i, int i2, b bVar) throws IOException {
        Object objNewInstance = f1Var.newInstance();
        int iO = O(objNewInstance, f1Var, bArr, i, i2, bVar);
        f1Var.c(objNewInstance);
        bVar.c = objNewInstance;
        return iO;
    }

    static int q(f1<?> f1Var, int i, byte[] bArr, int i2, int i3, z.i<?> iVar, b bVar) throws IOException {
        int iP = p(f1Var, bArr, i2, i3, bVar);
        iVar.add(bVar.c);
        while (iP < i3) {
            int I = I(bArr, iP, bVar);
            if (i != bVar.a) {
                break;
            }
            iP = p(f1Var, bArr, I, i3, bVar);
            iVar.add(bVar.c);
        }
        return iP;
    }

    static int r(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        f fVar = (f) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            fVar.f(bVar.b != 0);
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int s(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        m mVar = (m) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            mVar.e(d(bArr, I));
            I += 8;
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int t(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            yVar.e(h(bArr, I));
            I += 4;
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int u(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        h0 h0Var = (h0) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            h0Var.f(j(bArr, I));
            I += 8;
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int v(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        w wVar = (w) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            wVar.e(l(bArr, I));
            I += 4;
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int w(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            I = I(bArr, I, bVar);
            yVar.e(i.b(bVar.a));
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int x(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        h0 h0Var = (h0) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            h0Var.f(i.c(bVar.b));
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int y(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        y yVar = (y) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            I = I(bArr, I, bVar);
            yVar.e(bVar.a);
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }

    static int z(byte[] bArr, int i, z.i<?> iVar, b bVar) throws IOException {
        h0 h0Var = (h0) iVar;
        int I = I(bArr, i, bVar);
        int i2 = bVar.a + I;
        while (I < i2) {
            I = L(bArr, I, bVar);
            h0Var.f(bVar.b);
        }
        if (I == i2) {
            return I;
        }
        throw a0.m();
    }
}
