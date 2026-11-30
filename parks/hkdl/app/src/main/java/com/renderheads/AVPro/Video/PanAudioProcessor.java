package com.renderheads.AVPro.Video;

import androidx.media3.common.audio.l;
import androidx.media3.common.audio.n;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class PanAudioProcessor extends n {
    private AudioInfoListener m_AudioInfoListener;
    private float m_fPan = 0.0f;

    public PanAudioProcessor(AudioInfoListener audioInfoListener) {
        this.m_AudioInfoListener = audioInfoListener;
    }

    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j) {
        return super/*androidx.media3.common.audio.l*/.getDurationAfterProcessorApplied(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.audio.l$c */
    public l.a onConfigure(l.a aVar) throws l.c {
        AudioInfoListener audioInfoListener = this.m_AudioInfoListener;
        if (audioInfoListener != null) {
            audioInfoListener.NumberOfChannelsChanged(aVar.b);
        }
        if (aVar.c == 2) {
            return new l.a(aVar.a, aVar.b, 2);
        }
        throw new l.c(aVar);
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int i;
        if (((n) this).inputAudioFormat.b != 2) {
            int iRemaining = byteBuffer.remaining();
            if (iRemaining > 0) {
                replaceOutputBuffer(iRemaining).put(byteBuffer).flip();
                return;
            }
            return;
        }
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(((iLimit - iPosition) / ((n) this).inputAudioFormat.d) * ((n) this).outputAudioFormat.d);
        float fMax = Math.max(Math.min(Math.abs(this.m_fPan - 1.0f), 1.0f), 0.0f);
        float fMax2 = Math.max(Math.min(this.m_fPan + 1.0f, 1.0f), 0.0f);
        while (iPosition < iLimit) {
            int i2 = 0;
            float f = fMax;
            while (true) {
                i = ((n) this).inputAudioFormat.b;
                if (i2 < i) {
                    byteBufferReplaceOutputBuffer.putShort((short) (byteBuffer.getShort((i2 * 2) + iPosition) * f));
                    i2++;
                    f = fMax2;
                }
            }
            iPosition += i * 2;
        }
        byteBuffer.position(iLimit);
        byteBufferReplaceOutputBuffer.flip();
    }

    public void setPan(float f) {
        this.m_fPan = Math.max(-1.0f, Math.min(1.0f, f));
    }
}
