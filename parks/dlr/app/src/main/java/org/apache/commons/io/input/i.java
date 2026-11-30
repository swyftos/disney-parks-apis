package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class i extends InputStream {
    private final byte[] a;
    private final int b;
    private int c;
    private int d;

    public static class b extends bo0.d<i, b> {
        private int k;
        private int l;

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] n() throws IOException {
            return b().c();
        }

        public i o() throws IOException {
            return new i(this);
        }

        public b p(byte[] bArr) {
            Objects.requireNonNull(bArr, "origin");
            this.l = bArr.length;
            return (b) super.d(bArr);
        }

        public b q(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("length cannot be negative");
            }
            this.l = i;
            return this;
        }

        public b r(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("offset cannot be negative");
            }
            this.k = i;
            return this;
        }
    }

    public static b b() {
        return new b();
    }

    private static int c(byte[] bArr, int i) {
        m(i, "defaultValue");
        return Math.min(i, bArr.length > 0 ? bArr.length : i);
    }

    private static int m(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " cannot be negative");
    }

    @Override // java.io.InputStream
    public int available() {
        int i = this.c;
        int i2 = this.b;
        if (i < i2) {
            return i2 - i;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.d = this.c;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        int i = this.c;
        if (i >= this.b) {
            return -1;
        }
        byte[] bArr = this.a;
        this.c = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.c = this.d;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Skipping backward is not supported");
        }
        int i = this.b;
        int i2 = this.c;
        long j2 = i - i2;
        if (j < j2) {
            j2 = j;
        }
        this.c = Math.addExact(i2, Math.toIntExact(j));
        return j2;
    }

    private i(b bVar) throws IOException {
        this(bVar.n(), bVar.k, bVar.l);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public i(byte[] bArr) {
        this(bArr, bArr.length, 0, 0);
    }

    @Deprecated
    public i(byte[] bArr, int i, int i2) {
        m(i, "offset");
        m(i2, "length");
        Objects.requireNonNull(bArr, "data");
        this.a = bArr;
        this.b = Math.min(c(bArr, i) + i2, bArr.length);
        this.c = c(bArr, i);
        this.d = c(bArr, i);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        Objects.requireNonNull(bArr, "dest");
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            int i3 = this.c;
            int i4 = this.b;
            if (i3 >= i4) {
                return -1;
            }
            int i5 = i4 - i3;
            if (i2 >= i5) {
                i2 = i5;
            }
            if (i2 <= 0) {
                return 0;
            }
            System.arraycopy(this.a, i3, bArr, i, i2);
            this.c += i2;
            return i2;
        }
        throw new IndexOutOfBoundsException();
    }

    private i(byte[] bArr, int i, int i2, int i3) {
        Objects.requireNonNull(bArr, "data");
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
