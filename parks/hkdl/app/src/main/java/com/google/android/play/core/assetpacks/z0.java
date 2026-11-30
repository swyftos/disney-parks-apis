package com.google.android.play.core.assetpacks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class z0 extends FilterInputStream {
    private final t2 a;
    private byte[] b;
    private long c;
    private boolean d;
    private boolean e;

    z0(InputStream inputStream) {
        super(inputStream);
        this.a = new t2();
        this.b = new byte[4096];
        this.d = false;
        this.e = false;
    }

    private final int k(byte[] bArr, int i, int i2) throws IOException {
        return Math.max(0, super.read(bArr, i, i2));
    }

    private final boolean l(int i) throws IOException {
        int iK = k(this.b, 0, i);
        if (iK != i) {
            int i2 = i - iK;
            if (k(this.b, iK, i2) != i2) {
                this.a.b(this.b, 0, iK);
                return false;
            }
        }
        this.a.b(this.b, 0, i);
        return true;
    }

    final long a() {
        return this.c;
    }

    final u3 b() throws IOException {
        byte[] bArr;
        if (this.c > 0) {
            do {
                bArr = this.b;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.d || this.e) {
            return new v0(null, -1L, -1, false, false, null);
        }
        if (!l(30)) {
            this.d = true;
            return this.a.c();
        }
        u3 u3VarC = this.a.c();
        if (u3VarC.d()) {
            this.e = true;
            return u3VarC;
        }
        if (u3VarC.b() == 4294967295L) {
            throw new m1("Files bigger than 4GiB are not supported.");
        }
        int iA = this.a.a() - 30;
        int length = this.b.length;
        long j = iA;
        if (j > length) {
            do {
                length += length;
            } while (length < j);
            this.b = Arrays.copyOf(this.b, length);
        }
        if (!l(iA)) {
            this.d = true;
            return this.a.c();
        }
        u3 u3VarC2 = this.a.c();
        this.c = u3VarC2.b();
        return u3VarC2;
    }

    final boolean f() {
        return this.e;
    }

    final boolean i() {
        return this.d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        long j = this.c;
        if (j <= 0 || this.d) {
            return -1;
        }
        int iK = k(bArr, i, (int) Math.min(j, i2));
        this.c -= (long) iK;
        if (iK != 0) {
            return iK;
        }
        this.d = true;
        return 0;
    }
}
