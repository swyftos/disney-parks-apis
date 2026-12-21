package S0;

import M0.C1466a;
import M0.G;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SilenceSkippingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f10988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f10989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f10990k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f10991l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f10992m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10993n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10994o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f10995p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f10996q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10997r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f10998s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10999t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11000u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f11001v;

    public B() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private void A(boolean z10) {
        int length;
        int iR;
        int i10 = this.f11000u;
        byte[] bArr = this.f10998s;
        if (i10 == bArr.length || z10) {
            if (this.f10997r == 0) {
                if (z10) {
                    B(i10, 3);
                    length = i10;
                } else {
                    C1466a.g(i10 >= bArr.length / 2);
                    length = this.f10998s.length / 2;
                    B(length, 0);
                }
                iR = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iR2 = r(length2) + (this.f10998s.length / 2);
                B(iR2, 2);
                iR = iR2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iR = r(length);
                B(iR, 1);
            }
            C1466a.h(length % this.f10993n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            C1466a.g(i10 >= iR);
            this.f11000u -= length;
            int i11 = this.f10999t + length;
            this.f10999t = i11;
            this.f10999t = i11 % this.f10998s.length;
            int i12 = this.f10997r;
            int i13 = this.f10993n;
            this.f10997r = i12 + (iR / i13);
            this.f10996q += (long) ((length - iR) / i13);
        }
    }

    private void B(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        C1466a.a(this.f11000u >= i10);
        if (i11 == 2) {
            int i12 = this.f10999t;
            int i13 = this.f11000u;
            int i14 = i12 + i13;
            byte[] bArr = this.f10998s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f11001v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f11001v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f11001v, 0, i15);
                    System.arraycopy(this.f10998s, 0, this.f11001v, i15, length);
                }
            }
        } else {
            int i16 = this.f10999t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f10998s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f11001v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f11001v, 0, length2);
                System.arraycopy(this.f10998s, 0, this.f11001v, length2, i10 - length2);
            }
        }
        C1466a.b(i10 % this.f10993n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        C1466a.g(this.f10999t < this.f10998s.length);
        z(this.f11001v, i10, i11);
    }

    private void C(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f10998s.length));
        int iT = t(byteBuffer);
        if (iT == byteBuffer.position()) {
            this.f10995p = 1;
        } else {
            byteBuffer.limit(Math.min(iT, byteBuffer.capacity()));
            y(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void D(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void F(ByteBuffer byteBuffer) {
        int length;
        int i10;
        C1466a.g(this.f10999t < this.f10998s.length);
        int iLimit = byteBuffer.limit();
        int iU = u(byteBuffer);
        int iPosition = iU - byteBuffer.position();
        int i11 = this.f10999t;
        int i12 = this.f11000u;
        int i13 = i11 + i12;
        byte[] bArr = this.f10998s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iU < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f10998s, i10, iMin);
        int i14 = this.f11000u + iMin;
        this.f11000u = i14;
        C1466a.g(i14 <= this.f10998s.length);
        boolean z11 = z10 && iPosition < length;
        A(z11);
        if (z11) {
            this.f10995p = 0;
            this.f10997r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int G(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    private int n(float f10) {
        return o((int) f10);
    }

    private int o(int i10) {
        int i11 = this.f10993n;
        return (i10 / i11) * i11;
    }

    private int p(int i10, int i11) {
        int i12 = this.f10990k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    private int q(int i10, int i11) {
        return (((this.f10990k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    private int r(int i10) {
        int iS = ((s(this.f10992m) - this.f10997r) * this.f10993n) - (this.f10998s.length / 2);
        C1466a.g(iS >= 0);
        return n(Math.min((i10 * this.f10988i) + 0.5f, iS));
    }

    private int s(long j10) {
        return (int) ((j10 * ((long) this.f19210b.f19200a)) / 1000000);
    }

    private int t(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (w(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f10993n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    private int u(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (w(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f10993n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private boolean w(byte b10, byte b11) {
        return Math.abs(G(b10, b11)) > this.f10989j;
    }

    private void x(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            D(bArr, i12, (G(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? q(i12, i10 - 1) : i11 == 2 ? p(i12, i10 - 1) : this.f10990k)) / 100);
        }
    }

    private void y(ByteBuffer byteBuffer) {
        m(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void z(byte[] bArr, int i10, int i11) {
        C1466a.b(i10 % this.f10993n == 0, "byteOutput size is not aligned to frame size " + i10);
        x(bArr, i10, i11);
        m(i10).put(bArr, 0, i10).flip();
    }

    public void E(boolean z10) {
        this.f10994o = z10;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean a() {
        return super.a() && this.f10994o;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !c()) {
            int i10 = this.f10995p;
            if (i10 == 0) {
                C(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                F(byteBuffer);
            }
        }
    }

    @Override // androidx.media3.common.audio.b
    protected AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f19202c == 2) {
            return aVar.f19200a == -1 ? AudioProcessor.a.f19199e : aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.b
    public void j() {
        if (a()) {
            this.f10993n = this.f19210b.f19201b * 2;
            int iO = o(s(this.f10991l) / 2) * 2;
            if (this.f10998s.length != iO) {
                this.f10998s = new byte[iO];
                this.f11001v = new byte[iO];
            }
        }
        this.f10995p = 0;
        this.f10996q = 0L;
        this.f10997r = 0;
        this.f10999t = 0;
        this.f11000u = 0;
    }

    @Override // androidx.media3.common.audio.b
    public void k() {
        if (this.f11000u > 0) {
            A(true);
            this.f10997r = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    public void l() {
        this.f10994o = false;
        byte[] bArr = G.f7404f;
        this.f10998s = bArr;
        this.f11001v = bArr;
    }

    public long v() {
        return this.f10996q;
    }

    public B(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f10997r = 0;
        this.f10999t = 0;
        this.f11000u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        C1466a.a(z10);
        this.f10991l = j10;
        this.f10988i = f10;
        this.f10992m = j11;
        this.f10990k = i10;
        this.f10989j = s10;
        byte[] bArr = G.f7404f;
        this.f10998s = bArr;
        this.f11001v = bArr;
    }
}
