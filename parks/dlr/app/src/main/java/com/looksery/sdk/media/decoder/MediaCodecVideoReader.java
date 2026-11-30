package com.looksery.sdk.media.decoder;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import com.looksery.sdk.io.ResourceResolver;
import com.looksery.sdk.media.codec.Codec;
import com.looksery.sdk.media.codec.InputBufferState;
import com.looksery.sdk.media.codec.ReadBufferResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class MediaCodecVideoReader {
    private static final String TAG = "VideoReader";
    private static final String VIDEO_MIME_TYPE_PREFIX = "video/";
    private AssetFileDescriptor assetFileDescriptor;
    private MediaExtractor extractor;
    private final String filePath;
    private volatile boolean isPaused;
    private final boolean loop;
    private volatile boolean needToBeRestarted;
    private Throwable pendingException;
    private final ResourceResolver resourceResolver;
    private volatile Thread thread;
    private volatile boolean wasPaused;
    private final Object pauseLock = new Object();
    private volatile boolean isStopped = false;

    public MediaCodecVideoReader(ResourceResolver resourceResolver, String str, boolean z) {
        this.filePath = str;
        this.resourceResolver = resourceResolver;
        this.loop = z;
    }

    private void closeAssetFileDescriptor() {
        AssetFileDescriptor assetFileDescriptor = this.assetFileDescriptor;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
                this.assetFileDescriptor = null;
            } catch (IOException e) {
                LogInstrumentation.w(TAG, "Error while closing assetFileDescriptor", e);
            }
        }
    }

    private static Thread createThread(Runnable runnable) {
        return new Thread(runnable, TAG);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    private int findVideoTrackIndex(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        int i = 0;
        while (i < trackCount) {
            if (mediaExtractor.getTrackFormat(i).getString("mime").toLowerCase(Locale.ENGLISH).startsWith(VIDEO_MIME_TYPE_PREFIX)) {
                if (i != -1) {
                    return i;
                }
                throw new IllegalStateException("can't find video track in file");
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return i;
        }
        throw new IllegalStateException("can't find video track in file");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[Catch: IllegalArgumentException | IllegalStateException -> 0x0030, IllegalArgumentException | IllegalStateException -> 0x0030, InterruptedException -> 0x0032, TimeoutException -> 0x0084, TryCatch #1 {InterruptedException -> 0x0032, blocks: (B:8:0x0016, B:9:0x001a, B:16:0x0028, B:18:0x002c, B:23:0x0034, B:25:0x003c, B:27:0x0040, B:34:0x0056, B:36:0x005a, B:29:0x004d, B:31:0x0051, B:39:0x005f), top: B:61:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0055 A[SYNTHETIC] */
    public void internalRun(Codec codec) {
        final MediaExtractor mediaExtractor = this.extractor;
        if (mediaExtractor == null) {
            return;
        }
        final ReadBufferResult readBufferResult = new ReadBufferResult(0, 0L, 0);
        Codec.Provider provider = new Codec.Provider() { // from class: com.looksery.sdk.media.decoder.MediaCodecVideoReader.2
            @Override // com.looksery.sdk.media.codec.Codec.Provider
            public ReadBufferResult provide(ByteBuffer byteBuffer) {
                int sampleData = mediaExtractor.readSampleData(byteBuffer, 0);
                long sampleTime = mediaExtractor.getSampleTime();
                readBufferResult.setSize(sampleData);
                readBufferResult.setTime(sampleTime);
                readBufferResult.setFlags(mediaExtractor.getSampleFlags());
                return readBufferResult;
            }
        };
        while (!this.isStopped) {
            try {
                try {
                    try {
                        try {
                            this.wasPaused = false;
                            synchronized (this.pauseLock) {
                                try {
                                    if (this.isPaused) {
                                        this.pauseLock.wait();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (this.needToBeRestarted) {
                                restartInternal();
                            }
                            InputBufferState inputBufferStateFill = codec.fill(provider);
                            boolean z = this.loop;
                            if (!z || inputBufferStateFill != InputBufferState.NO_MORE_FRAMES) {
                                if (!z) {
                                    if (inputBufferStateFill == InputBufferState.NO_MORE_FRAMES) {
                                        break;
                                    } else if (inputBufferStateFill == InputBufferState.RELEASED) {
                                        break;
                                        break;
                                    }
                                } else if (inputBufferStateFill == InputBufferState.RELEASED) {
                                    break;
                                }
                            } else {
                                LogInstrumentation.d(TAG, "restart, because of the end of the stream");
                                restartInternal();
                            }
                            if (inputBufferStateFill == InputBufferState.FRAME_ACCEPTED) {
                                mediaExtractor.advance();
                            }
                        } catch (InterruptedException e) {
                            if (!this.isPaused && !this.wasPaused) {
                                throw e;
                            }
                            Thread.interrupted();
                        }
                    } catch (IllegalArgumentException | IllegalStateException e2) {
                        LogInstrumentation.e(TAG, "Error", e2);
                        this.pendingException = e2;
                        break;
                    }
                } catch (TimeoutException unused) {
                    break;
                }
            } catch (InterruptedException e3) {
                LogInstrumentation.e(TAG, "Interrupted", e3);
                Thread.interrupted();
                break;
            }
        }
        try {
            mediaExtractor.release();
            closeAssetFileDescriptor();
            LogInstrumentation.d(TAG, "released");
        } catch (Throwable th2) {
            closeAssetFileDescriptor();
            throw th2;
        }
    }

    private void restartInternal() {
        LogInstrumentation.d(TAG, "#restartInternal");
        MediaExtractor mediaExtractor = this.extractor;
        if (mediaExtractor == null) {
            LogInstrumentation.w(TAG, "#restartInternal interrupted. MediaExtractor is null");
        } else {
            this.needToBeRestarted = false;
            mediaExtractor.seekTo(0L, 0);
        }
    }

    public final Throwable getPendingException() {
        return this.pendingException;
    }

    public final MediaFormat init() throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        this.extractor = mediaExtractor;
        AssetFileDescriptor assetFileDescriptorOpenResourceFd = this.resourceResolver.openResourceFd(Uri.parse(this.filePath));
        this.assetFileDescriptor = assetFileDescriptorOpenResourceFd;
        FileDescriptor fileDescriptor = assetFileDescriptorOpenResourceFd.getFileDescriptor();
        if (assetFileDescriptorOpenResourceFd.getDeclaredLength() < 0) {
            mediaExtractor.setDataSource(fileDescriptor);
        } else {
            mediaExtractor.setDataSource(fileDescriptor, assetFileDescriptorOpenResourceFd.getStartOffset(), assetFileDescriptorOpenResourceFd.getDeclaredLength());
        }
        int iFindVideoTrackIndex = findVideoTrackIndex(mediaExtractor);
        mediaExtractor.selectTrack(iFindVideoTrackIndex);
        return mediaExtractor.getTrackFormat(iFindVideoTrackIndex);
    }

    public final void pause() {
        LogInstrumentation.d(TAG, "#pause");
        this.isPaused = true;
        this.wasPaused = true;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    public final void restart() {
        LogInstrumentation.d(TAG, "#restart");
        if (!this.loop) {
            throw new UnsupportedOperationException("Restart with loop==false (see doc)");
        }
        this.needToBeRestarted = true;
    }

    public final void resume() {
        LogInstrumentation.d(TAG, "#resume");
        synchronized (this.pauseLock) {
            this.isPaused = false;
            this.pauseLock.notifyAll();
        }
    }

    public final void start(final Codec codec) {
        if (this.thread != null) {
            throw new IllegalStateException("VideoReader has been already started");
        }
        this.thread = createThread(new Runnable() { // from class: com.looksery.sdk.media.decoder.MediaCodecVideoReader.1
            @Override // java.lang.Runnable
            public void run() {
                MediaCodecVideoReader.this.internalRun(codec);
            }
        });
        this.thread.start();
    }

    public final void stop() {
        LogInstrumentation.d(TAG, "stop");
        this.isStopped = true;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        this.thread = null;
    }
}
