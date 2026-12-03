package androidx.media3.common.audio;

import N0.G;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ToInt16PcmAudioProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e extends b {
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    @Override // androidx.media3.common.audio.AudioProcessor
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i5 = iLimit - iPosition;
        int i6 = this.f9858b.f9850c;
        if (i6 == 3) {
            i5 *= 2;
        } else if (i6 == 4) {
            i5 /= 2;
        } else {
            if (i6 != 21) {
                if (i6 == 22) {
                    i5 /= 2;
                } else if (i6 != 268435456) {
                    if (i6 != 1342177280) {
                        if (i6 != 1610612736) {
                            throw new IllegalStateException();
                        }
                        i5 /= 2;
                    }
                }
            }
            i5 /= 3;
            i5 *= 2;
        }
        ByteBuffer byteBufferM = m(i5);
        int i7 = this.f9858b.f9850c;
        if (i7 == 3) {
            while (iPosition < iLimit) {
                byteBufferM.put((byte) 0);
                byteBufferM.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i7 == 4) {
            while (iPosition < iLimit) {
                short sN = (short) (G.n(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM.put((byte) (sN & 255));
                byteBufferM.put((byte) ((sN >> 8) & 255));
                iPosition += 4;
            }
        } else if (i7 == 21) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i7 == 22) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 2));
                byteBufferM.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i7 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i7 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else {
            if (i7 != 1610612736) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferM.put(byteBuffer.get(iPosition + 1));
                byteBufferM.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a i(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i5 = aVar.f9850c;
        if (i5 == 3 || i5 == 2 || i5 == 268435456 || i5 == 21 || i5 == 1342177280 || i5 == 22 || i5 == 1610612736 || i5 == 4) {
            return i5 != 2 ? new AudioProcessor.a(aVar.f9848a, aVar.f9849b, 2) : AudioProcessor.a.f9847e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }
}
