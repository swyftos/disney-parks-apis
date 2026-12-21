package androidx.media3.exoplayer.audio;

import M0.C1466a;
import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ChannelMappingAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class h extends androidx.media3.common.audio.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f19835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f19836j;

    h() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C1466a.e(this.f19836j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM = m(((iLimit - iPosition) / this.f19210b.f19203d) * this.f19211c.f19203d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferM.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f19210b.f19203d;
        }
        byteBuffer.position(iLimit);
        byteBufferM.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f19835i;
        if (iArr == null) {
            return AudioProcessor.a.f19199e;
        }
        if (aVar.f19202c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z10 = aVar.f19201b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f19201b) {
                throw new AudioProcessor.UnhandledAudioFormatException(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new AudioProcessor.a(aVar.f19200a, iArr.length, 2) : AudioProcessor.a.f19199e;
    }

    @Override // androidx.media3.common.audio.b
    protected void j() {
        this.f19836j = this.f19835i;
    }

    @Override // androidx.media3.common.audio.b
    protected void l() {
        this.f19836j = null;
        this.f19835i = null;
    }

    public void n(int[] iArr) {
        this.f19835i = iArr;
    }
}
