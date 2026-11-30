package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class zf0 {
    public static int A(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        ck1 ck1Var = (ck1) b75Var;
        ck1Var.e(Float.intBitsToFloat(m(bArr, i2)));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iE = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            ck1Var.e(Float.intBitsToFloat(m(bArr, iE)));
            i4 = iE + 4;
        }
        return i4;
    }

    public static int B(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        q61 q61Var = (q61) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            int i3 = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
                iV = i3;
            } else {
                iV = e(b, bArr, i3, b60Var);
            }
            q61Var.e(jr3.d(b60Var.a));
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int C(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        q61 q61Var = (q61) b75Var;
        int iV = v(bArr, i2, b60Var);
        q61Var.e(jr3.d(b60Var.a));
        while (iV < i3) {
            int iE = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iV = iE + 1;
            byte b2 = bArr[iE];
            if (b2 >= 0) {
                b60Var.a = b2;
            } else {
                iV = e(b2, bArr, iV, b60Var);
            }
            q61Var.e(jr3.d(b60Var.a));
        }
        return iV;
    }

    public static int D(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        a31 a31Var = (a31) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            iV = y(bArr, iV, b60Var);
            a31Var.e(jr3.b(b60Var.b));
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int E(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        a31 a31Var = (a31) b75Var;
        int iY = y(bArr, i2, b60Var);
        a31Var.e(jr3.b(b60Var.b));
        while (iY < i3) {
            int iE = iY + 1;
            byte b = bArr[iY];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iY = y(bArr, iE, b60Var);
            a31Var.e(jr3.b(b60Var.b));
        }
        return iY;
    }

    public static int F(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        q61 q61Var = (q61) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            int i3 = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
                iV = i3;
            } else {
                iV = e(b, bArr, i3, b60Var);
            }
            q61Var.e(b60Var.a);
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int G(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) throws hr1 {
        int iV = v(bArr, i2, b60Var);
        int i4 = b60Var.a;
        if (i4 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 == 0) {
            b75Var.add(Utils.Str.EMPTY_STRING);
        } else {
            b75Var.add(new String(bArr, iV, i4, bh5.a));
            iV += i4;
        }
        while (iV < i3) {
            int iE = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iV = iE + 1;
            byte b2 = bArr[iE];
            if (b2 >= 0) {
                b60Var.a = b2;
            } else {
                iV = e(b2, bArr, iV, b60Var);
            }
            int i5 = b60Var.a;
            if (i5 < 0) {
                throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 == 0) {
                b75Var.add(Utils.Str.EMPTY_STRING);
            } else {
                b75Var.add(new String(bArr, iV, i5, bh5.a));
                iV += i5;
            }
        }
        return iV;
    }

    public static int H(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        a31 a31Var = (a31) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            iV = y(bArr, iV, b60Var);
            a31Var.e(b60Var.b);
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int I(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) throws hr1 {
        int iV = v(bArr, i2, b60Var);
        int i4 = b60Var.a;
        if (i4 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 == 0) {
            b75Var.add(Utils.Str.EMPTY_STRING);
        } else {
            int i5 = iV + i4;
            if (pk2.a.c(bArr, iV, i5) != 0) {
                throw new hr1("Protocol message had invalid UTF-8.");
            }
            b75Var.add(new String(bArr, iV, i4, bh5.a));
            iV = i5;
        }
        while (iV < i3) {
            int iE = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iV = iE + 1;
            byte b2 = bArr[iE];
            if (b2 >= 0) {
                b60Var.a = b2;
            } else {
                iV = e(b2, bArr, iV, b60Var);
            }
            int i6 = b60Var.a;
            if (i6 < 0) {
                throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i6 == 0) {
                b75Var.add(Utils.Str.EMPTY_STRING);
            } else {
                int i7 = iV + i6;
                if (pk2.a.c(bArr, iV, i7) != 0) {
                    throw new hr1("Protocol message had invalid UTF-8.");
                }
                b75Var.add(new String(bArr, iV, i6, bh5.a));
                iV = i7;
            }
        }
        return iV;
    }

    public static int J(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        q61 q61Var = (q61) b75Var;
        int iV = v(bArr, i2, b60Var);
        q61Var.e(b60Var.a);
        while (iV < i3) {
            int iE = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iV = iE + 1;
            byte b2 = bArr[iE];
            if (b2 >= 0) {
                b60Var.a = b2;
            } else {
                iV = e(b2, bArr, iV, b60Var);
            }
            q61Var.e(b60Var.a);
        }
        return iV;
    }

    public static int K(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        a31 a31Var = (a31) b75Var;
        int iY = y(bArr, i2, b60Var);
        a31Var.e(b60Var.b);
        while (iY < i3) {
            int iE = iY + 1;
            byte b = bArr[iY];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iY = y(bArr, iE, b60Var);
            a31Var.e(b60Var.b);
        }
        return iY;
    }

    public static double a(byte[] bArr, int i) {
        return Double.longBitsToDouble(s(bArr, i));
    }

    public static int b(int i, byte[] bArr, int i2, int i3, b60 b60Var) throws hr1 {
        if ((i >>> 3) == 0) {
            throw new hr1("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return y(bArr, i2, b60Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return v(bArr, i2, b60Var) + b60Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new hr1("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = v(bArr, i2, b60Var);
            i6 = b60Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = b(i6, bArr, i2, i3, b60Var);
        }
        if (i2 > i3 || i6 != i5) {
            throw new hr1("Failed to parse the message.");
        }
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, du2 du2Var, b60 b60Var) throws hr1 {
        if ((i >>> 3) == 0) {
            throw new hr1("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iY = y(bArr, i2, b60Var);
            du2Var.d(i, Long.valueOf(b60Var.b));
            return iY;
        }
        if (i4 == 1) {
            du2Var.d(i, Long.valueOf(s(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iV = v(bArr, i2, b60Var);
            int i5 = b60Var.a;
            if (i5 < 0) {
                throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iV) {
                throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                du2Var.d(i, cy3.b);
            } else {
                cy3.a(iV, iV + i5, bArr.length);
                du2Var.d(i, new a33(cy3.c.a(bArr, iV, i5)));
            }
            return iV + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new hr1("Protocol message contained an invalid tag (zero).");
            }
            du2Var.d(i, Integer.valueOf(m(bArr, i2)));
            return i2 + 4;
        }
        du2 du2VarF = du2.f();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iV2 = v(bArr, i2, b60Var);
            int i8 = b60Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iV2;
                break;
            }
            i2 = c(i8, bArr, iV2, i3, du2VarF, b60Var);
            i7 = i8;
        }
        if (i2 > i3 || i7 != i6) {
            throw new hr1("Failed to parse the message.");
        }
        du2Var.d(i, du2VarF);
        return i2;
    }

    public static int d(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        gu0 gu0Var = (gu0) b75Var;
        int iY = y(bArr, i2, b60Var);
        gu0Var.e(b60Var.b != 0);
        while (iY < i3) {
            int iE = iY + 1;
            byte b = bArr[iY];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iY = y(bArr, iE, b60Var);
            gu0Var.e(b60Var.b != 0);
        }
        return iY;
    }

    public static int e(int i, byte[] bArr, int i2, b60 b60Var) {
        int i3 = i & n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            b60Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & ByteCompanionObject.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            b60Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & ByteCompanionObject.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            b60Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & ByteCompanionObject.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            b60Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & ByteCompanionObject.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                b60Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int f(f32 f32Var, int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        int i4 = (i & (-8)) | 4;
        sm1 sm1VarA = f32Var.a();
        m06 m06Var = (m06) f32Var;
        int iN = m06Var.n(sm1VarA, bArr, i2, i3, i4, b60Var);
        b60Var.c = sm1VarA;
        f32Var.b(sm1VarA);
        b60Var.c = sm1VarA;
        b75Var.add(sm1VarA);
        while (iN < i3) {
            int iV = v(bArr, iN, b60Var);
            if (i != b60Var.a) {
                break;
            }
            sm1 sm1VarA2 = f32Var.a();
            iN = m06Var.n(sm1VarA2, bArr, iV, i3, i4, b60Var);
            b60Var.c = sm1VarA2;
            f32Var.b(sm1VarA2);
            b60Var.c = sm1VarA2;
            b75Var.add(sm1VarA2);
        }
        return iN;
    }

    public static int g(Object obj, f32 f32Var, byte[] bArr, int i, int i2, int i3, b60 b60Var) {
        int iN = ((m06) f32Var).n(obj, bArr, i, i2, i3, b60Var);
        b60Var.c = obj;
        return iN;
    }

    public static int h(Object obj, f32 f32Var, byte[] bArr, int i, int i2, b60 b60Var) throws hr1 {
        int iE = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iE = e(i3, bArr, iE, b60Var);
            i3 = b60Var.a;
        }
        int i4 = iE;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = i4 + i3;
        f32Var.h(obj, bArr, i4, i5, b60Var);
        b60Var.c = obj;
        return i5;
    }

    public static int i(byte[] bArr, int i, b60 b60Var) throws hr1 {
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a;
        if (i2 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iV) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            b60Var.c = cy3.b;
            return iV;
        }
        int i3 = iV + i2;
        cy3.a(iV, i3, bArr.length);
        b60Var.c = new a33(cy3.c.a(bArr, iV, i2));
        return i3;
    }

    public static int j(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        gu0 gu0Var = (gu0) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            iV = y(bArr, iV, b60Var);
            gu0Var.e(b60Var.b != 0);
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int k(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) throws hr1 {
        int iV = v(bArr, i2, b60Var);
        int i4 = b60Var.a;
        if (i4 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 > bArr.length - iV) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            b75Var.add(cy3.b);
        } else {
            int i5 = iV + i4;
            cy3.a(iV, i5, bArr.length);
            b75Var.add(new a33(cy3.c.a(bArr, iV, i4)));
            iV = i5;
        }
        while (iV < i3) {
            int iE = iV + 1;
            byte b = bArr[iV];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            iV = iE + 1;
            byte b2 = bArr[iE];
            if (b2 >= 0) {
                b60Var.a = b2;
            } else {
                iV = e(b2, bArr, iV, b60Var);
            }
            int i6 = b60Var.a;
            if (i6 < 0) {
                throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i6 > bArr.length - iV) {
                throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i6 == 0) {
                b75Var.add(cy3.b);
            } else {
                int i7 = iV + i6;
                cy3.a(iV, i7, bArr.length);
                b75Var.add(new a33(cy3.c.a(bArr, iV, i6)));
                iV = i7;
            }
        }
        return iV;
    }

    public static int l(f32 f32Var, int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) throws hr1 {
        sm1 sm1VarA = f32Var.a();
        f32 f32Var2 = f32Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        b60 b60Var2 = b60Var;
        int iH = h(sm1VarA, f32Var2, bArr2, i2, i4, b60Var2);
        f32Var2.b(sm1VarA);
        b60Var2.c = sm1VarA;
        b75Var.add(sm1VarA);
        while (iH < i4) {
            int iE = iH + 1;
            byte b = bArr2[iH];
            if (b >= 0) {
                b60Var2.a = b;
            } else {
                iE = e(b, bArr2, iE, b60Var2);
            }
            if (i != b60Var2.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            f32 f32Var3 = f32Var2;
            sm1 sm1VarA2 = f32Var3.a();
            b60 b60Var3 = b60Var2;
            int i5 = i4;
            iH = h(sm1VarA2, f32Var3, bArr3, iE, i5, b60Var3);
            f32Var2 = f32Var3;
            bArr2 = bArr3;
            i4 = i5;
            b60Var2 = b60Var3;
            f32Var2.b(sm1VarA2);
            b60Var2.c = sm1VarA2;
            b75Var.add(sm1VarA2);
        }
        return iH;
    }

    public static int m(byte[] bArr, int i) {
        return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
    }

    public static int n(byte[] bArr, int i, b60 b60Var) throws hr1 {
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a;
        if (i2 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            b60Var.c = Utils.Str.EMPTY_STRING;
            return iV;
        }
        b60Var.c = new String(bArr, iV, i2, bh5.a);
        return iV + i2;
    }

    public static int o(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        xq1 xq1Var = (xq1) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            xq1Var.e(Double.longBitsToDouble(s(bArr, iV)));
            iV += 8;
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int p(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        xq1 xq1Var = (xq1) b75Var;
        xq1Var.e(Double.longBitsToDouble(s(bArr, i2)));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iE = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            xq1Var.e(Double.longBitsToDouble(s(bArr, iE)));
            i4 = iE + 8;
        }
        return i4;
    }

    public static int q(byte[] bArr, int i, b60 b60Var) throws hr1 {
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a;
        if (i2 < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            b60Var.c = Utils.Str.EMPTY_STRING;
            return iV;
        }
        b60Var.c = pk2.a.b(bArr, iV, i2);
        return iV + i2;
    }

    public static int r(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        q61 q61Var = (q61) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            q61Var.e(m(bArr, iV));
            iV += 4;
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static long s(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static float t(byte[] bArr, int i) {
        return Float.intBitsToFloat(m(bArr, i));
    }

    public static int u(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        q61 q61Var = (q61) b75Var;
        q61Var.e(m(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iE = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            q61Var.e(m(bArr, iE));
            i4 = iE + 4;
        }
        return i4;
    }

    public static int v(byte[] bArr, int i, b60 b60Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return e(b, bArr, i2, b60Var);
        }
        b60Var.a = b;
        return i2;
    }

    public static int w(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        a31 a31Var = (a31) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            a31Var.e(s(bArr, iV));
            iV += 8;
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int x(int i, byte[] bArr, int i2, int i3, b75 b75Var, b60 b60Var) {
        a31 a31Var = (a31) b75Var;
        a31Var.e(s(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iE = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                b60Var.a = b;
            } else {
                iE = e(b, bArr, iE, b60Var);
            }
            if (i != b60Var.a) {
                break;
            }
            a31Var.e(s(bArr, iE));
            i4 = iE + 8;
        }
        return i4;
    }

    public static int y(byte[] bArr, int i, b60 b60Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            b60Var.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & ByteCompanionObject.MAX_VALUE)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & ByteCompanionObject.MAX_VALUE)) << i4;
            b = b2;
            i3 = i5;
        }
        b60Var.b = j2;
        return i3;
    }

    public static int z(byte[] bArr, int i, b75 b75Var, b60 b60Var) throws hr1 {
        ck1 ck1Var = (ck1) b75Var;
        int iV = v(bArr, i, b60Var);
        int i2 = b60Var.a + iV;
        while (iV < i2) {
            ck1Var.e(Float.intBitsToFloat(m(bArr, iV)));
            iV += 4;
        }
        if (iV == i2) {
            return iV;
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
