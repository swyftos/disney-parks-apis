package androidx.media3.exoplayer.audio;

import N0.G;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class n extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f10519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f10523m = G.f3057f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10524n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f10525o;

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean d() {
        return super.d() && this.f10524n == 0;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        int i5;
        if (super.d() && (i5 = this.f10524n) > 0) {
            m(i5).put(this.f10523m, 0, this.f10524n).flip();
            this.f10524n = 0;
        }
        return super.e();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i5 = iLimit - iPosition;
        if (i5 == 0) {
            return;
        }
        int iMin = Math.min(i5, this.f10522l);
        this.f10525o += (long) (iMin / this.f9858b.f9851d);
        this.f10522l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f10522l > 0) {
            return;
        }
        int i6 = i5 - iMin;
        int length = (this.f10524n + i6) - this.f10523m.length;
        ByteBuffer byteBufferM = m(length);
        int iO = G.o(length, 0, this.f10524n);
        byteBufferM.put(this.f10523m, 0, iO);
        int iO2 = G.o(length - iO, 0, i6);
        byteBuffer.limit(byteBuffer.position() + iO2);
        byteBufferM.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i7 = i6 - iO2;
        int i8 = this.f10524n - iO;
        this.f10524n = i8;
        byte[] bArr = this.f10523m;
        System.arraycopy(bArr, iO, bArr, 0, i8);
        byteBuffer.get(this.f10523m, this.f10524n, i7);
        this.f10524n += i7;
        byteBufferM.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f9850c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f10521k = true;
        return (this.f10519i == 0 && this.f10520j == 0) ? AudioProcessor.a.f9847e : aVar;
    }

    @Override // androidx.media3.common.audio.b
    protected void j() {
        if (this.f10521k) {
            this.f10521k = false;
            int i5 = this.f10520j;
            int i6 = this.f9858b.f9851d;
            this.f10523m = new byte[i5 * i6];
            this.f10522l = this.f10519i * i6;
        }
        this.f10524n = 0;
    }

    @Override // androidx.media3.common.audio.b
    protected void k() {
        if (this.f10521k) {
            int i5 = this.f10524n;
            if (i5 > 0) {
                this.f10525o += (long) (i5 / this.f9858b.f9851d);
            }
            this.f10524n = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    protected void l() {
        this.f10523m = G.f3057f;
    }

    public long n() {
        return this.f10525o;
    }

    public void o() {
        this.f10525o = 0L;
    }

    public void p(int i5, int i6) {
        this.f10519i = i5;
        this.f10520j = i6;
    }
}
