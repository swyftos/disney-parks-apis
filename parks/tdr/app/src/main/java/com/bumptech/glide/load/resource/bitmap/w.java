package com.bumptech.glide.load.resource.bitmap;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class w extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f15983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A3.b f15988f;

    /* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    public w(InputStream inputStream, A3.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i5 = this.f15986d;
        if (i5 != -1) {
            int i6 = this.f15987e - i5;
            int i7 = this.f15985c;
            if (i6 < i7) {
                if (i5 == 0 && i7 > bArr.length && this.f15984b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i7) {
                        i7 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f15988f.c(i7, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f15983a = bArr2;
                    this.f15988f.e(bArr);
                    bArr = bArr2;
                } else if (i5 > 0) {
                    System.arraycopy(bArr, i5, bArr, 0, bArr.length - i5);
                }
                int i8 = this.f15987e - this.f15986d;
                this.f15987e = i8;
                this.f15986d = 0;
                this.f15984b = 0;
                int i9 = inputStream.read(bArr, i8, bArr.length - i8);
                int i10 = this.f15987e;
                if (i9 > 0) {
                    i10 += i9;
                }
                this.f15984b = i10;
                return i9;
            }
        }
        int i11 = inputStream.read(bArr);
        if (i11 > 0) {
            this.f15986d = -1;
            this.f15987e = 0;
            this.f15984b = i11;
        }
        return i11;
    }

    private static IOException i() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f15983a == null || inputStream == null) {
            throw i();
        }
        return (this.f15984b - this.f15987e) + inputStream.available();
    }

    public synchronized void c() {
        this.f15985c = this.f15983a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f15983a != null) {
            this.f15988f.e(this.f15983a);
            this.f15983a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void h() {
        if (this.f15983a != null) {
            this.f15988f.e(this.f15983a);
            this.f15983a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i5) {
        this.f15985c = Math.max(this.f15985c, i5);
        this.f15986d = this.f15987e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f15983a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw i();
        }
        if (this.f15987e >= this.f15984b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f15983a && (bArr = this.f15983a) == null) {
            throw i();
        }
        int i5 = this.f15984b;
        int i6 = this.f15987e;
        if (i5 - i6 <= 0) {
            return -1;
        }
        this.f15987e = i6 + 1;
        return bArr[i6] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f15983a == null) {
            throw new IOException("Stream is closed");
        }
        int i5 = this.f15986d;
        if (-1 == i5) {
            throw new a("Mark has been invalidated, pos: " + this.f15987e + " markLimit: " + this.f15985c);
        }
        this.f15987e = i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j5) throws IOException {
        if (j5 < 1) {
            return 0L;
        }
        byte[] bArr = this.f15983a;
        if (bArr == null) {
            throw i();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw i();
        }
        int i5 = this.f15984b;
        int i6 = this.f15987e;
        if (i5 - i6 >= j5) {
            this.f15987e = (int) (((long) i6) + j5);
            return j5;
        }
        long j6 = ((long) i5) - ((long) i6);
        this.f15987e = i5;
        if (this.f15986d == -1 || j5 > this.f15985c) {
            long jSkip = inputStream.skip(j5 - j6);
            if (jSkip > 0) {
                this.f15986d = -1;
            }
            return j6 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j6;
        }
        int i7 = this.f15984b;
        int i8 = this.f15987e;
        if (i7 - i8 >= j5 - j6) {
            this.f15987e = (int) ((((long) i8) + j5) - j6);
            return j5;
        }
        long j7 = (j6 + ((long) i7)) - ((long) i8);
        this.f15987e = i7;
        return j7;
    }

    w(InputStream inputStream, A3.b bVar, int i5) {
        super(inputStream);
        this.f15986d = -1;
        this.f15988f = bVar;
        this.f15983a = (byte[]) bVar.c(i5, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i5, int i6) throws IOException {
        int i7;
        int i8;
        byte[] bArr2 = this.f15983a;
        if (bArr2 == null) {
            throw i();
        }
        if (i6 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i9 = this.f15987e;
            int i10 = this.f15984b;
            if (i9 < i10) {
                int i11 = i10 - i9 >= i6 ? i6 : i10 - i9;
                System.arraycopy(bArr2, i9, bArr, i5, i11);
                this.f15987e += i11;
                if (i11 == i6 || inputStream.available() == 0) {
                    return i11;
                }
                i5 += i11;
                i7 = i6 - i11;
            } else {
                i7 = i6;
            }
            while (true) {
                if (this.f15986d == -1 && i7 >= bArr2.length) {
                    i8 = inputStream.read(bArr, i5, i7);
                    if (i8 == -1) {
                        return i7 != i6 ? i6 - i7 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i7 != i6 ? i6 - i7 : -1;
                    }
                    if (bArr2 != this.f15983a && (bArr2 = this.f15983a) == null) {
                        throw i();
                    }
                    int i12 = this.f15984b;
                    int i13 = this.f15987e;
                    i8 = i12 - i13 >= i7 ? i7 : i12 - i13;
                    System.arraycopy(bArr2, i13, bArr, i5, i8);
                    this.f15987e += i8;
                }
                i7 -= i8;
                if (i7 == 0) {
                    return i6;
                }
                if (inputStream.available() == 0) {
                    return i6 - i7;
                }
                i5 += i8;
            }
        } else {
            throw i();
        }
    }
}
