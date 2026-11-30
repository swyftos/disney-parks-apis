package com.renderheads.AVPro.Video;

import androidx.media3.common.audio.l;
import androidx.media3.common.audio.n;
import com.newrelic.agent.android.logging.MessageValidator;
import com.renderheads.resamplerh.Resample;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class ZeroingAudioProcessor extends n {
    private AudioBufferSink m_AudioBufferSink;
    private long m_DebugRunningCount;
    private int m_DebugRunningLog;
    private double m_DebugRunningTime;
    private ByteBuffer m_OutputBuffer;
    private float[] m_TempOutBuffer;
    private float[] m_afPullSamplesCachedBuffer;
    private boolean m_bInputEnded;
    private int m_iBufferSize;
    private int m_iInputChannelCount;
    private int m_iInputSampleRate;
    private int m_iOutputSampleRate;
    private int m_iPlayerIndex;
    private int m_iPullSamplesCachedBufferSize;

    public interface AudioBufferSink {
    }

    public ZeroingAudioProcessor() {
        this.m_AudioBufferSink = null;
        this.m_OutputBuffer = l.a;
        this.m_iPlayerIndex = -1;
        this.m_iBufferSize = 0;
        this.m_TempOutBuffer = null;
        this.m_afPullSamplesCachedBuffer = null;
        this.m_iPullSamplesCachedBufferSize = 0;
        this.m_bInputEnded = false;
        this.m_iOutputSampleRate = 0;
        this.m_iInputSampleRate = 0;
        this.m_iInputChannelCount = 0;
        this.m_DebugRunningTime = 0.0d;
        this.m_DebugRunningCount = 0L;
        this.m_DebugRunningLog = 0;
    }

    private void CreateAudioBuffers(int i, int i2, int i3, int i4, int i5) {
        AVPLog.Debug("encoding: {0}, channelCount: {1}, inputSampleRateHz: {2}, outputSampleRateHz: {3}, outputEncoding: {4}", GetNameForEncoding(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), GetNameForEncoding(i5));
        int i6 = (int) ((16 / 8.0f) * i4 * i2 * 5);
        boolean z = (this.m_iInputSampleRate == i3 && this.m_iInputChannelCount == i2 && this.m_iOutputSampleRate == i4) ? false : true;
        int i7 = this.m_iPlayerIndex;
        if (this.m_iBufferSize != i6) {
            Manager.AudioCaptureBuffer_Initialise(i7, i6);
            Manager.AudioCaptureBuffer_Reset(this.m_iPlayerIndex);
            this.m_iBufferSize = i6;
        } else if (!z) {
            return;
        }
        AVPLog.Debug("Resample.Initialise(m_iPlayerIndex: {0}, inputSampleRateHz: {1}, outputSampleRateHz: {2}, channelCount: {3}, quality: {4})", Integer.valueOf(this.m_iPlayerIndex), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2), 1);
        Resample.Initialise(this.m_iPlayerIndex, i3, i4, i2, 1);
    }

    private String GetNameForEncoding(int i) {
        if (i == 0) {
            return "ENCODING_INVALID";
        }
        if (i == 268435456) {
            return "ENCODING_PCM_16BIT_BIG_ENDIAN";
        }
        if (i == 1342177280) {
            return "ENCODING_PCM_24BIT_BIG_ENDIAN";
        }
        if (i == 1610612736) {
            return "ENCODING_PCM_32BIT_BIG_ENDIAN";
        }
        if (i == 2) {
            return "ENCODING_PCM_16BIT";
        }
        if (i == 3) {
            return "ENCODING_PCM_8BIT";
        }
        if (i == 4) {
            return "ENCODING_PCM_FLOAT";
        }
        if (i != 21) {
            return i != 22 ? "NO_VALUE" : "ENCODING_PCM_32BIT";
        }
        return "ENCODING_PCM_24BIT";
    }

    private void OfferBufferToAudioBuffer(ByteBuffer byteBuffer) {
        int i;
        byte[] bArr = null;
        if (this.m_iOutputSampleRate != ((n) this).inputAudioFormat.a) {
            if (!byteBuffer.hasArray()) {
                bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
            }
            byte[] bArr2 = bArr;
            int length = (bArr2 != null ? bArr2.length : byteBuffer.remaining()) / 2;
            float f = this.m_iOutputSampleRate;
            l.a aVar = ((n) this).inputAudioFormat;
            int i2 = (int) (((f / aVar.a) * length) + 0.5f);
            int i3 = aVar.b;
            int iFloor = i3 * ((int) Math.floor(Math.abs(i2 / i3)));
            float[] fArr = this.m_TempOutBuffer;
            int i4 = iFloor * 2;
            if (fArr.length < i4) {
                int length2 = fArr.length;
                while (length2 < i4) {
                    length2 += 10240;
                }
                this.m_TempOutBuffer = new float[length2];
            }
            Manager.AudioCaptureBuffer_OfferBytes(this.m_iPlayerIndex, this.m_TempOutBuffer, bArr2 != null ? Resample.Resample(this.m_iPlayerIndex, bArr2, 0, length, this.m_TempOutBuffer, iFloor, false) : Resample.Resample(this.m_iPlayerIndex, byteBuffer.array(), byteBuffer.arrayOffset(), length, this.m_TempOutBuffer, iFloor, false));
            return;
        }
        if (!byteBuffer.hasArray()) {
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
        }
        int length3 = bArr != null ? bArr.length : byteBuffer.limit() / 2;
        float[] fArr2 = this.m_TempOutBuffer;
        if (fArr2.length < length3) {
            int length4 = fArr2.length;
            while (length4 < length3) {
                length4 += 10240;
            }
            this.m_TempOutBuffer = new float[length4];
        }
        int i5 = 0;
        if (bArr == null) {
            int iLimit = byteBuffer.limit();
            i = 0;
            while (i5 < iLimit) {
                short s = (short) (((byteBuffer.get(i5 + 1) << 8) & 65280) | (byteBuffer.get(i5) & 255));
                if (s > 0) {
                    this.m_TempOutBuffer[i] = Math.max(Math.min(s * 3.051851E-5f, 1.0f), -1.0f);
                } else if (s < 0) {
                    this.m_TempOutBuffer[i] = Math.max(Math.min(s * 3.0517578E-5f, 1.0f), -1.0f);
                } else {
                    this.m_TempOutBuffer[i] = 0.0f;
                }
                i++;
                i5 += 2;
            }
        } else {
            int i6 = 0;
            while (i5 < bArr.length) {
                short s2 = (short) (((bArr[i5 + 1] << 8) & 65280) | (bArr[i5] & 255));
                if (s2 > 0) {
                    this.m_TempOutBuffer[i6] = Math.max(Math.min(s2 * 3.051851E-5f, 1.0f), -1.0f);
                } else if (s2 < 0) {
                    this.m_TempOutBuffer[i6] = Math.max(Math.min(s2 * 3.0517578E-5f, 1.0f), -1.0f);
                } else {
                    this.m_TempOutBuffer[i6] = 0.0f;
                }
                i6++;
                i5 += 2;
            }
            i = i6;
        }
        Manager.AudioCaptureBuffer_OfferBytes(this.m_iPlayerIndex, this.m_TempOutBuffer, i);
    }

    private void flushSinkIfActive() {
        isActive();
        Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex);
        if (isActive() && !this.m_bInputEnded) {
            AudioBufferSink audioBufferSink = this.m_AudioBufferSink;
            int i = ((n) this).inputAudioFormat.a;
            audioBufferSink.getClass();
            Resample.Flush(this.m_iPlayerIndex);
            Manager.AudioCaptureBuffer_Reset(this.m_iPlayerIndex);
        }
        this.m_bInputEnded = false;
    }

    public int GetAudioBufferedSampleCount() {
        return Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex);
    }

    public float[] PullAudioFromBuffer(int i, int i2) {
        if (i > Manager.AudioCaptureBuffer_GetSpaceUsed(this.m_iPlayerIndex)) {
            return null;
        }
        if (i > this.m_iPullSamplesCachedBufferSize) {
            this.m_iPullSamplesCachedBufferSize = i;
            this.m_afPullSamplesCachedBuffer = new float[i];
        }
        if (Manager.AudioCaptureBuffer_Poll(this.m_afPullSamplesCachedBuffer, i) == i) {
            return this.m_afPullSamplesCachedBuffer;
        }
        return null;
    }

    public void SetOutputSampleRate(int i) {
        ZeroingAudioProcessor zeroingAudioProcessor;
        int i2;
        if (this.m_iPlayerIndex > -1) {
            l.a aVar = ((n) this).inputAudioFormat;
            int i3 = aVar.a;
            if (i3 == this.m_iInputSampleRate && aVar.b == this.m_iInputChannelCount && i == this.m_iOutputSampleRate) {
                return;
            }
            int i4 = aVar.b;
            if (i4 > 0) {
                int i5 = aVar.c;
                zeroingAudioProcessor = this;
                i2 = i;
                zeroingAudioProcessor.CreateAudioBuffers(i5, i4, i3, i2, i5);
            } else {
                zeroingAudioProcessor = this;
                i2 = i;
            }
            l.a aVar2 = ((n) zeroingAudioProcessor).inputAudioFormat;
            zeroingAudioProcessor.m_iInputSampleRate = aVar2.a;
            zeroingAudioProcessor.m_iInputChannelCount = aVar2.b;
            zeroingAudioProcessor.m_iOutputSampleRate = i2;
        }
    }

    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j) {
        return super/*androidx.media3.common.audio.l*/.getDurationAfterProcessorApplied(j);
    }

    public l.a onConfigure(l.a aVar) {
        AVPLog.Debug("sampleRate: {0}, channelCount: {1}, encoding: {2}", Integer.valueOf(aVar.a), Integer.valueOf(aVar.b), GetNameForEncoding(aVar.c));
        this.m_bInputEnded = false;
        if (this.m_TempOutBuffer == null) {
            this.m_TempOutBuffer = new float[MessageValidator.MAX_MESSAGE_LEN];
        }
        if (this.m_iPlayerIndex < 0) {
            return aVar;
        }
        int i = aVar.c;
        CreateAudioBuffers(i, aVar.b, aVar.a, this.m_iOutputSampleRate, i);
        this.m_iInputSampleRate = aVar.a;
        this.m_iInputChannelCount = aVar.b;
        return aVar;
    }

    public void onFlush() {
        super.onFlush();
        flushSinkIfActive();
    }

    public void onQueueEndOfStream() {
        super.onQueueEndOfStream();
        this.m_bInputEnded = true;
    }

    public void onReset() {
        super.onReset();
        flushSinkIfActive();
    }

    public void queueInput(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        if (iRemaining != 0) {
            int iLimit = byteBuffer.limit();
            OfferBufferToAudioBuffer(byteBuffer);
            byteBuffer.position(iLimit);
            ByteBuffer byteBufferReplaceOutputBuffer = replaceOutputBuffer(iRemaining);
            for (int i = 0; i < iRemaining; i++) {
                byteBufferReplaceOutputBuffer.put((byte) 0);
            }
            byteBufferReplaceOutputBuffer.flip();
        }
    }

    public ZeroingAudioProcessor(int i, AudioBufferSink audioBufferSink) {
        this.m_AudioBufferSink = null;
        this.m_OutputBuffer = l.a;
        this.m_iBufferSize = 0;
        this.m_TempOutBuffer = null;
        this.m_afPullSamplesCachedBuffer = null;
        this.m_iPullSamplesCachedBufferSize = 0;
        this.m_bInputEnded = false;
        this.m_iOutputSampleRate = 0;
        this.m_iInputSampleRate = 0;
        this.m_iInputChannelCount = 0;
        this.m_DebugRunningTime = 0.0d;
        this.m_DebugRunningCount = 0L;
        this.m_DebugRunningLog = 0;
        this.m_iPlayerIndex = i;
        this.m_AudioBufferSink = (AudioBufferSink) z5.a.a(audioBufferSink);
        this.m_iPullSamplesCachedBufferSize = 2048;
        this.m_afPullSamplesCachedBuffer = new float[2048];
    }
}
