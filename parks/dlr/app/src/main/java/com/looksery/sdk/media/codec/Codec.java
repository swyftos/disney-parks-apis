package com.looksery.sdk.media.codec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.looksery.sdk.media.decoder.FormatData;
import com.looksery.sdk.media.decoder.VideoDecoderResult;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface Codec {

    public interface Consumer {
        void consume(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo);
    }

    public interface OnCodecStopListener {
        void onCodecStop();
    }

    public interface OnOutputFormatListener {
        void onOutputFormatReader(MediaFormat mediaFormat);
    }

    public interface Provider {
        ReadBufferResult provide(ByteBuffer byteBuffer);
    }

    InputBufferState fill(Provider provider);

    FormatData getFormatData();

    String getName();

    MediaFormat getOutputFormat();

    long getPresentationTimeNanos();

    void restart();

    void setOnCodecStopListener(OnCodecStopListener onCodecStopListener);

    void setOnOutputFormatListener(OnOutputFormatListener onOutputFormatListener);

    void start(MediaFormat mediaFormat);

    void stop();

    VideoDecoderResult take(Consumer consumer);
}
