package com.braze.lrucache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInputStream f24039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Charset f24040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f24041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24043e;

    public i(FileInputStream fileInputStream, Charset charset) {
        charset.getClass();
        if (!charset.equals(j.f24044a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f24039a = fileInputStream;
        this.f24040b = charset;
        this.f24041c = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    public final String a() {
        int i10;
        synchronized (this.f24039a) {
            try {
                byte[] bArr = this.f24041c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f24042d >= this.f24043e) {
                    int i11 = this.f24039a.read(bArr, 0, bArr.length);
                    if (i11 == -1) {
                        throw new EOFException();
                    }
                    this.f24042d = 0;
                    this.f24043e = i11;
                }
                for (int i12 = this.f24042d; i12 != this.f24043e; i12++) {
                    byte[] bArr2 = this.f24041c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f24042d;
                        if (i12 != i13) {
                            i10 = i12 - 1;
                            if (bArr2[i10] != 13) {
                                i10 = i12;
                            }
                        } else {
                            i10 = i12;
                        }
                        String str = new String(bArr2, i13, i10 - i13, this.f24040b.name());
                        this.f24042d = i12 + 1;
                        return str;
                    }
                }
                h hVar = new h(this, (this.f24043e - this.f24042d) + 80);
                while (true) {
                    byte[] bArr3 = this.f24041c;
                    int i14 = this.f24042d;
                    hVar.write(bArr3, i14, this.f24043e - i14);
                    this.f24043e = -1;
                    FileInputStream fileInputStream = this.f24039a;
                    byte[] bArr4 = this.f24041c;
                    int i15 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i15 == -1) {
                        throw new EOFException();
                    }
                    this.f24042d = 0;
                    this.f24043e = i15;
                    for (int i16 = 0; i16 != this.f24043e; i16++) {
                        byte[] bArr5 = this.f24041c;
                        if (bArr5[i16] == 10) {
                            int i17 = this.f24042d;
                            if (i16 != i17) {
                                hVar.write(bArr5, i17, i16 - i17);
                            }
                            this.f24042d = i16 + 1;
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
        synchronized (this.f24039a) {
            try {
                if (this.f24041c != null) {
                    this.f24041c = null;
                    this.f24039a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
