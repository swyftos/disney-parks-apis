package com.snap.camerakit.internal;

import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sw2 {
    public final byte[] a;
    public int b;
    public int c;
    public int e;
    public int g;
    public int f = IntCompanionObject.MAX_VALUE;
    public int d = 0;

    public sw2(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public final int a() {
        int i = this.f;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.d;
    }

    public final int b(int i) throws k12 {
        if (i < 0) {
            throw new k12("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = i + this.d;
        int i3 = this.f;
        if (i2 > i3) {
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f = i2;
        q();
        return i3;
    }

    public final void c(dx2 dx2Var) throws k12 {
        int iM = m();
        if (this.g >= 64) {
            throw new k12("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iB = b(iM);
        this.g++;
        dx2Var.b(this);
        if (this.e != 0) {
            throw new k12("Protocol message end-group tag did not match expected tag.");
        }
        this.g--;
        this.f = iB;
        q();
    }

    public final boolean d() {
        return m() != 0;
    }

    public final byte[] e(int i) throws k12 {
        if (i < 0) {
            throw new k12("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.d;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 > i4) {
            k(i4 - i2);
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i > this.b - i2) {
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.a, i2, bArr, 0, i);
        this.d += i;
        return bArr;
    }

    public final void f(int i) {
        if (i > this.d) {
            StringBuilder sbA = k71.a("Position ", i, " is beyond current ");
            sbA.append(this.d);
            throw new IllegalArgumentException(sbA.toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(ue5.a(i, "Bad position "));
        }
        this.d = i;
    }

    public final byte[] g() throws k12 {
        int iM = m();
        int i = this.b;
        int i2 = this.d;
        if (iM > i - i2 || iM <= 0) {
            return iM == 0 ? vr5.c : e(iM);
        }
        byte[] bArr = new byte[iM];
        System.arraycopy(this.a, i2, bArr, 0, iM);
        this.d += iM;
        return bArr;
    }

    public final byte h() throws k12 {
        int i = this.d;
        if (i == this.b) {
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.a;
        this.d = i + 1;
        return bArr[i];
    }

    public final boolean i(int i) {
        int iP;
        int i2 = i & 7;
        if (i2 == 0) {
            m();
            return true;
        }
        if (i2 == 1) {
            l();
            return true;
        }
        if (i2 == 2) {
            k(m());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw new k12("Protocol message tag had invalid wire type.");
            }
            j();
            return true;
        }
        do {
            iP = p();
            if (iP == 0) {
                break;
            }
        } while (i(iP));
        if (this.e == (((i >>> 3) << 3) | 4)) {
            return true;
        }
        throw new k12("Protocol message end-group tag did not match expected tag.");
    }

    public final int j() throws k12 {
        byte bH = h();
        byte bH2 = h();
        byte bH3 = h();
        byte bH4 = h();
        return ((bH4 & UByte.MAX_VALUE) << 24) | (bH & UByte.MAX_VALUE) | ((bH2 & UByte.MAX_VALUE) << 8) | ((bH3 & UByte.MAX_VALUE) << 16);
    }

    public final void k(int i) throws k12 {
        if (i < 0) {
            throw new k12("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.d;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 > i4) {
            k(i4 - i2);
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i > this.b - i2) {
            throw new k12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
        }
        this.d = i3;
    }

    public final long l() throws k12 {
        byte bH = h();
        return ((((long) h()) & 255) << 8) | (((long) bH) & 255) | ((((long) h()) & 255) << 16) | ((((long) h()) & 255) << 24) | ((((long) h()) & 255) << 32) | ((((long) h()) & 255) << 40) | ((((long) h()) & 255) << 48) | ((((long) h()) & 255) << 56);
    }

    public final int m() throws k12 {
        int i;
        byte bH = h();
        if (bH >= 0) {
            return bH;
        }
        int i2 = bH & ByteCompanionObject.MAX_VALUE;
        byte bH2 = h();
        if (bH2 >= 0) {
            i = bH2 << 7;
        } else {
            i2 |= (bH2 & ByteCompanionObject.MAX_VALUE) << 7;
            byte bH3 = h();
            if (bH3 >= 0) {
                i = bH3 << 14;
            } else {
                i2 |= (bH3 & ByteCompanionObject.MAX_VALUE) << 14;
                byte bH4 = h();
                if (bH4 < 0) {
                    int i3 = i2 | ((bH4 & ByteCompanionObject.MAX_VALUE) << 21);
                    byte bH5 = h();
                    int i4 = i3 | (bH5 << 28);
                    if (bH5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (h() < 0) {
                            }
                        }
                        throw new k12("CodedInputStream encountered a malformed varint.");
                    }
                    return i4;
                }
                i = bH4 << 21;
            }
        }
        return i | i2;
    }

    public final long n() throws k12 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bH = h();
            j |= ((long) (bH & ByteCompanionObject.MAX_VALUE)) << i;
            if ((bH & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new k12("CodedInputStream encountered a malformed varint.");
    }

    public final String o() throws k12 {
        int iM = m();
        int i = this.b;
        int i2 = this.d;
        if (iM > i - i2 || iM <= 0) {
            return new String(e(iM), a12.a);
        }
        String str = new String(this.a, i2, iM, a12.a);
        this.d += iM;
        return str;
    }

    public final int p() throws k12 {
        if (this.d == this.b) {
            this.e = 0;
            return 0;
        }
        int iM = m();
        this.e = iM;
        if (iM != 0) {
            return iM;
        }
        throw new k12("Protocol message contained an invalid tag (zero).");
    }

    public final void q() {
        int i = this.b + this.c;
        this.b = i;
        int i2 = this.f;
        if (i <= i2) {
            this.c = 0;
            return;
        }
        int i3 = i - i2;
        this.c = i3;
        this.b = i - i3;
    }
}
