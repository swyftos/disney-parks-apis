package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f15641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f15642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private A3.b f15643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15644d;

    public c(OutputStream outputStream, A3.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i5 = this.f15644d;
        if (i5 > 0) {
            this.f15641a.write(this.f15642b, 0, i5);
            this.f15644d = 0;
        }
    }

    private void c() throws IOException {
        if (this.f15644d == this.f15642b.length) {
            a();
        }
    }

    private void h() {
        byte[] bArr = this.f15642b;
        if (bArr != null) {
            this.f15643c.e(bArr);
            this.f15642b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f15641a.close();
            h();
        } catch (Throwable th) {
            this.f15641a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f15641a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i5) throws IOException {
        byte[] bArr = this.f15642b;
        int i6 = this.f15644d;
        this.f15644d = i6 + 1;
        bArr[i6] = (byte) i5;
        c();
    }

    c(OutputStream outputStream, A3.b bVar, int i5) {
        this.f15641a = outputStream;
        this.f15643c = bVar;
        this.f15642b = (byte[]) bVar.c(i5, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i5, int i6) throws IOException {
        int i7 = 0;
        do {
            int i8 = i6 - i7;
            int i9 = i5 + i7;
            int i10 = this.f15644d;
            if (i10 == 0 && i8 >= this.f15642b.length) {
                this.f15641a.write(bArr, i9, i8);
                return;
            }
            int iMin = Math.min(i8, this.f15642b.length - i10);
            System.arraycopy(bArr, i9, this.f15642b, this.f15644d, iMin);
            this.f15644d += iMin;
            i7 += iMin;
            c();
        } while (i7 < i6);
    }
}
