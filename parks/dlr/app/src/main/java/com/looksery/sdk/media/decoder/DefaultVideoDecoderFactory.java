package com.looksery.sdk.media.decoder;

import android.os.Handler;
import android.os.HandlerThread;
import com.looksery.sdk.io.ResourceResolver;
import com.looksery.sdk.media.codec.CodecFactory;
import com.looksery.sdk.media.leasing.CodecLeaser;
import com.looksery.sdk.media.leasing.CodecUseCase;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
public final class DefaultVideoDecoderFactory implements VideoDecoderFactory {
    private static final String HANDLER_THREAD_NAME = "sequentional-video-stream-handler-thread";
    private static final int SUPPOSED_BUSY_CODECS = 4;
    private static final String TAG = "VideoDecoderFactory";
    private static final long WARNING_CODEC_ACQUIRE_TIMEOUT = TimeUnit.MILLISECONDS.convert(10, TimeUnit.SECONDS);
    private final CodecFactory mCodecFactory;
    private final CodecLeasingAdapter mCodecLeasingAdapter;
    private final ResourceResolver mResourceResolver;
    private final ReentrantLock mLock = new ReentrantLock();
    private final AtomicInteger mOpenedDecoderNumber = new AtomicInteger(0);
    private boolean mIsHandlerThreadStarted = false;
    private final HandlerThread mHandlerThread = new HandlerThread(HANDLER_THREAD_NAME);

    public DefaultVideoDecoderFactory(CodecFactory codecFactory, ResourceResolver resourceResolver, CodecLeaser codecLeaser) {
        this.mCodecFactory = codecFactory;
        this.mResourceResolver = resourceResolver;
        this.mCodecLeasingAdapter = new CodecLeasingAdapter(codecLeaser);
    }

    @Override // com.looksery.sdk.media.decoder.VideoDecoderFactory
    public VideoDecoder createVideoDecoder(String str, boolean z) {
        String str2;
        InterruptedException interruptedException;
        this.mLock.lock();
        try {
            try {
                try {
                    if (!this.mIsHandlerThreadStarted) {
                        try {
                            this.mHandlerThread.start();
                            this.mIsHandlerThreadStarted = true;
                        } catch (InterruptedException e) {
                            interruptedException = e;
                            str2 = str;
                            LogInstrumentation.w(TAG, "#createVideoDecoder interrupted: resourceUri = " + str2, interruptedException);
                            this.mLock.unlock();
                            this = null;
                            return null;
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iMax = Math.max(this.mCodecFactory.maxAvailableVideoDecoders() - 4, 1);
                    while (this.mOpenedDecoderNumber.get() >= iMax) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long j = WARNING_CODEC_ACQUIRE_TIMEOUT;
                        if (jCurrentTimeMillis2 > j) {
                            LogInstrumentation.w(TAG, "Can't get free video decoder for " + str + " in " + j + "ms. " + this.mOpenedDecoderNumber.get() + "/" + iMax + " are already used.");
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        Thread.sleep(1L);
                    }
                    str2 = str;
                    try {
                        DefaultVideoDecoder defaultVideoDecoder = new DefaultVideoDecoder(str2, new Handler(this.mHandlerThread.getLooper()), this.mCodecFactory, this.mResourceResolver, z, this.mCodecLeasingAdapter.acquireCodec(CodecUseCase.SEQUENTIAL_VIDEO_STREAM));
                        this.mOpenedDecoderNumber.incrementAndGet();
                        this.mLock.unlock();
                        return defaultVideoDecoder;
                    } catch (InterruptedException e2) {
                        e = e2;
                        interruptedException = e;
                        LogInstrumentation.w(TAG, "#createVideoDecoder interrupted: resourceUri = " + str2, interruptedException);
                        this.mLock.unlock();
                        this = null;
                        return null;
                    } catch (Throwable unused) {
                        LogInstrumentation.w(TAG, "#createVideoDecoder: Error in codec creation: resourceUri = " + str2);
                        this.mLock.unlock();
                        this = null;
                        return null;
                    }
                } catch (Throwable unused2) {
                    str2 = str;
                }
            } catch (InterruptedException e3) {
                e = e3;
                str2 = str;
            }
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    @Override // com.looksery.sdk.media.decoder.VideoDecoderFactory
    public void releaseVideoDecoder() {
        this.mOpenedDecoderNumber.decrementAndGet();
    }
}
