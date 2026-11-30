package com.looksery.sdk.media.codec;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.looksery.sdk.media.decoder.FormatData;
import com.looksery.sdk.media.decoder.VideoDecoderResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class DefaultCodec extends MediaCodec.Callback implements Codec {
    private static final long BLOCKING_TIMEOUT = 5000;
    private static final int CODEC_CONFIG = -666;
    private static final int INDEX_OF_END = -777;
    private static final int MAX_BUFFER_SIZE = 1024;
    private static final long MIN_FRAMES_COUNT = 2;
    private static final int NO_FLAG = 0;
    private static final String TAG = "DefaultCodec";
    private final MediaCodecWrapper codec;
    private FormatData formatData;
    private final Handler handler;
    private final boolean loop;
    private final String name;
    private Throwable pendingException;
    private final boolean useMinFramesInDecoder;
    private static final FormatData DEFAULT_FORMAT_DATA = new FormatData.Builder().build();
    private static final AtomicInteger codecNumber = new AtomicInteger(0);
    private final BlockingQueue<InputBufferMetadata> inputBuffers = new LinkedBlockingQueue();
    private final BlockingQueue<OutputBufferMetadata> outputBuffers = new LinkedBlockingQueue();
    private final AtomicInteger balancedCounter = new AtomicInteger(0);
    private final Object balancedCounterLock = new Object();
    private final AtomicBoolean released = new AtomicBoolean(false);
    private final AtomicBoolean started = new AtomicBoolean(false);
    private final ReentrantReadWriteLock releaseLock = new ReentrantReadWriteLock(true);
    private final AtomicReference<Codec.OnCodecStopListener> onCodecStopListener = new AtomicReference<>(new NoopOnCodecStopListener());
    private final AtomicReference<Codec.OnOutputFormatListener> onOutputFormatListener = new AtomicReference<>(null);
    private final AtomicLong minFramesCount = new AtomicLong(MIN_FRAMES_COUNT);
    private volatile long previousPresentationTime = 0;
    private long restartTimeNanos = System.nanoTime();
    private volatile boolean isRestartWaiting = false;
    private final Object restartWaitingSignal = new Object();
    private final int id = codecNumber.getAndIncrement();

    public static class NoopOnCodecStopListener implements Codec.OnCodecStopListener {
        private NoopOnCodecStopListener() {
        }

        @Override // com.looksery.sdk.media.codec.Codec.OnCodecStopListener
        public void onCodecStop() {
        }
    }

    public DefaultCodec(MediaCodecWrapper mediaCodecWrapper, Handler handler, boolean z, boolean z2) {
        this.codec = mediaCodecWrapper;
        this.useMinFramesInDecoder = z;
        this.handler = handler;
        this.name = mediaCodecWrapper.getMediaCodec().getName();
        this.loop = z2;
    }

    public static /* synthetic */ void a(DefaultCodec defaultCodec) {
        defaultCodec.codec.getMediaCodec().flush();
        defaultCodec.inputBuffers.clear();
        defaultCodec.outputBuffers.clear();
        defaultCodec.balancedCounter.set(0);
        defaultCodec.previousPresentationTime = -1L;
        defaultCodec.restartTimeNanos = System.nanoTime();
        defaultCodec.minFramesCount.set(MIN_FRAMES_COUNT);
        defaultCodec.codec.getMediaCodec().start();
        LogInstrumentation.d(TAG, "#restart completed, restartTimeNanos=" + defaultCodec.restartTimeNanos);
    }

    private void checkIsStarted() {
        if (this.started.get()) {
            return;
        }
        if (this.pendingException != null) {
            throw new IllegalStateException("Codec[" + this.id + "] is not started", this.pendingException);
        }
        throw new IllegalStateException("Codec[" + this.id + "] is not started");
    }

    private InputBufferMetadata getInputBufferData() throws InterruptedException, TimeoutException {
        InputBufferMetadata inputBufferMetadataPoll = this.inputBuffers.poll(BLOCKING_TIMEOUT, TimeUnit.MILLISECONDS);
        if (inputBufferMetadataPoll != null) {
            return inputBufferMetadataPoll;
        }
        stop();
        throw new TimeoutException("Codec[" + this.id + "] #fill timeout: 5000");
    }

    private boolean isCodecConfig(int i) {
        return (i & 2) != 0;
    }

    private boolean isFinished(int i) {
        return (i & 4) != 0;
    }

    private InputBufferState queueInputBuffer(InputBufferMetadata inputBufferMetadata, ByteBuffer byteBuffer, ReadBufferResult readBufferResult) throws InterruptedException {
        this.balancedCounter.incrementAndGet();
        ReentrantReadWriteLock.ReadLock lock = this.releaseLock.readLock();
        lock.lockInterruptibly();
        try {
            if (this.released.get()) {
                return InputBufferState.RELEASED;
            }
            if (inputBufferMetadata.bufferAvailableTimeNanos - this.restartTimeNanos < 0) {
                this.balancedCounter.decrementAndGet();
                return InputBufferState.BUFFER_INVALID;
            }
            if (!readBufferResult.isFinished()) {
                this.codec.getMediaCodec().queueInputBuffer(inputBufferMetadata.index, 0, readBufferResult.getSize(), readBufferResult.getTime(), readBufferResult.getFlags());
                return InputBufferState.FRAME_ACCEPTED;
            }
            if (this.loop) {
                this.isRestartWaiting = true;
            }
            this.codec.getMediaCodec().queueInputBuffer(inputBufferMetadata.index, 0, 0, 0L, 4);
            return InputBufferState.NO_MORE_FRAMES;
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopSafely() {
        if (this.released.getAndSet(true)) {
            return;
        }
        this.balancedCounter.set(0);
        this.onOutputFormatListener.set(null);
        try {
            if (this.started.get()) {
                this.codec.getMediaCodec().stop();
            }
        } finally {
            this.codec.getMediaCodec().release();
            this.onCodecStopListener.get().onCodecStop();
        }
    }

    private void writeLock(ReentrantReadWriteLock reentrantReadWriteLock, Runnable runnable) {
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            runnable.run();
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public InputBufferState fill(Codec.Provider provider) throws InterruptedException, TimeoutException {
        InputBufferMetadata inputBufferData;
        checkIsStarted();
        while (this.balancedCounter.get() >= this.codec.getMaxBalancedCounter() && !this.released.get()) {
            synchronized (this.balancedCounterLock) {
                this.balancedCounterLock.wait(1L);
            }
        }
        if (this.released.get()) {
            return InputBufferState.RELEASED;
        }
        if (this.isRestartWaiting) {
            LogInstrumentation.d(TAG, "#fill: wait for codec is restarted");
            synchronized (this.restartWaitingSignal) {
                this.restartWaitingSignal.wait(BLOCKING_TIMEOUT);
            }
        }
        ReentrantReadWriteLock.ReadLock lock = this.releaseLock.readLock();
        do {
            inputBufferData = getInputBufferData();
        } while (inputBufferData.bufferAvailableTimeNanos - this.restartTimeNanos < 0);
        lock.lockInterruptibly();
        try {
            if (this.released.get()) {
                InputBufferState inputBufferState = InputBufferState.RELEASED;
                lock.unlock();
                return inputBufferState;
            }
            if (inputBufferData.bufferAvailableTimeNanos - this.restartTimeNanos < 0) {
                InputBufferState inputBufferState2 = InputBufferState.BUFFER_INVALID;
                lock.unlock();
                return inputBufferState2;
            }
            ByteBuffer inputBuffer = this.codec.getMediaCodec().getInputBuffer(inputBufferData.index);
            lock.unlock();
            lock.lockInterruptibly();
            try {
                if (this.released.get()) {
                    InputBufferState inputBufferState3 = InputBufferState.RELEASED;
                    lock.unlock();
                    return inputBufferState3;
                }
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
                ReadBufferResult readBufferResultProvide = provider.provide(inputBuffer);
                lock.unlock();
                return queueInputBuffer(inputBufferData, inputBuffer, readBufferResultProvide);
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public FormatData getFormatData() {
        FormatData formatData = this.formatData;
        return formatData == null ? DEFAULT_FORMAT_DATA : formatData;
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public String getName() {
        return this.name;
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public MediaFormat getOutputFormat() {
        return this.codec.getMediaCodec().getOutputFormat();
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public long getPresentationTimeNanos() {
        return this.previousPresentationTime;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        LogInstrumentation.d(TAG, "#onError");
        LogInstrumentation.d(TAG, " diagnosticInfo: " + codecException.getDiagnosticInfo() + "\nmessage: " + codecException.getMessage() + "\nisRecoverable: " + codecException.isRecoverable() + "\nisTransient: " + codecException.isTransient());
        StringBuilder sb = new StringBuilder("CodecException for codec id ");
        sb.append(this.id);
        LogInstrumentation.e(TAG, sb.toString(), codecException);
        this.pendingException = codecException;
        try {
            if (codecException.isRecoverable()) {
                stop();
            } else if (codecException.isTransient()) {
                stop();
            } else {
                stop();
            }
        } catch (Throwable unused) {
            LogInstrumentation.e(TAG, "#onError: error while stopping codec");
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        long jNanoTime = System.nanoTime();
        if (this.released.get()) {
            return;
        }
        try {
            if (jNanoTime - this.restartTimeNanos > 0) {
                this.inputBuffers.put(new InputBufferMetadata(i, jNanoTime));
            }
        } catch (InterruptedException unused) {
            LogInstrumentation.w(TAG, "putting index to inputBuffers is interrupted");
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        long jNanoTime = System.nanoTime();
        if (this.released.get()) {
            return;
        }
        boolean zIsFinished = isFinished(bufferInfo.flags);
        if (this.useMinFramesInDecoder) {
            zIsFinished = zIsFinished && ((this.minFramesCount.decrementAndGet() > 0L ? 1 : (this.minFramesCount.decrementAndGet() == 0L ? 0 : -1)) <= 0);
        }
        try {
            if (jNanoTime - this.restartTimeNanos > 0) {
                if (zIsFinished) {
                    this.outputBuffers.put(new OutputBufferMetadata(INDEX_OF_END, jNanoTime, bufferInfo));
                } else if (isCodecConfig(bufferInfo.flags)) {
                    this.outputBuffers.put(new OutputBufferMetadata(CODEC_CONFIG, jNanoTime, bufferInfo));
                } else {
                    this.outputBuffers.put(new OutputBufferMetadata(i, jNanoTime, bufferInfo));
                }
            }
        } catch (InterruptedException unused) {
            LogInstrumentation.w(TAG, "#onOutputBufferAvailable interrupted");
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        LogInstrumentation.d(TAG, "#onOutputFormatChanged");
        if (this.formatData == null) {
            ReentrantReadWriteLock.ReadLock lock = this.releaseLock.readLock();
            lock.lock();
            try {
                this.formatData = FormatData.fromMediaFormat(mediaFormat);
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public void restart() {
        LogInstrumentation.d(TAG, "#restart: Flush media codec to reuse it after restarting");
        writeLock(this.releaseLock, new Runnable() { // from class: com.looksery.sdk.media.codec.a
            @Override // java.lang.Runnable
            public final void run() {
                DefaultCodec.a(this.a);
            }
        });
        this.isRestartWaiting = false;
        synchronized (this.restartWaitingSignal) {
            this.restartWaitingSignal.notifyAll();
        }
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public void setOnCodecStopListener(Codec.OnCodecStopListener onCodecStopListener) {
        this.onCodecStopListener.set(onCodecStopListener);
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public void setOnOutputFormatListener(Codec.OnOutputFormatListener onOutputFormatListener) {
        this.onOutputFormatListener.set(onOutputFormatListener);
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public void start(MediaFormat mediaFormat) {
        LogInstrumentation.d(TAG, "#start");
        MediaCodecInfo.CodecCapabilities capabilitiesForType = this.codec.getMediaCodec().getCodecInfo().getCapabilitiesForType("video/avc");
        LogInstrumentation.d(TAG, "\nminHeight=" + capabilitiesForType.getVideoCapabilities().getSupportedHeights().getLower() + "\nminWidth=" + capabilitiesForType.getVideoCapabilities().getSupportedWidths().getLower() + "\nmaxHeight=" + capabilitiesForType.getVideoCapabilities().getSupportedHeights().getUpper() + "\nmaxWidth=" + capabilitiesForType.getVideoCapabilities().getSupportedWidths().getUpper());
        StringBuilder sb = new StringBuilder("format: ");
        sb.append(mediaFormat);
        LogInstrumentation.d(TAG, sb.toString());
        ReentrantReadWriteLock.ReadLock lock = this.releaseLock.readLock();
        lock.lock();
        try {
            if (this.released.get()) {
                lock.unlock();
                return;
            }
            try {
                MediaCodec mediaCodec = this.codec.getMediaCodec();
                if (this.codec.getType() == CodecType.DECODER) {
                    mediaFormat.setInteger("max-input-size", MAX_BUFFER_SIZE);
                }
                mediaCodec.setCallback(this, this.handler);
                mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, this.codec.getType() == CodecType.ENCODER ? 1 : 0);
                mediaCodec.start();
                this.started.set(true);
            } catch (MediaCodec.CodecException e) {
                IllegalStateException illegalStateException = new IllegalStateException("Codec[" + this.id + "] diagnosticInfo: " + e.getDiagnosticInfo() + "message: " + e.getMessage() + "isRecoverable: " + e.isRecoverable() + "isTransient: " + e.isTransient(), e);
                LogInstrumentation.e(TAG, "Error while starting MediaCode", illegalStateException);
                this.pendingException = illegalStateException;
            }
            lock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public void stop() {
        LogInstrumentation.d(TAG, "#stop");
        if (this.released.get()) {
            return;
        }
        writeLock(this.releaseLock, new Runnable() { // from class: com.looksery.sdk.media.codec.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.stopSafely();
            }
        });
    }

    @Override // com.looksery.sdk.media.codec.Codec
    public VideoDecoderResult take(Codec.Consumer consumer) throws InterruptedException, TimeoutException {
        checkIsStarted();
        if (this.released.get()) {
            return VideoDecoderResult.RELEASED;
        }
        OutputBufferMetadata outputBufferMetadataPoll = this.outputBuffers.poll(BLOCKING_TIMEOUT, TimeUnit.MILLISECONDS);
        if (outputBufferMetadataPoll == null) {
            if (this.loop) {
                return VideoDecoderResult.NO_MORE_FRAMES;
            }
            stop();
            throw new TimeoutException("Codec[" + this.id + "] #take timeout: 5000");
        }
        if (outputBufferMetadataPoll.bufferAvailableTimeNanos - this.restartTimeNanos < 0) {
            return VideoDecoderResult.BUFFER_INVALID;
        }
        int i = outputBufferMetadataPoll.index;
        MediaCodec.BufferInfo bufferInfo = outputBufferMetadataPoll.bufferInfo;
        if (i == CODEC_CONFIG) {
            this.balancedCounter.decrementAndGet();
            return VideoDecoderResult.CODEC_CONFIGURED;
        }
        if (i == INDEX_OF_END) {
            LogInstrumentation.d(TAG, "#take: INDEX_OF_END");
            if (this.loop) {
                restart();
                return VideoDecoderResult.RESTARTED;
            }
            stop();
            this.balancedCounter.decrementAndGet();
            return VideoDecoderResult.NO_MORE_FRAMES;
        }
        if (bufferInfo.size == 0) {
            this.balancedCounter.decrementAndGet();
            return VideoDecoderResult.NO_MORE_FRAMES;
        }
        ReentrantReadWriteLock.ReadLock lock = this.releaseLock.readLock();
        lock.lock();
        try {
            if (this.released.get()) {
                VideoDecoderResult videoDecoderResult = VideoDecoderResult.RELEASED;
                lock.unlock();
                return videoDecoderResult;
            }
            ByteBuffer outputBuffer = this.codec.getMediaCodec().getOutputBuffer(i);
            lock.unlock();
            lock.lock();
            try {
                if (this.released.get()) {
                    VideoDecoderResult videoDecoderResult2 = VideoDecoderResult.RELEASED;
                    lock.unlock();
                    return videoDecoderResult2;
                }
                consumer.consume(outputBuffer, bufferInfo);
                lock.unlock();
                lock.lock();
                try {
                    if (this.released.get()) {
                        VideoDecoderResult videoDecoderResult3 = VideoDecoderResult.RELEASED;
                        lock.unlock();
                        return videoDecoderResult3;
                    }
                    this.codec.getMediaCodec().releaseOutputBuffer(i, false);
                    lock.unlock();
                    this.balancedCounter.decrementAndGet();
                    VideoDecoderResult videoDecoderResult4 = VideoDecoderResult.FRAME_AVAILABLE;
                    this.previousPresentationTime = bufferInfo.presentationTimeUs;
                    return videoDecoderResult4;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                lock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            lock.unlock();
            throw th3;
        }
    }
}
