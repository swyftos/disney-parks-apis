package com.looksery.sdk.media.decoder;

import android.media.MediaCodec;
import com.looksery.sdk.media.codec.Codec;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class VideoConsumer {
    private static final String TAG = "VideoConsumer";
    private ByteBuffer byteBuffer;
    private final Codec codec;
    private VideoDecoderResult result = VideoDecoderResult.NO_RESULT;
    private final Codec.Consumer consumer = new Codec.Consumer() { // from class: com.looksery.sdk.media.decoder.VideoConsumer.1
        @Override // com.looksery.sdk.media.codec.Codec.Consumer
        public final void consume(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
            if (VideoConsumer.this.byteBuffer == null) {
                VideoConsumer.this.byteBuffer = ByteBuffer.allocateDirect(byteBuffer.capacity());
            }
            VideoConsumer.this.byteBuffer.position(0);
            VideoConsumer.this.byteBuffer.put(byteBuffer);
        }
    };

    public VideoConsumer(Codec codec) {
        this.codec = codec;
    }

    public final long getPresentationTimeNanos() {
        return this.codec.getPresentationTimeNanos();
    }

    public final VideoDecoderResult getResultState() {
        return this.result;
    }

    public final ByteBuffer read() {
        try {
            VideoDecoderResult videoDecoderResultTake = this.codec.take(this.consumer);
            this.result = videoDecoderResultTake;
            if (videoDecoderResultTake == VideoDecoderResult.FRAME_AVAILABLE) {
                return this.byteBuffer;
            }
            return null;
        } catch (Throwable th) {
            LogInstrumentation.e(TAG, "Error while reading frames from codec", th);
            return null;
        }
    }

    public final void restart() {
        this.codec.restart();
    }

    public final void stop() {
        ByteBuffer byteBuffer = this.byteBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }
}
