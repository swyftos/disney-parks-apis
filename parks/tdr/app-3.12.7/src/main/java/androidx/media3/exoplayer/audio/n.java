package androidx.media3.exoplayer.audio;

import M0.G;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: TrimmingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class n extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f19871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f19872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19873k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f19875m = G.f7404f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f19876n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f19877o;

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean d() {
        return super.d() && this.f19876n == 0;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer e() {
        int i10;
        if (super.d() && (i10 = this.f19876n) > 0) {
            m(i10).put(this.f19875m, 0, this.f19876n).flip();
            this.f19876n = 0;
        }
        return super.e();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f19874l);
        this.f19877o += (long) (iMin / this.f19210b.f19203d);
        this.f19874l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f19874l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f19876n + i11) - this.f19875m.length;
        ByteBuffer byteBufferM = m(length);
        int iO = G.o(length, 0, this.f19876n);
        byteBufferM.put(this.f19875m, 0, iO);
        int iO2 = G.o(length - iO, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iO2);
        byteBufferM.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iO2;
        int i13 = this.f19876n - iO;
        this.f19876n = i13;
        byte[] bArr = this.f19875m;
        System.arraycopy(bArr, iO, bArr, 0, i13);
        byteBuffer.get(this.f19875m, this.f19876n, i12);
        this.f19876n += i12;
        byteBufferM.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f19202c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f19873k = true;
        return (this.f19871i == 0 && this.f19872j == 0) ? AudioProcessor.a.f19199e : aVar;
    }

    @Override // androidx.media3.common.audio.b
    protected void j() {
        if (this.f19873k) {
            this.f19873k = false;
            int i10 = this.f19872j;
            int i11 = this.f19210b.f19203d;
            this.f19875m = new byte[i10 * i11];
            this.f19874l = this.f19871i * i11;
        }
        this.f19876n = 0;
    }

    @Override // androidx.media3.common.audio.b
    protected void k() {
        if (this.f19873k) {
            int i10 = this.f19876n;
            if (i10 > 0) {
                this.f19877o += (long) (i10 / this.f19210b.f19203d);
            }
            this.f19876n = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    protected void l() {
        this.f19875m = G.f7404f;
    }

    public long n() {
        return this.f19877o;
    }

    public void o() {
        this.f19877o = 0L;
    }

    public void p(int i10, int i11) {
        this.f19871i = i10;
        this.f19872j = i11;
    }
}
