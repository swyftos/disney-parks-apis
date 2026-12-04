package T0;

import N0.C0574a;
import N0.G;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SilenceSkippingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f4233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f4234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f4235k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f4236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f4237m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4238n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f4239o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4240p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f4241q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4242r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f4243s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f4244t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f4245u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f4246v;

    public B() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    private void A(boolean z4) {
        int length;
        int iR;
        int i5 = this.f4245u;
        byte[] bArr = this.f4243s;
        if (i5 == bArr.length || z4) {
            if (this.f4242r == 0) {
                if (z4) {
                    B(i5, 3);
                    length = i5;
                } else {
                    C0574a.g(i5 >= bArr.length / 2);
                    length = this.f4243s.length / 2;
                    B(length, 0);
                }
                iR = length;
            } else if (z4) {
                int length2 = i5 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iR2 = r(length2) + (this.f4243s.length / 2);
                B(iR2, 2);
                iR = iR2;
                length = length3;
            } else {
                length = i5 - (bArr.length / 2);
                iR = r(length);
                B(iR, 1);
            }
            C0574a.h(length % this.f4238n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            C0574a.g(i5 >= iR);
            this.f4245u -= length;
            int i6 = this.f4244t + length;
            this.f4244t = i6;
            this.f4244t = i6 % this.f4243s.length;
            int i7 = this.f4242r;
            int i8 = this.f4238n;
            this.f4242r = i7 + (iR / i8);
            this.f4241q += (long) ((length - iR) / i8);
        }
    }

    private void B(int i5, int i6) {
        if (i5 == 0) {
            return;
        }
        C0574a.a(this.f4245u >= i5);
        if (i6 == 2) {
            int i7 = this.f4244t;
            int i8 = this.f4245u;
            int i9 = i7 + i8;
            byte[] bArr = this.f4243s;
            if (i9 <= bArr.length) {
                System.arraycopy(bArr, (i7 + i8) - i5, this.f4246v, 0, i5);
            } else {
                int length = i8 - (bArr.length - i7);
                if (length >= i5) {
                    System.arraycopy(bArr, length - i5, this.f4246v, 0, i5);
                } else {
                    int i10 = i5 - length;
                    System.arraycopy(bArr, bArr.length - i10, this.f4246v, 0, i10);
                    System.arraycopy(this.f4243s, 0, this.f4246v, i10, length);
                }
            }
        } else {
            int i11 = this.f4244t;
            int i12 = i11 + i5;
            byte[] bArr2 = this.f4243s;
            if (i12 <= bArr2.length) {
                System.arraycopy(bArr2, i11, this.f4246v, 0, i5);
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr2, i11, this.f4246v, 0, length2);
                System.arraycopy(this.f4243s, 0, this.f4246v, length2, i5 - length2);
            }
        }
        C0574a.b(i5 % this.f4238n == 0, "sizeToOutput is not aligned to frame size: " + i5);
        C0574a.g(this.f4244t < this.f4243s.length);
        z(this.f4246v, i5, i6);
    }

    private void C(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f4243s.length));
        int iT = t(byteBuffer);
        if (iT == byteBuffer.position()) {
            this.f4240p = 1;
        } else {
            byteBuffer.limit(Math.min(iT, byteBuffer.capacity()));
            y(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void D(byte[] bArr, int i5, int i6) {
        if (i6 >= 32767) {
            bArr[i5] = -1;
            bArr[i5 + 1] = 127;
        } else if (i6 <= -32768) {
            bArr[i5] = 0;
            bArr[i5 + 1] = -128;
        } else {
            bArr[i5] = (byte) (i6 & 255);
            bArr[i5 + 1] = (byte) (i6 >> 8);
        }
    }

    private void F(ByteBuffer byteBuffer) {
        int length;
        int i5;
        C0574a.g(this.f4244t < this.f4243s.length);
        int iLimit = byteBuffer.limit();
        int iU = u(byteBuffer);
        int iPosition = iU - byteBuffer.position();
        int i6 = this.f4244t;
        int i7 = this.f4245u;
        int i8 = i6 + i7;
        byte[] bArr = this.f4243s;
        if (i8 < bArr.length) {
            length = bArr.length - (i7 + i6);
            i5 = i6 + i7;
        } else {
            int length2 = i7 - (bArr.length - i6);
            length = i6 - length2;
            i5 = length2;
        }
        boolean z4 = iU < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f4243s, i5, iMin);
        int i9 = this.f4245u + iMin;
        this.f4245u = i9;
        C0574a.g(i9 <= this.f4243s.length);
        boolean z5 = z4 && iPosition < length;
        A(z5);
        if (z5) {
            this.f4240p = 0;
            this.f4242r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int G(byte b5, byte b6) {
        return (b5 << 8) | (b6 & 255);
    }

    private int n(float f5) {
        return o((int) f5);
    }

    private int o(int i5) {
        int i6 = this.f4238n;
        return (i5 / i6) * i6;
    }

    private int p(int i5, int i6) {
        int i7 = this.f4235k;
        return i7 + ((((100 - i7) * (i5 * 1000)) / i6) / 1000);
    }

    private int q(int i5, int i6) {
        return (((this.f4235k - 100) * ((i5 * 1000) / i6)) / 1000) + 100;
    }

    private int r(int i5) {
        int iS = ((s(this.f4237m) - this.f4242r) * this.f4238n) - (this.f4243s.length / 2);
        C0574a.g(iS >= 0);
        return n(Math.min((i5 * this.f4233i) + 0.5f, iS));
    }

    private int s(long j5) {
        return (int) ((j5 * ((long) this.f9858b.f9848a)) / 1000000);
    }

    private int t(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (w(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i5 = this.f4238n;
                return ((iLimit / i5) * i5) + i5;
            }
        }
        return byteBuffer.position();
    }

    private int u(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (w(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i5 = this.f4238n;
                return i5 * (iPosition / i5);
            }
        }
        return byteBuffer.limit();
    }

    private boolean w(byte b5, byte b6) {
        return Math.abs(G(b5, b6)) > this.f4234j;
    }

    private void x(byte[] bArr, int i5, int i6) {
        if (i6 == 3) {
            return;
        }
        for (int i7 = 0; i7 < i5; i7 += 2) {
            D(bArr, i7, (G(bArr[i7 + 1], bArr[i7]) * (i6 == 0 ? q(i7, i5 - 1) : i6 == 2 ? p(i7, i5 - 1) : this.f4235k)) / 100);
        }
    }

    private void y(ByteBuffer byteBuffer) {
        m(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void z(byte[] bArr, int i5, int i6) {
        C0574a.b(i5 % this.f4238n == 0, "byteOutput size is not aligned to frame size " + i5);
        x(bArr, i5, i6);
        m(i5).put(bArr, 0, i5).flip();
    }

    public void E(boolean z4) {
        this.f4239o = z4;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean a() {
        return super.a() && this.f4239o;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !b()) {
            int i5 = this.f4240p;
            if (i5 == 0) {
                C(byteBuffer);
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException();
                }
                F(byteBuffer);
            }
        }
    }

    @Override // androidx.media3.common.audio.b
    protected AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f9850c == 2) {
            return aVar.f9848a == -1 ? AudioProcessor.a.f9847e : aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.b
    public void j() {
        if (a()) {
            this.f4238n = this.f9858b.f9849b * 2;
            int iO = o(s(this.f4236l) / 2) * 2;
            if (this.f4243s.length != iO) {
                this.f4243s = new byte[iO];
                this.f4246v = new byte[iO];
            }
        }
        this.f4240p = 0;
        this.f4241q = 0L;
        this.f4242r = 0;
        this.f4244t = 0;
        this.f4245u = 0;
    }

    @Override // androidx.media3.common.audio.b
    public void k() {
        if (this.f4245u > 0) {
            A(true);
            this.f4242r = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    public void l() {
        this.f4239o = false;
        byte[] bArr = G.f3057f;
        this.f4243s = bArr;
        this.f4246v = bArr;
    }

    public long v() {
        return this.f4241q;
    }

    public B(long j5, float f5, long j6, int i5, short s5) {
        boolean z4 = false;
        this.f4242r = 0;
        this.f4244t = 0;
        this.f4245u = 0;
        if (f5 >= 0.0f && f5 <= 1.0f) {
            z4 = true;
        }
        C0574a.a(z4);
        this.f4236l = j5;
        this.f4233i = f5;
        this.f4237m = j6;
        this.f4235k = i5;
        this.f4234j = s5;
        byte[] bArr = G.f3057f;
        this.f4243s = bArr;
        this.f4246v = bArr;
    }
}
