package com.e.b;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class b extends FilterInputStream {
    private static final short d = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    private int a;
    private byte[] b;
    private byte[] c;
    private byte[] e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private final int m;
    private final int n;
    private int o;
    private int t;

    public b(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3) throws IOException {
        this(inputStream, iArr, i, bArr, i2, i3, (byte) 0);
    }

    private void a() {
        if (this.i == 3) {
            byte[] bArr = this.b;
            System.arraycopy(bArr, 0, this.e, 0, bArr.length);
        }
        byte[] bArr2 = this.b;
        boolean z = true;
        char c = 2;
        int i = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = 0;
        while (true) {
            int i4 = this.h;
            if (i3 >= i4) {
                break;
            }
            short s = d;
            i2 -= ((((i4 - i3) * s) + i) ^ ((i << 4) + this.k)) ^ ((i >>> 5) + this.l);
            i -= (((i2 << 4) + this.g) ^ ((s * (i4 - i3)) + i2)) ^ ((i2 >>> 5) + this.o);
            i3++;
            c = c;
            z = z;
        }
        byte[] bArr3 = this.b;
        bArr3[0] = (byte) (i >> 24);
        bArr3[z ? 1 : 0] = (byte) (i >> 16);
        bArr3[c] = (byte) (i >> 8);
        bArr3[3] = (byte) i;
        bArr3[4] = (byte) (i2 >> 24);
        bArr3[5] = (byte) (i2 >> 16);
        bArr3[6] = (byte) (i2 >> 8);
        bArr3[7] = (byte) i2;
        if (this.i == 3) {
            for (int i5 = 0; i5 < 8; i5++) {
                byte[] bArr4 = this.b;
                bArr4[i5] = (byte) (bArr4[i5] ^ this.c[i5]);
            }
            byte[] bArr5 = this.e;
            System.arraycopy(bArr5, 0, this.c, 0, bArr5.length);
        }
    }

    private int b() throws IOException {
        if (this.j == Integer.MAX_VALUE) {
            this.j = ((FilterInputStream) this).in.read();
        }
        if (this.a == 8) {
            byte[] bArr = this.b;
            int i = this.j;
            bArr[0] = (byte) i;
            if (i < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.b, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i4 = this.n;
            if (i4 == this.m) {
                a();
            } else {
                if (this.t <= i4) {
                    a();
                }
                int i5 = this.t;
                if (i5 < this.m) {
                    this.t = i5 + 1;
                } else {
                    this.t = 1;
                }
            }
            int i6 = ((FilterInputStream) this).in.read();
            this.j = i6;
            this.a = 0;
            this.f = i6 < 0 ? 8 - (this.b[7] & 255) : 8;
        }
        return this.f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        b();
        return this.f - this.a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        b();
        int i = this.a;
        if (i >= this.f) {
            return -1;
        }
        byte[] bArr = this.b;
        this.a = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    private b(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3, byte b) throws IOException {
        super(new BufferedInputStream(inputStream, 4096));
        this.j = Integer.MAX_VALUE;
        this.t = 1;
        this.b = new byte[8];
        this.c = new byte[8];
        this.e = new byte[8];
        this.a = 8;
        this.f = 8;
        this.h = Math.min(Math.max(i2, 5), 16);
        this.i = i3;
        if (i3 == 3) {
            System.arraycopy(bArr, 0, this.c, 0, 8);
        }
        long j = (((long) iArr[1]) & 4294967295L) | ((((long) iArr[0]) & 4294967295L) << 32);
        if (i == 0) {
            this.g = (int) j;
            long j2 = j >> 3;
            short s = d;
            this.o = (int) ((((long) s) * j2) >> 32);
            this.k = (int) (j >> 32);
            this.l = (int) (j2 + ((long) s));
        } else {
            int i4 = (int) j;
            this.g = i4;
            this.o = i4 * i;
            this.k = i ^ i4;
            this.l = (int) (j >> 32);
        }
        this.n = 100;
        this.m = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            b();
            int i5 = this.a;
            if (i5 >= this.f) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.b;
            this.a = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }
}
