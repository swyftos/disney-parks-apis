package androidx.media3.exoplayer.audio;

import N0.C0574a;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ChannelMappingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f10483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f10484j;

    h() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C0574a.e(this.f10484j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM = m(((iLimit - iPosition) / this.f9858b.f9851d) * this.f9859c.f9851d);
        while (iPosition < iLimit) {
            for (int i5 : iArr) {
                byteBufferM.putShort(byteBuffer.getShort((i5 * 2) + iPosition));
            }
            iPosition += this.f9858b.f9851d;
        }
        byteBuffer.position(iLimit);
        byteBufferM.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f10483i;
        if (iArr == null) {
            return AudioProcessor.a.f9847e;
        }
        if (aVar.f9850c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z4 = aVar.f9849b != iArr.length;
        int i5 = 0;
        while (i5 < iArr.length) {
            int i6 = iArr[i5];
            if (i6 >= aVar.f9849b) {
                throw new AudioProcessor.UnhandledAudioFormatException(aVar);
            }
            z4 |= i6 != i5;
            i5++;
        }
        return z4 ? new AudioProcessor.a(aVar.f9848a, iArr.length, 2) : AudioProcessor.a.f9847e;
    }

    @Override // androidx.media3.common.audio.b
    protected void j() {
        this.f10484j = this.f10483i;
    }

    @Override // androidx.media3.common.audio.b
    protected void l() {
        this.f10484j = null;
        this.f10483i = null;
    }

    public void n(int[] iArr) {
        this.f10483i = iArr;
    }
}
