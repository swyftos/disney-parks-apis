package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class h extends j {
    protected volatile byte[] b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;

    public static class b extends yn0.d<h, b> {
        public h k() throws IOException {
            return new h(this);
        }
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i = this.e;
        if (i != -1) {
            int i2 = this.f - i;
            int i3 = this.d;
            if (i2 < i3) {
                if (i == 0 && i3 > bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i3) {
                        i3 = length;
                    }
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.b = bArr2;
                    bArr = bArr2;
                } else if (i > 0) {
                    System.arraycopy(bArr, i, bArr, 0, bArr.length - i);
                }
                int i4 = this.f - this.e;
                this.f = i4;
                this.e = 0;
                this.c = 0;
                int i5 = inputStream.read(bArr, i4, bArr.length - i4);
                int i6 = this.f;
                if (i5 > 0) {
                    i6 += i5;
                }
                this.c = i6;
                return i5;
            }
        }
        int i7 = inputStream.read(bArr);
        if (i7 > 0) {
            this.e = -1;
            this.f = 0;
            this.c = i7;
        }
        return i7;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.a;
        if (this.b == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        return (this.c - this.f) + inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b = null;
        InputStream inputStream = this.a;
        this.a = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.d = i;
        this.e = this.f;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.b;
        InputStream inputStream = this.a;
        if (bArr == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        if (this.f >= this.c && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.b && (bArr = this.b) == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.c;
        int i2 = this.f;
        if (i - i2 <= 0) {
            return -1;
        }
        this.f = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this.b == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.e;
        if (-1 == i) {
            throw new IOException("Mark has been invalidated");
        }
        this.f = i;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        byte[] bArr = this.b;
        InputStream inputStream = this.a;
        if (bArr == null) {
            throw new IOException("Stream is closed");
        }
        if (j < 1) {
            return 0L;
        }
        if (inputStream == null) {
            throw new IOException("Stream is closed");
        }
        int i = this.c;
        int i2 = this.f;
        if (i - i2 >= j) {
            this.f = i2 + ((int) j);
            return j;
        }
        int i3 = i - i2;
        this.f = i;
        if (this.e == -1 || j > this.d) {
            long j2 = i3;
            return j2 + inputStream.skip(j - j2);
        }
        if (a(inputStream, bArr) == -1) {
            return i3;
        }
        int i4 = this.c;
        int i5 = this.f;
        if (i4 - i5 >= j - ((long) i3)) {
            this.f = i5 + (((int) j) - i3);
            return j;
        }
        this.f = i4;
        return i3 + (i4 - i5);
    }

    private h(b bVar) throws IOException {
        super(bVar.h());
        this.e = -1;
        int iG = bVar.g();
        if (iG <= 0) {
            throw new IllegalArgumentException("Size must be > 0");
        }
        this.b = new byte[iG];
    }

    @Override // org.apache.commons.io.input.j, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        byte[] bArr2 = this.b;
        if (bArr2 != null) {
            if (i > bArr.length - i2 || i < 0 || i2 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return 0;
            }
            InputStream inputStream = this.a;
            if (inputStream != null) {
                int i5 = this.f;
                int i6 = this.c;
                if (i5 < i6) {
                    int i7 = i6 - i5 >= i2 ? i2 : i6 - i5;
                    System.arraycopy(bArr2, i5, bArr, i, i7);
                    this.f += i7;
                    if (i7 == i2 || inputStream.available() == 0) {
                        return i7;
                    }
                    i += i7;
                    i3 = i2 - i7;
                } else {
                    i3 = i2;
                }
                while (true) {
                    if (this.e == -1 && i3 >= bArr2.length) {
                        i4 = inputStream.read(bArr, i, i3);
                        if (i4 == -1) {
                            if (i3 == i2) {
                                return -1;
                            }
                            return i2 - i3;
                        }
                    } else {
                        if (a(inputStream, bArr2) == -1) {
                            if (i3 == i2) {
                                return -1;
                            }
                            return i2 - i3;
                        }
                        if (bArr2 != this.b && (bArr2 = this.b) == null) {
                            throw new IOException("Stream is closed");
                        }
                        int i8 = this.c;
                        int i9 = this.f;
                        i4 = i8 - i9 >= i3 ? i3 : i8 - i9;
                        System.arraycopy(bArr2, i9, bArr, i, i4);
                        this.f += i4;
                    }
                    i3 -= i4;
                    if (i3 == 0) {
                        return i2;
                    }
                    if (inputStream.available() == 0) {
                        return i2 - i3;
                    }
                    i += i4;
                }
            } else {
                throw new IOException("Stream is closed");
            }
        } else {
            throw new IOException("Stream is closed");
        }
    }
}
