package p107v3;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f20420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f20421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f20422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20424e;

    /* JADX INFO: compiled from: StrictLineReader.java */
    class a extends ByteArrayOutputStream {
        a(int i5) {
            super(i5);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i5 = ((ByteArrayOutputStream) this).count;
            if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                i5--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i5, b.this.f20421b.name());
            } catch (UnsupportedEncodingException e5) {
                throw new AssertionError(e5);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void c() throws IOException {
        InputStream inputStream = this.f20420a;
        byte[] bArr = this.f20422c;
        int i5 = inputStream.read(bArr, 0, bArr.length);
        if (i5 == -1) {
            throw new EOFException();
        }
        this.f20423d = 0;
        this.f20424e = i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f20420a) {
            try {
                if (this.f20422c != null) {
                    this.f20422c = null;
                    this.f20420a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean h() {
        return this.f20424e == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String i() throws IOException {
        int i5;
        byte[] bArr;
        int i6;
        synchronized (this.f20420a) {
            try {
                if (this.f20422c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f20423d >= this.f20424e) {
                    c();
                }
                for (int i7 = this.f20423d; i7 != this.f20424e; i7++) {
                    byte[] bArr2 = this.f20422c;
                    if (bArr2[i7] == 10) {
                        int i8 = this.f20423d;
                        if (i7 != i8) {
                            i6 = i7 - 1;
                            if (bArr2[i6] != 13) {
                                i6 = i7;
                            }
                        } else {
                            i6 = i7;
                        }
                        String str = new String(bArr2, i8, i6 - i8, this.f20421b.name());
                        this.f20423d = i7 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f20424e - this.f20423d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f20422c;
                    int i9 = this.f20423d;
                    aVar.write(bArr3, i9, this.f20424e - i9);
                    this.f20424e = -1;
                    c();
                    i5 = this.f20423d;
                    while (i5 != this.f20424e) {
                        bArr = this.f20422c;
                        if (bArr[i5] == 10) {
                            break loop1;
                        }
                        i5++;
                    }
                }
                int i10 = this.f20423d;
                if (i5 != i10) {
                    aVar.write(bArr, i10, i5 - i10);
                }
                this.f20423d = i5 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(InputStream inputStream, int i5, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f20426a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f20420a = inputStream;
        this.f20421b = charset;
        this.f20422c = new byte[i5];
    }
}
