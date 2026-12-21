package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f25119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f25120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p330z3.b f25121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25122d;

    public c(OutputStream outputStream, p330z3.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f25122d;
        if (i10 > 0) {
            this.f25119a.write(this.f25120b, 0, i10);
            this.f25122d = 0;
        }
    }

    private void c() throws IOException {
        if (this.f25122d == this.f25120b.length) {
            a();
        }
    }

    private void h() {
        byte[] bArr = this.f25120b;
        if (bArr != null) {
            this.f25121c.e(bArr);
            this.f25120b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f25119a.close();
            h();
        } catch (Throwable th) {
            this.f25119a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f25119a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f25120b;
        int i11 = this.f25122d;
        this.f25122d = i11 + 1;
        bArr[i11] = (byte) i10;
        c();
    }

    c(OutputStream outputStream, p330z3.b bVar, int i10) {
        this.f25119a = outputStream;
        this.f25121c = bVar;
        this.f25120b = (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f25122d;
            if (i15 == 0 && i13 >= this.f25120b.length) {
                this.f25119a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f25120b.length - i15);
            System.arraycopy(bArr, i14, this.f25120b, this.f25122d, iMin);
            this.f25122d += iMin;
            i12 += iMin;
            c();
        } while (i12 < i11);
    }
}
