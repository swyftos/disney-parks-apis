package p265u3;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f54998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f54999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f55000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f55001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f55002e;

    /* JADX INFO: compiled from: StrictLineReader.java */
    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f54999b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() throws IOException {
        InputStream inputStream = this.f54998a;
        byte[] bArr = this.f55000c;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f55001d = 0;
        this.f55002e = i10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f54998a) {
            try {
                if (this.f55000c != null) {
                    this.f55000c = null;
                    this.f54998a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean h() {
        return this.f55002e == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String i() throws IOException {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f54998a) {
            try {
                if (this.f55000c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f55001d >= this.f55002e) {
                    c();
                }
                for (int i12 = this.f55001d; i12 != this.f55002e; i12++) {
                    byte[] bArr2 = this.f55000c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f55001d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f54999b.name());
                        this.f55001d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f55002e - this.f55001d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f55000c;
                    int i14 = this.f55001d;
                    aVar.write(bArr3, i14, this.f55002e - i14);
                    this.f55002e = -1;
                    c();
                    i10 = this.f55001d;
                    while (i10 != this.f55002e) {
                        bArr = this.f55000c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f55001d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f55001d = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f55004a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f54998a = inputStream;
        this.f54999b = charset;
        this.f55000c = new byte[i10];
    }
}
