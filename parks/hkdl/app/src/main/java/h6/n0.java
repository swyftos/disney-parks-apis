package h6;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class n0 extends androidx.media3.common.audio.n {
    private int[] b;
    private int[] c;

    public void a(int[] iArr) {
        this.b = iArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.audio.l$c */
    public androidx.media3.common.audio.l.a onConfigure(androidx.media3.common.audio.l.a aVar) throws androidx.media3.common.audio.l.c {
        int[] iArr = this.b;
        if (iArr == null) {
            return androidx.media3.common.audio.l.a.e;
        }
        if (!z5.t0.J0(aVar.c)) {
            throw new androidx.media3.common.audio.l.c(aVar);
        }
        boolean z = aVar.b != iArr.length;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            if (i2 >= aVar.b) {
                throw new androidx.media3.common.audio.l.c("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z |= i2 != i;
            i++;
        }
        return z ? new androidx.media3.common.audio.l.a(aVar.a, iArr.length, aVar.c) : androidx.media3.common.audio.l.a.e;
    }

    protected void onFlush() {
        this.c = this.b;
    }

    protected void onReset() {
        this.c = null;
        this.b = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) com.google.common.base.p.s(this.c);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(((iLimit - iPosition) / ((androidx.media3.common.audio.n) this).inputAudioFormat.d) * ((androidx.media3.common.audio.n) this).outputAudioFormat.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                int iQ = (z5.t0.Q(((androidx.media3.common.audio.n) this).inputAudioFormat.c) * i) + iPosition;
                int i2 = ((androidx.media3.common.audio.n) this).inputAudioFormat.c;
                if (i2 == 2) {
                    byteBufferReplaceOutputBuffer.putShort(byteBuffer.getShort(iQ));
                } else if (i2 == 3) {
                    byteBufferReplaceOutputBuffer.put(byteBuffer.get(iQ));
                } else if (i2 == 4) {
                    byteBufferReplaceOutputBuffer.putFloat(byteBuffer.getFloat(iQ));
                } else if (i2 == 21) {
                    z5.t0.h1(byteBufferReplaceOutputBuffer, z5.t0.f0(byteBuffer, iQ));
                } else {
                    if (i2 != 22) {
                        if (i2 == 268435456) {
                            byteBufferReplaceOutputBuffer.putShort(byteBuffer.getShort(iQ));
                        } else if (i2 == 1342177280) {
                            z5.t0.h1(byteBufferReplaceOutputBuffer, z5.t0.f0(byteBuffer, iQ));
                        } else if (i2 != 1610612736) {
                            throw new IllegalStateException("Unexpected encoding: " + ((androidx.media3.common.audio.n) this).inputAudioFormat.c);
                        }
                    }
                    byteBufferReplaceOutputBuffer.putInt(byteBuffer.getInt(iQ));
                }
            }
            iPosition += ((androidx.media3.common.audio.n) this).inputAudioFormat.d;
        }
        byteBuffer.position(iLimit);
        byteBufferReplaceOutputBuffer.flip();
    }
}
