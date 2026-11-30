package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.UByte;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ox3 implements lu4, ok4, Cloneable, ByteChannel {
    public kd4 a;
    public long b;

    public final void A0(int i) {
        String str;
        if (i < 128) {
            b0(i);
            return;
        }
        if (i < 2048) {
            kd4 kd4VarY = Y(2);
            byte[] bArr = kd4VarY.a;
            int i2 = kd4VarY.c;
            bArr[i2] = (byte) ((i >> 6) | n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER);
            bArr[i2 + 1] = (byte) ((i & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            kd4VarY.c = i2 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            b0(63);
            return;
        }
        if (i < 65536) {
            kd4 kd4VarY2 = Y(3);
            byte[] bArr2 = kd4VarY2.a;
            int i3 = kd4VarY2.c;
            bArr2[i3] = (byte) ((i >> 12) | n36.VERIFY_KIT_EVENT_FIELD_NUMBER);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            bArr2[i3 + 2] = (byte) ((i & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            kd4VarY2.c = i3 + 3;
            this.b += 3;
            return;
        }
        if (i <= 1114111) {
            kd4 kd4VarY3 = Y(4);
            byte[] bArr3 = kd4VarY3.a;
            int i4 = kd4VarY3.c;
            bArr3[i4] = (byte) ((i >> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            bArr3[i4 + 3] = (byte) ((i & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
            kd4VarY3.c = i4 + 4;
            this.b += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = br0.a;
            int i5 = 0;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            if (i5 < 0) {
                throw new IndexOutOfBoundsException(ax3.a("startIndex: ", i5, ", endIndex: 8, size: 8"));
            }
            if (i5 > 8) {
                throw new IllegalArgumentException(ax3.a("startIndex: ", i5, " > endIndex: 8"));
            }
            str = new String(cArr2, i5, 8 - i5);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    public final boolean J0() {
        return this.b == 0;
    }

    public final void K(ox3 ox3Var, long j, long j2) {
        vc0.j(ox3Var, "out");
        ya1.a(this.b, j, j2);
        if (j2 == 0) {
            return;
        }
        ox3Var.b += j2;
        kd4 kd4Var = this.a;
        long j3 = j;
        while (true) {
            vc0.d(kd4Var);
            long j4 = kd4Var.c - kd4Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            kd4Var = kd4Var.f;
        }
        long j5 = j3;
        long j6 = j2;
        while (j6 > 0) {
            vc0.d(kd4Var);
            kd4Var.d = true;
            byte[] bArr = kd4Var.a;
            int i = kd4Var.b;
            int i2 = kd4Var.c;
            kd4 kd4Var2 = new kd4(bArr, i, i2, true, false);
            int i3 = i + ((int) j5);
            kd4Var2.b = i3;
            kd4Var2.c = Math.min(i3 + ((int) j6), i2);
            kd4 kd4Var3 = ox3Var.a;
            if (kd4Var3 == null) {
                kd4Var2.g = kd4Var2;
                kd4Var2.f = kd4Var2;
                ox3Var.a = kd4Var2;
            } else {
                kd4 kd4Var4 = kd4Var3.g;
                vc0.d(kd4Var4);
                kd4Var4.b(kd4Var2);
            }
            j6 -= (long) (kd4Var2.c - kd4Var2.b);
            kd4Var = kd4Var.f;
            j5 = 0;
        }
    }

    public final byte K0() throws EOFException {
        if (this.b == 0) {
            throw new EOFException();
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        int i = kd4Var.b;
        int i2 = kd4Var.c;
        int i3 = i + 1;
        byte b = kd4Var.a[i];
        this.b--;
        if (i3 != i2) {
            kd4Var.b = i3;
            return b;
        }
        this.a = kd4Var.a();
        jp4.b(kd4Var);
        return b;
    }

    public final int N0() throws EOFException {
        if (this.b < 4) {
            throw new EOFException();
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        int i = kd4Var.b;
        int i2 = kd4Var.c;
        if (i2 - i < 4) {
            return (K0() & UByte.MAX_VALUE) | ((K0() & UByte.MAX_VALUE) << 24) | ((K0() & UByte.MAX_VALUE) << 16) | ((K0() & UByte.MAX_VALUE) << 8);
        }
        byte[] bArr = kd4Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i] & UByte.MAX_VALUE) << 24) | ((bArr[i + 2] & UByte.MAX_VALUE) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.b -= 4;
        if (i5 != i2) {
            kd4Var.b = i5;
            return i6;
        }
        this.a = kd4Var.a();
        jp4.b(kd4Var);
        return i6;
    }

    public final void O(f25 f25Var) {
        vc0.j(f25Var, "source");
        while (f25Var.c2(8192L, this) != -1) {
        }
    }

    public final void P(byte[] bArr) throws EOFException {
        vc0.j(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    public final short P0() throws EOFException {
        if (this.b < 2) {
            throw new EOFException();
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        int i = kd4Var.b;
        int i2 = kd4Var.c;
        if (i2 - i < 2) {
            return (short) ((K0() & UByte.MAX_VALUE) | ((K0() & UByte.MAX_VALUE) << 8));
        }
        byte[] bArr = kd4Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & UByte.MAX_VALUE) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & UByte.MAX_VALUE) | i4;
        this.b -= 2;
        if (i5 == i2) {
            this.a = kd4Var.a();
            jp4.b(kd4Var);
        } else {
            kd4Var.b = i5;
        }
        return (short) i6;
    }

    public final byte Q(long j) {
        ya1.a(this.b, j, 1L);
        kd4 kd4Var = this.a;
        if (kd4Var == null) {
            vc0.d(null);
            throw null;
        }
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                kd4Var = kd4Var.g;
                vc0.d(kd4Var);
                j2 -= (long) (kd4Var.c - kd4Var.b);
            }
            return kd4Var.a[(int) ((((long) kd4Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = kd4Var.c;
            int i2 = kd4Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return kd4Var.a[(int) ((((long) i2) + j) - j3)];
            }
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
            j3 = j4;
        }
    }

    public final long V() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        kd4 kd4Var2 = kd4Var.g;
        vc0.d(kd4Var2);
        int i = kd4Var2.c;
        return (i >= 8192 || !kd4Var2.e) ? j : j - ((long) (i - kd4Var2.b));
    }

    public final ox3 W(byte[] bArr, int i, int i2) {
        vc0.j(bArr, "source");
        long j = i2;
        ya1.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            kd4 kd4VarY = Y(1);
            int iMin = Math.min(i3 - i, 8192 - kd4VarY.c);
            byte[] bArr2 = kd4VarY.a;
            int i4 = kd4VarY.c;
            int i5 = i + iMin;
            vc0.j(bArr2, "destination");
            System.arraycopy(bArr, i, bArr2, i4, i5 - i);
            kd4VarY.c += iMin;
            i = i5;
        }
        this.b += j;
        return this;
    }

    public final kd4 Y(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        kd4 kd4Var = this.a;
        if (kd4Var != null) {
            kd4 kd4Var2 = kd4Var.g;
            vc0.d(kd4Var2);
            return (kd4Var2.c + i > 8192 || !kd4Var2.e) ? kd4Var2.b(jp4.a()) : kd4Var2;
        }
        kd4 kd4VarA = jp4.a();
        this.a = kd4VarA;
        kd4VarA.g = kd4VarA;
        kd4VarA.f = kd4VarA;
        return kd4VarA;
    }

    @Override // com.snap.camerakit.internal.np2
    public final void Z1(long j, ox3 ox3Var) {
        kd4 kd4VarA;
        vc0.j(ox3Var, "source");
        if (ox3Var == this) {
            throw new IllegalArgumentException("source == this");
        }
        ya1.a(ox3Var.b, 0L, j);
        while (j > 0) {
            kd4 kd4Var = ox3Var.a;
            vc0.d(kd4Var);
            int i = kd4Var.c;
            kd4 kd4Var2 = ox3Var.a;
            vc0.d(kd4Var2);
            long j2 = i - kd4Var2.b;
            int i2 = 0;
            if (j < j2) {
                kd4 kd4Var3 = this.a;
                kd4 kd4Var4 = kd4Var3 != null ? kd4Var3.g : null;
                if (kd4Var4 != null && kd4Var4.e) {
                    if ((((long) kd4Var4.c) + j) - ((long) (kd4Var4.d ? 0 : kd4Var4.b)) <= 8192) {
                        kd4 kd4Var5 = ox3Var.a;
                        vc0.d(kd4Var5);
                        kd4Var5.c(kd4Var4, (int) j);
                        ox3Var.b -= j;
                        this.b += j;
                        return;
                    }
                }
                kd4 kd4Var6 = ox3Var.a;
                vc0.d(kd4Var6);
                int i3 = (int) j;
                if (i3 > 0) {
                    int i4 = kd4Var6.c;
                    int i5 = kd4Var6.b;
                    if (i3 <= i4 - i5) {
                        if (i3 >= 1024) {
                            kd4Var6.d = true;
                            kd4VarA = new kd4(kd4Var6.a, i5, i4, true, false);
                        } else {
                            kd4VarA = jp4.a();
                            byte[] bArr = kd4Var6.a;
                            byte[] bArr2 = kd4VarA.a;
                            int i6 = kd4Var6.b;
                            az2.b(bArr, bArr2, i6, i6 + i3, 2);
                        }
                        kd4VarA.c = kd4VarA.b + i3;
                        kd4Var6.b += i3;
                        kd4 kd4Var7 = kd4Var6.g;
                        vc0.d(kd4Var7);
                        kd4Var7.b(kd4VarA);
                        ox3Var.a = kd4VarA;
                    }
                }
                throw new IllegalArgumentException("byteCount out of range");
            }
            kd4 kd4Var8 = ox3Var.a;
            vc0.d(kd4Var8);
            long j3 = kd4Var8.c - kd4Var8.b;
            ox3Var.a = kd4Var8.a();
            kd4 kd4Var9 = this.a;
            if (kd4Var9 == null) {
                this.a = kd4Var8;
                kd4Var8.g = kd4Var8;
                kd4Var8.f = kd4Var8;
            } else {
                kd4 kd4Var10 = kd4Var9.g;
                vc0.d(kd4Var10);
                kd4 kd4VarB = kd4Var10.b(kd4Var8);
                kd4 kd4Var11 = kd4VarB.g;
                if (kd4Var11 == kd4VarB) {
                    throw new IllegalStateException("cannot compact");
                }
                vc0.d(kd4Var11);
                if (kd4Var11.e) {
                    int i7 = kd4VarB.c - kd4VarB.b;
                    kd4 kd4Var12 = kd4VarB.g;
                    vc0.d(kd4Var12);
                    int i8 = 8192 - kd4Var12.c;
                    kd4 kd4Var13 = kd4VarB.g;
                    vc0.d(kd4Var13);
                    if (!kd4Var13.d) {
                        kd4 kd4Var14 = kd4VarB.g;
                        vc0.d(kd4Var14);
                        i2 = kd4Var14.b;
                    }
                    if (i7 <= i8 + i2) {
                        kd4 kd4Var15 = kd4VarB.g;
                        vc0.d(kd4Var15);
                        kd4VarB.c(kd4Var15, i7);
                        kd4VarB.a();
                        jp4.b(kd4VarB);
                    }
                }
            }
            ox3Var.b -= j3;
            this.b += j3;
            j -= j3;
        }
    }

    @Override // com.snap.camerakit.internal.ok4
    public final ok4 a(String str) {
        vc0.j(str, "string");
        return u(str, 0, str.length());
    }

    public final long b(byte b, long j, long j2) {
        kd4 kd4Var;
        int i;
        long j3 = 0;
        if (0 > j || j > j2) {
            throw new IllegalArgumentException(("size=" + this.b + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (kd4Var = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                kd4Var = kd4Var.g;
                vc0.d(kd4Var);
                j4 -= (long) (kd4Var.c - kd4Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = kd4Var.a;
                int iMin = (int) Math.min(kd4Var.c, (((long) kd4Var.b) + j2) - j4);
                i = (int) ((((long) kd4Var.b) + j) - j4);
                while (i < iMin) {
                    if (bArr[i] != b) {
                        i++;
                    }
                }
                j4 += (long) (kd4Var.c - kd4Var.b);
                kd4Var = kd4Var.f;
                vc0.d(kd4Var);
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (kd4Var.c - kd4Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
            j3 = j5;
        }
        j4 = j3;
        while (j4 < j2) {
            byte[] bArr2 = kd4Var.a;
            int iMin2 = (int) Math.min(kd4Var.c, (((long) kd4Var.b) + j2) - j4);
            i = (int) ((((long) kd4Var.b) + j) - j4);
            while (i < iMin2) {
                if (bArr2[i] != b) {
                    i++;
                }
            }
            j4 += (long) (kd4Var.c - kd4Var.b);
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
            j = j4;
        }
        return -1L;
        return ((long) (i - kd4Var.b)) + j4;
    }

    public final ox3 b0(int i) {
        kd4 kd4VarY = Y(1);
        byte[] bArr = kd4VarY.a;
        int i2 = kd4VarY.c;
        kd4VarY.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    public final nc3 c(nc3 nc3Var) {
        vc0.j(nc3Var, "unsafeCursor");
        byte[] bArr = og0.a;
        if (nc3Var == ya1.a) {
            nc3Var = new nc3();
        }
        if (nc3Var.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        nc3Var.a = this;
        nc3Var.b = true;
        return nc3Var;
    }

    @Override // com.snap.camerakit.internal.f25
    public final long c2(long j, ox3 ox3Var) {
        vc0.j(ox3Var, "sink");
        if (j < 0) {
            throw new IllegalArgumentException(jx.a("byteCount < 0: ", j).toString());
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        ox3Var.Z1(j, this);
        return j;
    }

    public final Object clone() {
        ox3 ox3Var = new ox3();
        if (this.b == 0) {
            return ox3Var;
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        kd4Var.d = true;
        kd4 kd4Var2 = new kd4(kd4Var.a, kd4Var.b, kd4Var.c, true, false);
        ox3Var.a = kd4Var2;
        kd4Var2.g = kd4Var2;
        kd4Var2.f = kd4Var2;
        for (kd4 kd4Var3 = kd4Var.f; kd4Var3 != kd4Var; kd4Var3 = kd4Var3.f) {
            kd4 kd4Var4 = kd4Var2.g;
            vc0.d(kd4Var4);
            vc0.d(kd4Var3);
            kd4Var3.d = true;
            kd4Var4.b(new kd4(kd4Var3.a, kd4Var3.b, kd4Var3.c, true, false));
        }
        ox3Var.b = this.b;
        return ox3Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.snap.camerakit.internal.np2
    public final void close() {
    }

    public final byte[] d0(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(jx.a("byteCount: ", j).toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        P(bArr);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ox3)) {
            return false;
        }
        long j = this.b;
        ox3 ox3Var = (ox3) obj;
        if (j != ox3Var.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        kd4 kd4Var2 = ox3Var.a;
        vc0.d(kd4Var2);
        int i = kd4Var.b;
        int i2 = kd4Var2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(kd4Var.c - i, kd4Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (kd4Var.a[i] != kd4Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == kd4Var.c) {
                kd4Var = kd4Var.f;
                vc0.d(kd4Var);
                i = kd4Var.b;
            }
            if (i2 == kd4Var2.c) {
                kd4Var2 = kd4Var2.f;
                vc0.d(kd4Var2);
                i2 = kd4Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.snap.camerakit.internal.np2, java.io.Flushable
    public final void flush() {
    }

    @Override // com.snap.camerakit.internal.lu4
    public final byte[] h() {
        return d0(this.b);
    }

    public final int hashCode() {
        kd4 kd4Var = this.a;
        if (kd4Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = kd4Var.c;
            for (int i3 = kd4Var.b; i3 < i2; i3++) {
                i = (i * 31) + kd4Var.a[i3];
            }
            kd4Var = kd4Var.f;
            vc0.d(kd4Var);
        } while (kd4Var != this.a);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final yn3 j0(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(jx.a("byteCount: ", j).toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new yn3(d0(j));
        }
        yn3 yn3VarN = n((int) j);
        v0(j);
        return yn3VarN;
    }

    @Override // com.snap.camerakit.internal.lu4
    public final InputStream m() {
        return new kn3(this);
    }

    public final yn3 n(int i) {
        if (i == 0) {
            return yn3.d;
        }
        ya1.a(this.b, 0L, i);
        kd4 kd4Var = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            vc0.d(kd4Var);
            int i5 = kd4Var.c;
            int i6 = kd4Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            kd4Var = kd4Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        kd4 kd4Var2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            vc0.d(kd4Var2);
            bArr[i7] = kd4Var2.a;
            i2 += kd4Var2.c - kd4Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = kd4Var2.b;
            kd4Var2.d = true;
            i7++;
            kd4Var2 = kd4Var2.f;
        }
        return new iz4(bArr, iArr);
    }

    public final ox3 p0(int i) {
        kd4 kd4VarY = Y(4);
        byte[] bArr = kd4VarY.a;
        int i2 = kd4VarY.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        kd4VarY.c = i2 + 4;
        this.b += 4;
        return this;
    }

    public final ox3 r0(int i) {
        kd4 kd4VarY = Y(2);
        byte[] bArr = kd4VarY.a;
        int i2 = kd4VarY.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        kd4VarY.c = i2 + 2;
        this.b += 2;
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, "sink");
        kd4 kd4Var = this.a;
        if (kd4Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), kd4Var.c - kd4Var.b);
        byteBuffer.put(kd4Var.a, kd4Var.b, iMin);
        int i = kd4Var.b + iMin;
        kd4Var.b = i;
        this.b -= (long) iMin;
        if (i == kd4Var.c) {
            this.a = kd4Var.a();
            jp4.b(kd4Var);
        }
        return iMin;
    }

    public final String toString() {
        long j = this.b;
        if (j <= 2147483647L) {
            return n((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    public final ox3 u(String str, int i, int i2) {
        char cCharAt;
        vc0.j(str, "string");
        if (i < 0) {
            throw new IllegalArgumentException(ue5.a(i, "beginIndex < 0: ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        if (i2 > str.length()) {
            StringBuilder sbA = k71.a("endIndex > string.length: ", i2, " > ");
            sbA.append(str.length());
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                kd4 kd4VarY = Y(1);
                byte[] bArr = kd4VarY.a;
                int i3 = kd4VarY.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = kd4VarY.c;
                int i6 = (i3 + i) - i5;
                kd4VarY.c = i5 + i6;
                this.b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    kd4 kd4VarY2 = Y(2);
                    byte[] bArr2 = kd4VarY2.a;
                    int i7 = kd4VarY2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                    kd4VarY2.c = i7 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    kd4 kd4VarY3 = Y(3);
                    byte[] bArr3 = kd4VarY3.a;
                    int i8 = kd4VarY3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | n36.VERIFY_KIT_EVENT_FIELD_NUMBER);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                    kd4VarY3.c = i8 + 3;
                    this.b += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        b0(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        kd4 kd4VarY4 = Y(4);
                        byte[] bArr4 = kd4VarY4.a;
                        int i11 = kd4VarY4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER);
                        kd4VarY4.c = i11 + 4;
                        this.b += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public final void v0(long j) throws EOFException {
        while (j > 0) {
            kd4 kd4Var = this.a;
            if (kd4Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, kd4Var.c - kd4Var.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i = kd4Var.b + iMin;
            kd4Var.b = i;
            if (i == kd4Var.c) {
                this.a = kd4Var.a();
                jp4.b(kd4Var);
            }
        }
    }

    public final String w(long j, Charset charset) throws EOFException {
        vc0.j(charset, "charset");
        if (j < 0 || j > 2147483647L) {
            throw new IllegalArgumentException(jx.a("byteCount: ", j).toString());
        }
        if (this.b < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return Utils.Str.EMPTY_STRING;
        }
        kd4 kd4Var = this.a;
        vc0.d(kd4Var);
        int i = kd4Var.b;
        if (((long) i) + j > kd4Var.c) {
            return new String(d0(j), charset);
        }
        int i2 = (int) j;
        String str = new String(kd4Var.a, i, i2, charset);
        int i3 = kd4Var.b + i2;
        kd4Var.b = i3;
        this.b -= j;
        if (i3 == kd4Var.c) {
            this.a = kd4Var.a();
            jp4.b(kd4Var);
        }
        return str;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        vc0.j(byteBuffer, "source");
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            kd4 kd4VarY = Y(1);
            int iMin = Math.min(i, 8192 - kd4VarY.c);
            byteBuffer.get(kd4VarY.a, kd4VarY.c, iMin);
            i -= iMin;
            kd4VarY.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    public final ox3 z0(long j) {
        if (j == 0) {
            return b0(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        kd4 kd4VarY = Y(i);
        byte[] bArr = kd4VarY.a;
        int i2 = kd4VarY.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = og0.a[(int) (15 & j)];
            j >>>= 4;
        }
        kd4VarY.c += i;
        this.b += (long) i;
        return this;
    }

    @Override // com.snap.camerakit.internal.f25
    public final mc3 a() {
        return mc3.d;
    }

    public final int a(byte[] bArr, int i, int i2) {
        vc0.j(bArr, "sink");
        ya1.a(bArr.length, i, i2);
        kd4 kd4Var = this.a;
        if (kd4Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, kd4Var.c - kd4Var.b);
        byte[] bArr2 = kd4Var.a;
        int i3 = kd4Var.b;
        vc0.j(bArr2, "<this>");
        System.arraycopy(bArr2, i3, bArr, i, (i3 + iMin) - i3);
        int i4 = kd4Var.b + iMin;
        kd4Var.b = i4;
        this.b -= (long) iMin;
        if (i4 == kd4Var.c) {
            this.a = kd4Var.a();
            jp4.b(kd4Var);
        }
        return iMin;
    }
}
