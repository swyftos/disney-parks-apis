package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o63 extends jr3 {
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public int i;
    public int j = IntCompanionObject.MAX_VALUE;

    public o63(byte[] bArr, int i, int i2, boolean z) {
        this.d = bArr;
        this.e = i2 + i;
        this.g = i;
        this.h = i;
    }

    public final void A(int i) throws hr1 {
        if (i >= 0) {
            int i2 = this.e;
            int i3 = this.g;
            if (i <= i2 - i3) {
                this.g = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int B() throws hr1 {
        int i = this.g;
        if (this.e - i < 4) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.d;
        this.g = i + 4;
        return (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16) | ((bArr[i + 3] & UByte.MAX_VALUE) << 24);
    }

    public final long C() throws hr1 {
        int i = this.g;
        if (this.e - i < 8) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.d;
        this.g = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a2 A[PHI: r3
  0x00a2: PHI (r3v11 int) = (r3v10 int), (r3v13 int) binds: [B:25:0x0053, B:29:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    public final int D() throws hr1 {
        int i;
        int i2 = this.g;
        int i3 = this.e;
        if (i3 != i2) {
            byte[] bArr = this.d;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                            i5 = i9;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                int i12 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i12] < 0) {
                                                int i13 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i7 = i13;
                                                }
                                            }
                                        } else {
                                            i7 = i12;
                                        }
                                    }
                                } else {
                                    i7 = i12;
                                }
                            }
                            i = i11;
                        }
                    }
                    i5 = i7;
                }
                this.g = i5;
                return i;
            }
        }
        long j = 0;
        for (int i14 = 0; i14 < 64; i14 += 7) {
            int i15 = this.g;
            if (i15 == this.e) {
                throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr2 = this.d;
            this.g = i15 + 1;
            byte b3 = bArr2[i15];
            j |= ((long) (b3 & ByteCompanionObject.MAX_VALUE)) << i14;
            if ((b3 & ByteCompanionObject.MIN_VALUE) == 0) {
                return (int) j;
            }
        }
        throw new hr1("CodedInputStream encountered a malformed varint.");
    }

    public final long E() throws hr1 {
        long j;
        long j2;
        long j3;
        int i = this.g;
        int i2 = this.e;
        long j4 = 0;
        if (i2 != i) {
            byte[] bArr = this.d;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i10]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i11 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i11;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j = j7 ^ j2;
                                i4 = i10;
                            }
                            j = j3 ^ j6;
                        }
                    }
                }
                this.g = i4;
                return j;
            }
        }
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.g;
            if (i13 == this.e) {
                throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            byte[] bArr2 = this.d;
            this.g = i13 + 1;
            byte b2 = bArr2[i13];
            j4 |= ((long) (b2 & ByteCompanionObject.MAX_VALUE)) << i12;
            if ((b2 & ByteCompanionObject.MIN_VALUE) == 0) {
                return j4;
            }
        }
        throw new hr1("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int a() {
        return this.g - this.h;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final void c(int i) throws hr1 {
        if (this.i != i) {
            throw new hr1("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean e() {
        return this.g == this.e;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final void f(int i) {
        this.j = i;
        int i2 = this.e + this.f;
        this.e = i2;
        int i3 = i2 - this.h;
        if (i3 <= i) {
            this.f = 0;
            return;
        }
        int i4 = i3 - i;
        this.f = i4;
        this.e = i2 - i4;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean g() {
        return E() != 0;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int h(int i) throws hr1 {
        if (i < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.g;
        int i3 = this.h;
        int i4 = (i2 - i3) + i;
        if (i4 < 0) {
            throw new hr1("Failed to parse the message.");
        }
        int i5 = this.j;
        if (i4 > i5) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = i4;
        int i6 = this.e + this.f;
        this.e = i6;
        int i7 = i6 - i3;
        if (i7 <= i4) {
            this.f = 0;
            return i5;
        }
        int i8 = i7 - i4;
        this.f = i8;
        this.e = i6 - i8;
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // com.snap.camerakit.internal.jr3
    public final a33 i() throws hr1 {
        byte[] bArrCopyOfRange;
        int iD = D();
        if (iD > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iD <= i - i2) {
                byte[] bArr = this.d;
                a33 a33Var = cy3.b;
                cy3.a(i2, i2 + iD, bArr.length);
                a33 a33Var2 = new a33(cy3.c.a(bArr, i2, iD));
                this.g += iD;
                return a33Var2;
            }
        }
        if (iD == 0) {
            return cy3.b;
        }
        if (iD > 0) {
            int i3 = this.e;
            int i4 = this.g;
            if (iD <= i3 - i4) {
                int i5 = iD + i4;
                this.g = i5;
                bArrCopyOfRange = Arrays.copyOfRange(this.d, i4, i5);
            } else {
                if (iD <= 0) {
                    throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                if (iD == 0) {
                    throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                bArrCopyOfRange = bh5.b;
            }
        } else {
            if (iD <= 0) {
                throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (iD == 0) {
                throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            bArrCopyOfRange = bh5.b;
        }
        a33 a33Var3 = cy3.b;
        return new a33(bArrCopyOfRange);
    }

    @Override // com.snap.camerakit.internal.jr3
    public final double j() {
        return Double.longBitsToDouble(C());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean k(int i) throws hr1 {
        int iX;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.e - this.g >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.d;
                    int i4 = this.g;
                    this.g = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw new hr1("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                int i5 = this.g;
                if (i5 == this.e) {
                    throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                byte[] bArr2 = this.d;
                this.g = i5 + 1;
                if (bArr2[i5] < 0) {
                    i3++;
                }
            }
            throw new hr1("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            A(8);
            return true;
        }
        if (i2 == 2) {
            A(D());
            return true;
        }
        if (i2 == 3) {
            do {
                iX = x();
                if (iX == 0) {
                    break;
                }
            } while (k(iX));
            c(((i >>> 3) << 3) | 4);
            return true;
        }
        if (i2 == 4) {
            return false;
        }
        if (i2 == 5) {
            A(4);
            return true;
        }
        int i6 = hr1.b;
        throw new dh1();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int l() {
        return D();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int m() {
        return B();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long n() {
        return C();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final float o() {
        return Float.intBitsToFloat(B());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int p() {
        return D();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long q() {
        return E();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int r() {
        return B();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long s() {
        return C();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int t() {
        return jr3.d(D());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long u() {
        return jr3.b(E());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final String v() throws hr1 {
        int iD = D();
        if (iD > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iD <= i - i2) {
                String str = new String(this.d, i2, iD, bh5.a);
                this.g += iD;
                return str;
            }
        }
        if (iD == 0) {
            return Utils.Str.EMPTY_STRING;
        }
        if (iD < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.snap.camerakit.internal.jr3
    public final String w() throws hr1 {
        int iD = D();
        if (iD > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iD <= i - i2) {
                String strB = pk2.a.b(this.d, i2, iD);
                this.g += iD;
                return strB;
            }
        }
        if (iD == 0) {
            return Utils.Str.EMPTY_STRING;
        }
        if (iD <= 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int x() throws hr1 {
        if (e()) {
            this.i = 0;
            return 0;
        }
        int iD = D();
        this.i = iD;
        if ((iD >>> 3) != 0) {
            return iD;
        }
        throw new hr1("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int y() {
        return D();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long z() {
        return E();
    }
}
