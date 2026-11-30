package h6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x0 extends androidx.media3.common.audio.n {
    private final float b;
    private final short c;
    private final int d;
    private final long e;
    private final long f;
    private int g;
    private boolean h;
    private int i;
    private long j;
    private int k;
    private byte[] l;
    private int m;
    private int n;
    private byte[] o;

    public x0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private int a(float f) {
        return b((int) f);
    }

    private int b(int i) {
        int i2 = this.g;
        return (i / i2) * i2;
    }

    private int c(int i, int i2) {
        int i3 = this.d;
        return i3 + ((((100 - i3) * (i * 1000)) / i2) / 1000);
    }

    private int d(int i, int i2) {
        return (((this.d - 100) * ((i * 1000) / i2)) / 1000) + 100;
    }

    private int e(int i) {
        int iF = ((f(this.f) - this.k) * this.g) - (this.l.length / 2);
        com.google.common.base.p.y(iF >= 0);
        return a(Math.min((i * this.b) + 0.5f, iF));
    }

    private int f(long j) {
        return (int) ((j * ((long) ((androidx.media3.common.audio.n) this).inputAudioFormat.a)) / 1000000);
    }

    private int g(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (j(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i = this.g;
                return ((iLimit / i) * i) + i;
            }
        }
        return byteBuffer.position();
    }

    private int h(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (j(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i = this.g;
                return i * (iPosition / i);
            }
        }
        return byteBuffer.limit();
    }

    private boolean j(byte b, byte b2) {
        return Math.abs(t(b, b2)) > this.c;
    }

    private void k(byte[] bArr, int i, int i2) {
        if (i2 == 3) {
            return;
        }
        for (int i3 = 0; i3 < i; i3 += 2) {
            q(bArr, i3, (t(bArr[i3 + 1], bArr[i3]) * (i2 == 0 ? d(i3, i - 1) : i2 == 2 ? c(i3, i - 1) : this.d)) / 100);
        }
    }

    private void l(ByteBuffer byteBuffer) {
        replaceOutputBuffer(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void m(byte[] bArr, int i, int i2) {
        com.google.common.base.p.g(i % this.g == 0, "byteOutput size is not aligned to frame size %s", i);
        k(bArr, i, i2);
        replaceOutputBuffer(i).put(bArr, 0, i).flip();
    }

    private void n(boolean z) {
        int length;
        int iE;
        int i = this.n;
        byte[] bArr = this.l;
        if (i == bArr.length || z) {
            if (this.k == 0) {
                if (z) {
                    o(i, 3);
                    length = i;
                } else {
                    com.google.common.base.p.y(i >= bArr.length / 2);
                    length = this.l.length / 2;
                    o(length, 0);
                }
                iE = length;
            } else if (z) {
                int length2 = i - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iE2 = e(length2) + (this.l.length / 2);
                o(iE2, 2);
                iE = iE2;
                length = length3;
            } else {
                length = i - (bArr.length / 2);
                iE = e(length);
                o(iE, 1);
            }
            com.google.common.base.p.B(length % this.g == 0, "bytesConsumed is not aligned to frame size: %s", length);
            com.google.common.base.p.y(i >= iE);
            this.n -= length;
            int i2 = this.m + length;
            this.m = i2;
            this.m = i2 % this.l.length;
            int i3 = this.k;
            int i4 = this.g;
            this.k = i3 + (iE / i4);
            this.j += (long) ((length - iE) / i4);
        }
    }

    private void o(int i, int i2) {
        if (i == 0) {
            return;
        }
        com.google.common.base.p.d(this.n >= i);
        if (i2 == 2) {
            int i3 = this.m;
            int i4 = this.n;
            int i5 = i3 + i4;
            byte[] bArr = this.l;
            if (i5 <= bArr.length) {
                System.arraycopy(bArr, (i3 + i4) - i, this.o, 0, i);
            } else {
                int length = i4 - (bArr.length - i3);
                if (length >= i) {
                    System.arraycopy(bArr, length - i, this.o, 0, i);
                } else {
                    int i10 = i - length;
                    System.arraycopy(bArr, bArr.length - i10, this.o, 0, i10);
                    System.arraycopy(this.l, 0, this.o, i10, length);
                }
            }
        } else {
            int i11 = this.m;
            int i12 = i11 + i;
            byte[] bArr2 = this.l;
            if (i12 <= bArr2.length) {
                System.arraycopy(bArr2, i11, this.o, 0, i);
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr2, i11, this.o, 0, length2);
                System.arraycopy(this.l, 0, this.o, length2, i - length2);
            }
        }
        com.google.common.base.p.g(i % this.g == 0, "sizeToOutput is not aligned to frame size: %s", i);
        com.google.common.base.p.y(this.m < this.l.length);
        m(this.o, i, i2);
    }

    private void p(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.l.length));
        int iG = g(byteBuffer);
        if (iG == byteBuffer.position()) {
            this.i = 1;
        } else {
            byteBuffer.limit(Math.min(iG, byteBuffer.capacity()));
            l(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void q(byte[] bArr, int i, int i2) {
        if (i2 >= 32767) {
            bArr[i] = -1;
            bArr[i + 1] = 127;
        } else if (i2 <= -32768) {
            bArr[i] = 0;
            bArr[i + 1] = -128;
        } else {
            bArr[i] = (byte) (i2 & 255);
            bArr[i + 1] = (byte) (i2 >> 8);
        }
    }

    private void s(ByteBuffer byteBuffer) {
        int length;
        int i;
        com.google.common.base.p.y(this.m < this.l.length);
        int iLimit = byteBuffer.limit();
        int iH = h(byteBuffer);
        int iPosition = iH - byteBuffer.position();
        int i2 = this.m;
        int i3 = this.n;
        int i4 = i2 + i3;
        byte[] bArr = this.l;
        if (i4 < bArr.length) {
            length = bArr.length - (i3 + i2);
            i = i2 + i3;
        } else {
            int length2 = i3 - (bArr.length - i2);
            length = i2 - length2;
            i = length2;
        }
        boolean z = iH < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.l, i, iMin);
        int i5 = this.n + iMin;
        this.n = i5;
        com.google.common.base.p.y(i5 <= this.l.length);
        boolean z2 = z && iPosition < length;
        n(z2);
        if (z2) {
            this.i = 0;
            this.k = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int t(byte b, byte b2) {
        return (b << 8) | (b2 & 255);
    }

    public long i() {
        return this.j;
    }

    public boolean isActive() {
        return super.isActive() && this.h;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.audio.l$c */
    protected androidx.media3.common.audio.l.a onConfigure(androidx.media3.common.audio.l.a aVar) throws androidx.media3.common.audio.l.c {
        if (aVar.c == 2) {
            return aVar.a == -1 ? androidx.media3.common.audio.l.a.e : aVar;
        }
        throw new androidx.media3.common.audio.l.c(aVar);
    }

    public void onFlush() {
        if (isActive()) {
            this.g = ((androidx.media3.common.audio.n) this).inputAudioFormat.b * 2;
            int iB = b(f(this.e) / 2) * 2;
            if (this.l.length != iB) {
                this.l = new byte[iB];
                this.o = new byte[iB];
            }
        }
        this.i = 0;
        this.j = 0L;
        this.k = 0;
        this.m = 0;
        this.n = 0;
    }

    public void onQueueEndOfStream() {
        if (this.n > 0) {
            n(true);
            this.k = 0;
        }
    }

    public void onReset() {
        this.h = false;
        byte[] bArr = z5.t0.f;
        this.l = bArr;
        this.o = bArr;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !hasPendingOutput()) {
            int i = this.i;
            if (i == 0) {
                p(byteBuffer);
            } else {
                if (i != 1) {
                    throw new IllegalStateException();
                }
                s(byteBuffer);
            }
        }
    }

    public void r(boolean z) {
        this.h = z;
    }

    public x0(long j, float f, long j2, int i, short s) {
        boolean z = false;
        this.k = 0;
        this.m = 0;
        this.n = 0;
        if (f >= 0.0f && f <= 1.0f) {
            z = true;
        }
        com.google.common.base.p.d(z);
        this.e = j;
        this.b = f;
        this.f = j2;
        this.d = i;
        this.c = s;
        byte[] bArr = z5.t0.f;
        this.l = bArr;
        this.o = bArr;
    }
}
