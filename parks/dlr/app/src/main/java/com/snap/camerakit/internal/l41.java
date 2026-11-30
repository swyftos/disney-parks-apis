package com.snap.camerakit.internal;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l41 implements Closeable, Iterable {
    public static final byte[] l = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];
    public final RandomAccessFile a;
    public final File b;
    public final boolean c;
    public final int d;
    public long e;
    public int f;
    public ek0 g;
    public ek0 h;
    public final byte[] i;
    public int j = 0;
    public boolean k;

    public l41(File file, RandomAccessFile randomAccessFile) throws IOException {
        long jA;
        long jA2;
        ek0 ek0Var;
        ek0 ek0Var2;
        byte[] bArr = new byte[32];
        this.i = bArr;
        this.b = file;
        this.a = randomAccessFile;
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(bArr);
        boolean z = (bArr[0] & ByteCompanionObject.MIN_VALUE) != 0;
        this.c = z;
        if (z) {
            this.d = 32;
            int iA = a(bArr, 0) & IntCompanionObject.MAX_VALUE;
            if (iA != 1) {
                throw new IOException(ax3.a("Unable to read version ", iA, " format. Supported versions are 1 and legacy."));
            }
            this.e = H(bArr, 4);
            this.f = a(bArr, 12);
            jA = H(bArr, 16);
            jA2 = H(bArr, 24);
        } else {
            this.d = 16;
            this.e = a(bArr, 0);
            this.f = a(bArr, 4);
            jA = a(bArr, 8);
            jA2 = a(bArr, 12);
        }
        if (this.e > randomAccessFile.length()) {
            throw new IOException("File is truncated. Expected length: " + this.e + ", Actual length: " + randomAccessFile.length());
        }
        if (this.e <= this.d) {
            throw new IOException("File is corrupt; length stored in header (" + this.e + ") is invalid.");
        }
        if (jA == 0) {
            ek0Var = ek0.c;
        } else {
            q(jA, bArr, 4);
            ek0Var = new ek0(a(bArr, 0), jA);
        }
        this.g = ek0Var;
        if (jA2 == 0) {
            ek0Var2 = ek0.c;
        } else {
            q(jA2, bArr, 4);
            ek0Var2 = new ek0(a(bArr, 0), jA2);
        }
        this.h = ek0Var2;
    }

    public static long H(byte[] bArr, int i) {
        return ((((long) bArr[i]) & 255) << 56) + ((((long) bArr[i + 1]) & 255) << 48) + ((((long) bArr[i + 2]) & 255) << 40) + ((((long) bArr[i + 3]) & 255) << 32) + ((((long) bArr[i + 4]) & 255) << 24) + ((((long) bArr[i + 5]) & 255) << 16) + ((((long) bArr[i + 6]) & 255) << 8) + (((long) bArr[i + 7]) & 255);
    }

    public static void P(long j, byte[] bArr, int i) {
        bArr[i] = (byte) (j >> 56);
        bArr[i + 1] = (byte) (j >> 48);
        bArr[i + 2] = (byte) (j >> 40);
        bArr[i + 3] = (byte) (j >> 32);
        bArr[i + 4] = (byte) (j >> 24);
        bArr[i + 5] = (byte) (j >> 16);
        bArr[i + 6] = (byte) (j >> 8);
        bArr[i + 7] = (byte) j;
    }

    public static int a(byte[] bArr, int i) {
        return ((bArr[i] & UByte.MAX_VALUE) << 24) + ((bArr[i + 1] & UByte.MAX_VALUE) << 16) + ((bArr[i + 2] & UByte.MAX_VALUE) << 8) + (bArr[i + 3] & UByte.MAX_VALUE);
    }

    public static void u(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public final long D(long j) {
        long j2 = this.e;
        return j < j2 ? j : (((long) this.d) + j) - j2;
    }

    public final void K(long j, byte[] bArr, int i) throws IOException {
        long jD = D(j);
        long j2 = ((long) i) + jD;
        long j3 = this.e;
        if (j2 <= j3) {
            this.a.seek(jD);
            this.a.write(bArr, 0, i);
            return;
        }
        int i2 = (int) (j3 - jD);
        this.a.seek(jD);
        this.a.write(bArr, 0, i2);
        this.a.seek(this.d);
        this.a.write(bArr, i2, i - i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k = true;
        this.a.close();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new su0(this);
    }

    public final void m(long j, int i, long j2, long j3) throws IOException {
        this.a.seek(0L);
        if (!this.c) {
            u(this.i, 0, (int) j);
            u(this.i, 4, i);
            u(this.i, 8, (int) j2);
            u(this.i, 12, (int) j3);
            this.a.write(this.i, 0, 16);
            return;
        }
        u(this.i, 0, -2147483647);
        P(j, this.i, 4);
        u(this.i, 12, i);
        P(j2, this.i, 16);
        P(j3, this.i, 24);
        this.a.write(this.i, 0, 32);
    }

    public final void q(long j, byte[] bArr, int i) throws IOException {
        long jD = D(j);
        long j2 = ((long) i) + jD;
        long j3 = this.e;
        if (j2 <= j3) {
            this.a.seek(jD);
            this.a.readFully(bArr, 0, i);
            return;
        }
        int i2 = (int) (j3 - jD);
        this.a.seek(jD);
        this.a.readFully(bArr, 0, i2);
        this.a.seek(this.d);
        this.a.readFully(bArr, i2, i - i2);
    }

    public final String toString() {
        return "QueueFile{file=" + this.b + ", zero=true, versioned=" + this.c + ", length=" + this.e + ", size=" + this.f + ", first=" + this.g + ", last=" + this.h + '}';
    }
}
