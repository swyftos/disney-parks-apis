package androidx.media3.common.audio;

import java.nio.ByteBuffer;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class q extends n {
    @Override // androidx.media3.common.audio.n
    public l.a onConfigure(l.a aVar) throws l.c {
        int i6 = aVar.f8811c;
        if (i6 == 3 || i6 == 2 || i6 == 268435456 || i6 == 21 || i6 == 1342177280 || i6 == 22 || i6 == 1610612736 || i6 == 4) {
            return i6 != 2 ? new l.a(aVar.f8809a, aVar.f8810b, 2) : l.a.f8808e;
        }
        throw new l.c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    @Override // androidx.media3.common.audio.l
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i6 = iLimit - iPosition;
        int i7 = this.inputAudioFormat.f8811c;
        if (i7 == 3) {
            i6 *= 2;
        } else if (i7 == 4) {
            i6 /= 2;
        } else {
            if (i7 != 21) {
                if (i7 == 22) {
                    i6 /= 2;
                } else if (i7 != 268435456) {
                    if (i7 != 1342177280) {
                        if (i7 != 1610612736) {
                            throw new IllegalStateException();
                        }
                        i6 /= 2;
                    }
                }
            }
            i6 /= 3;
            i6 *= 2;
        }
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(i6);
        int i8 = this.inputAudioFormat.f8811c;
        if (i8 == 3) {
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put((byte) 0);
                byteBufferReplaceOutputBuffer.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i8 == 4) {
            while (iPosition < iLimit) {
                short sN = (short) (t0.n(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferReplaceOutputBuffer.put((byte) (sN & 255));
                byteBufferReplaceOutputBuffer.put((byte) ((sN >> 8) & 255));
                iPosition += 4;
            }
        } else if (i8 == 21) {
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 1));
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i8 == 22) {
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 2));
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i8 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 1));
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i8 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 1));
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i8 != 1610612736) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition + 1));
                byteBufferReplaceOutputBuffer.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferReplaceOutputBuffer.flip();
    }
}
