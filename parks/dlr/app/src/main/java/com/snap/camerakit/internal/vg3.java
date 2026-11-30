package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vg3 extends jr3 {
    public final InputStream d;
    public final byte[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k = IntCompanionObject.MAX_VALUE;

    public vg3(InputStream inputStream) {
        Charset charset = bh5.a;
        this.d = inputStream;
        this.e = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];
        this.f = 0;
        this.h = 0;
        this.j = 0;
    }

    public final byte[] A(int i) throws IOException {
        byte[] bArrB = B(i);
        if (bArrB != null) {
            return bArrB;
        }
        int i2 = this.h;
        int i3 = this.f;
        int length = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList<byte[]> arrayListC = C(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListC) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] B(int i) throws IOException {
        if (i == 0) {
            return bh5.b;
        }
        if (i < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3 + i;
        if (i4 - IntCompanionObject.MAX_VALUE > 0) {
            throw new hr1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.k;
        if (i4 > i5) {
            E((i5 - i2) - i3);
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.d.available()) {
                    return null;
                }
            } catch (hr1 e) {
                e.a = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.h, bArr, 0, i6);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int i8 = this.d.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.j += i8;
                i6 += i8;
            } catch (hr1 e2) {
                e2.a = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList C(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, ConstantsKt.DEFAULT_BLOCK_SIZE);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.d.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.j += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void D(int i) throws hr1 {
        if (F(i)) {
            return;
        }
        if (i <= (IntCompanionObject.MAX_VALUE - this.j) - this.h) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new hr1("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void E(int i) throws hr1 {
        int i2 = this.f;
        int i3 = this.h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        if (i < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.j;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.k;
        if (i7 > i8) {
            E((i8 - i5) - i3);
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.j = i6;
        this.f = 0;
        this.h = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                try {
                    long jSkip = this.d.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(this.d.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (hr1 e) {
                    e.a = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i4;
                K();
                throw th;
            }
        }
        this.j += i4;
        K();
        if (i4 >= i) {
            return;
        }
        int i9 = this.f;
        int i10 = i9 - this.h;
        this.h = i9;
        D(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f;
            if (i11 <= i12) {
                this.h = i11;
                return;
            } else {
                i10 += i12;
                this.h = i12;
                D(1);
            }
        }
    }

    public final boolean F(int i) throws IOException {
        int i2 = this.h;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 <= i4) {
            throw new IllegalStateException(ax3.a("refillBuffer() called when ", i, " bytes were already available in buffer"));
        }
        int i5 = this.j;
        if (i > (IntCompanionObject.MAX_VALUE - i5) - i2 || i5 + i2 + i > this.k) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.e;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            this.j += i2;
            this.f -= i2;
            this.h = 0;
        }
        InputStream inputStream = this.d;
        byte[] bArr2 = this.e;
        int i6 = this.f;
        try {
            int i7 = inputStream.read(bArr2, i6, Math.min(bArr2.length - i6, (IntCompanionObject.MAX_VALUE - this.j) - i6));
            if (i7 == 0 || i7 < -1 || i7 > this.e.length) {
                throw new IllegalStateException(this.d.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
            }
            if (i7 <= 0) {
                return false;
            }
            this.f += i7;
            K();
            if (this.f >= i) {
                return true;
            }
            return F(i);
        } catch (hr1 e) {
            e.a = true;
            throw e;
        }
    }

    public final int G() throws hr1 {
        int i = this.h;
        if (this.f - i < 4) {
            D(4);
            i = this.h;
        }
        byte[] bArr = this.e;
        this.h = i + 4;
        return (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16) | ((bArr[i + 3] & UByte.MAX_VALUE) << 24);
    }

    public final long H() throws hr1 {
        int i = this.h;
        if (this.f - i < 8) {
            D(8);
            i = this.h;
        }
        byte[] bArr = this.e;
        this.h = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a0 A[PHI: r3
  0x00a0: PHI (r3v13 int) = (r3v12 int), (r3v15 int) binds: [B:25:0x0053, B:29:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    public final int I() throws hr1 {
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            byte[] bArr = this.e;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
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
                this.h = i5;
                return i;
            }
        }
        long j = 0;
        for (int i14 = 0; i14 < 64; i14 += 7) {
            if (this.h == this.f) {
                D(1);
            }
            byte[] bArr2 = this.e;
            int i15 = this.h;
            this.h = i15 + 1;
            byte b3 = bArr2[i15];
            j |= ((long) (b3 & ByteCompanionObject.MAX_VALUE)) << i14;
            if ((b3 & ByteCompanionObject.MIN_VALUE) == 0) {
                return (int) j;
            }
        }
        throw new hr1("CodedInputStream encountered a malformed varint.");
    }

    public final long J() throws hr1 {
        long j;
        long j2;
        long j3;
        int i = this.h;
        int i2 = this.f;
        long j4 = 0;
        if (i2 != i) {
            byte[] bArr = this.e;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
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
                this.h = i4;
                return j;
            }
        }
        for (int i12 = 0; i12 < 64; i12 += 7) {
            if (this.h == this.f) {
                D(1);
            }
            byte[] bArr2 = this.e;
            int i13 = this.h;
            this.h = i13 + 1;
            byte b2 = bArr2[i13];
            j4 |= ((long) (b2 & ByteCompanionObject.MAX_VALUE)) << i12;
            if ((b2 & ByteCompanionObject.MIN_VALUE) == 0) {
                return j4;
            }
        }
        throw new hr1("CodedInputStream encountered a malformed varint.");
    }

    public final void K() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int a() {
        return this.j + this.h;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final void c(int i) throws hr1 {
        if (this.i != i) {
            throw new hr1("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean e() {
        return this.h == this.f && !F(1);
    }

    @Override // com.snap.camerakit.internal.jr3
    public final void f(int i) {
        this.k = i;
        K();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean g() {
        return J() != 0;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int h(int i) throws hr1 {
        if (i < 0) {
            throw new hr1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = this.j + this.h + i;
        int i3 = this.k;
        if (i2 > i3) {
            throw new hr1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.k = i2;
        K();
        return i3;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final a33 i() throws IOException {
        int I = I();
        int i = this.f;
        int i2 = this.h;
        if (I <= i - i2 && I > 0) {
            byte[] bArr = this.e;
            a33 a33Var = cy3.b;
            cy3.a(i2, i2 + I, bArr.length);
            a33 a33Var2 = new a33(cy3.c.a(bArr, i2, I));
            this.h += I;
            return a33Var2;
        }
        if (I == 0) {
            return cy3.b;
        }
        byte[] bArrB = B(I);
        if (bArrB != null) {
            int length = bArrB.length;
            cy3.a(0, length, bArrB.length);
            return new a33(cy3.c.a(bArrB, 0, length));
        }
        int i3 = this.h;
        int i4 = this.f;
        int length2 = i4 - i3;
        this.j += i4;
        this.h = 0;
        this.f = 0;
        ArrayList<byte[]> arrayListC = C(I - length2);
        byte[] bArr2 = new byte[I];
        System.arraycopy(this.e, i3, bArr2, 0, length2);
        for (byte[] bArr3 : arrayListC) {
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        a33 a33Var3 = cy3.b;
        return new a33(bArr2);
    }

    @Override // com.snap.camerakit.internal.jr3
    public final double j() {
        return Double.longBitsToDouble(H());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final boolean k(int i) throws hr1 {
        int iX;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f - this.h >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.e;
                    int i4 = this.h;
                    this.h = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw new hr1("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                if (this.h == this.f) {
                    D(1);
                }
                byte[] bArr2 = this.e;
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr2[i5] < 0) {
                    i3++;
                }
            }
            throw new hr1("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            E(8);
            return true;
        }
        if (i2 == 2) {
            E(I());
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
            E(4);
            return true;
        }
        int i6 = hr1.b;
        throw new dh1();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int l() {
        return I();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int m() {
        return G();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long n() {
        return H();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final float o() {
        return Float.intBitsToFloat(G());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int p() {
        return I();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long q() {
        return J();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int r() {
        return G();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long s() {
        return H();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int t() {
        return jr3.d(I());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long u() {
        return jr3.b(J());
    }

    @Override // com.snap.camerakit.internal.jr3
    public final String v() throws hr1 {
        int I = I();
        if (I > 0) {
            int i = this.f;
            int i2 = this.h;
            if (I <= i - i2) {
                String str = new String(this.e, i2, I, bh5.a);
                this.h += I;
                return str;
            }
        }
        if (I == 0) {
            return Utils.Str.EMPTY_STRING;
        }
        if (I > this.f) {
            return new String(A(I), bh5.a);
        }
        D(I);
        String str2 = new String(this.e, this.h, I, bh5.a);
        this.h += I;
        return str2;
    }

    @Override // com.snap.camerakit.internal.jr3
    public final String w() throws IOException {
        byte[] bArrA;
        int I = I();
        int i = this.h;
        int i2 = this.f;
        if (I <= i2 - i && I > 0) {
            bArrA = this.e;
            this.h = i + I;
        } else {
            if (I == 0) {
                return Utils.Str.EMPTY_STRING;
            }
            i = 0;
            if (I <= i2) {
                D(I);
                bArrA = this.e;
                this.h = I;
            } else {
                bArrA = A(I);
            }
        }
        return pk2.a.b(bArrA, i, I);
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int x() throws hr1 {
        if (e()) {
            this.i = 0;
            return 0;
        }
        int I = I();
        this.i = I;
        if ((I >>> 3) != 0) {
            return I;
        }
        throw new hr1("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.snap.camerakit.internal.jr3
    public final int y() {
        return I();
    }

    @Override // com.snap.camerakit.internal.jr3
    public final long z() {
        return J();
    }
}
