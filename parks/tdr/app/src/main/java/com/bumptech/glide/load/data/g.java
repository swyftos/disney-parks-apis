package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ExifOrientationStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f15648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f15649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f15650e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f15651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15652b;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f15648c = bArr;
        int length = bArr.length;
        f15649d = length;
        f15650e = length + 2;
    }

    public g(InputStream inputStream, int i5) {
        super(inputStream);
        if (i5 >= -1 && i5 <= 8) {
            this.f15651a = (byte) i5;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i5);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i5;
        int i6;
        int i7 = this.f15652b;
        if (i7 < 2 || i7 > (i6 = f15650e)) {
            i5 = super.read();
        } else {
            i5 = i7 == i6 ? this.f15651a : f15648c[i7 - 2] & 255;
        }
        if (i5 != -1) {
            this.f15652b++;
        }
        return i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j5) throws IOException {
        long jSkip = super.skip(j5);
        if (jSkip > 0) {
            this.f15652b = (int) (((long) this.f15652b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i5, int i6) throws IOException {
        int i7;
        int i8 = this.f15652b;
        int i9 = f15650e;
        if (i8 > i9) {
            i7 = super.read(bArr, i5, i6);
        } else if (i8 == i9) {
            bArr[i5] = this.f15651a;
            i7 = 1;
        } else if (i8 < 2) {
            i7 = super.read(bArr, i5, 2 - i8);
        } else {
            int iMin = Math.min(i9 - i8, i6);
            System.arraycopy(f15648c, this.f15652b - 2, bArr, i5, iMin);
            i7 = iMin;
        }
        if (i7 > 0) {
            this.f15652b += i7;
        }
        return i7;
    }
}
