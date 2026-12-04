package com.braze.lrucache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f14561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f14562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f14563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14565e;

    public i(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (!charset.equals(j.f14566a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f14561a = fileInputStream;
        this.f14562b = charset;
        this.f14563c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    public final String a() {
        int i5;
        synchronized (this.f14561a) {
            try {
                byte[] bArr = this.f14563c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f14564d >= this.f14565e) {
                    int i6 = this.f14561a.read(bArr, 0, bArr.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.f14564d = 0;
                    this.f14565e = i6;
                }
                for (int i7 = this.f14564d; i7 != this.f14565e; i7++) {
                    byte[] bArr2 = this.f14563c;
                    if (bArr2[i7] == 10) {
                        int i8 = this.f14564d;
                        if (i7 != i8) {
                            i5 = i7 - 1;
                            if (bArr2[i5] != 13) {
                                i5 = i7;
                            }
                        } else {
                            i5 = i7;
                        }
                        String str = new String(bArr2, i8, i5 - i8, this.f14562b.name());
                        this.f14564d = i7 + 1;
                        return str;
                    }
                }
                h hVar = new h(this, (this.f14565e - this.f14564d) + 80);
                while (true) {
                    byte[] bArr3 = this.f14563c;
                    int i9 = this.f14564d;
                    hVar.write(bArr3, i9, this.f14565e - i9);
                    this.f14565e = -1;
                    FileInputStream fileInputStream = this.f14561a;
                    byte[] bArr4 = this.f14563c;
                    int i10 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i10 == -1) {
                        throw new EOFException();
                    }
                    this.f14564d = 0;
                    this.f14565e = i10;
                    for (int i11 = 0; i11 != this.f14565e; i11++) {
                        byte[] bArr5 = this.f14563c;
                        if (bArr5[i11] == 10) {
                            int i12 = this.f14564d;
                            if (i11 != i12) {
                                hVar.write(bArr5, i12, i11 - i12);
                            }
                            this.f14564d = i11 + 1;
                            return hVar.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f14561a) {
            try {
                if (this.f14563c != null) {
                    this.f14563c = null;
                    this.f14561a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
