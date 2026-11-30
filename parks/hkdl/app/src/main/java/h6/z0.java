package h6;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z0 extends androidx.media3.common.audio.n {
    private int b;
    private int c;
    private boolean d;
    private int e;
    private byte[] f = z5.t0.f;
    private int g;
    private long h;

    public long a() {
        return this.h;
    }

    public void b() {
        this.h = 0L;
    }

    public void c(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public long getDurationAfterProcessorApplied(long j) {
        return Math.max(0L, j - z5.t0.j1(this.c + this.b, ((androidx.media3.common.audio.n) this).inputAudioFormat.a));
    }

    public ByteBuffer getOutput() {
        int i;
        if (super.isEnded() && (i = this.g) > 0) {
            replaceOutputBuffer(i).put(this.f, 0, this.g).flip();
            this.g = 0;
        }
        return super.getOutput();
    }

    public boolean isEnded() {
        return super.isEnded() && this.g == 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.audio.l$c */
    public androidx.media3.common.audio.l.a onConfigure(androidx.media3.common.audio.l.a aVar) throws androidx.media3.common.audio.l.c {
        if (!z5.t0.J0(aVar.c)) {
            throw new androidx.media3.common.audio.l.c(aVar);
        }
        this.d = true;
        return (this.b == 0 && this.c == 0) ? androidx.media3.common.audio.l.a.e : aVar;
    }

    protected void onFlush() {
        if (this.d) {
            this.d = false;
            int i = this.c;
            int i2 = ((androidx.media3.common.audio.n) this).inputAudioFormat.d;
            this.f = new byte[i * i2];
            this.e = this.b * i2;
        }
        this.g = 0;
    }

    protected void onQueueEndOfStream() {
        if (this.d) {
            int i = this.g;
            if (i > 0) {
                this.h += (long) (i / ((androidx.media3.common.audio.n) this).inputAudioFormat.d);
            }
            this.g = 0;
        }
    }

    protected void onReset() {
        this.f = z5.t0.f;
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.e);
        this.h += (long) (iMin / ((androidx.media3.common.audio.n) this).inputAudioFormat.d);
        this.e -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.e > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.g + i2) - this.f.length;
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(length);
        int iO = z5.t0.o(length, 0, this.g);
        byteBufferReplaceOutputBuffer.put(this.f, 0, iO);
        int iO2 = z5.t0.o(length - iO, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iO2);
        byteBufferReplaceOutputBuffer.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iO2;
        int i4 = this.g - iO;
        this.g = i4;
        byte[] bArr = this.f;
        System.arraycopy(bArr, iO, bArr, 0, i4);
        byteBuffer.get(this.f, this.g, i3);
        this.g += i3;
        byteBufferReplaceOutputBuffer.flip();
    }
}
