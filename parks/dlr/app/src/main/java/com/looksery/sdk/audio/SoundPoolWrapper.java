package com.looksery.sdk.audio;

import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.ParcelFileDescriptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class SoundPoolWrapper implements Closeable {
    private static final int MAX_STREAMS = 10;
    private static final float PLAYBACK_RATE = 1.0f;
    private static final int PRIORITY = 1;
    private static final String TAG = "SoundPoolWrapper";
    private SoundPool mSoundPool;

    public SoundPoolWrapper(boolean z) {
        this.mSoundPool = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).setLegacyStreamType(z ? 1 : 3).build()).setMaxStreams(10).build();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.looksery.sdk.audio.SoundPoolWrapper] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    public int load(int i, long j, long j2) {
        ?? r10;
        ParcelFileDescriptor parcelFileDescriptorFromFd = null;
        try {
            try {
                try {
                    parcelFileDescriptorFromFd = ParcelFileDescriptor.fromFd(i);
                    this = this.mSoundPool.load(parcelFileDescriptorFromFd.getFileDescriptor(), j, j2, 1);
                    parcelFileDescriptorFromFd.close();
                    return this;
                } catch (Exception e) {
                    LogInstrumentation.e(TAG, "Can not load audio file \n", e);
                    r10 = 0;
                    r10 = 0;
                    if (parcelFileDescriptorFromFd != null) {
                        parcelFileDescriptorFromFd.close();
                    }
                    return r10;
                }
            } catch (IOException e2) {
                LogInstrumentation.e(TAG, "close failed:", e2);
                r10 = this;
                return r10;
            }
        } catch (Throwable th) {
            if (parcelFileDescriptorFromFd == null) {
                throw th;
            }
            try {
                parcelFileDescriptorFromFd.close();
                throw th;
            } catch (IOException e3) {
                LogInstrumentation.e(TAG, "close failed:", e3);
                throw th;
            }
        }
    }

    public void pause(int i) {
        this.mSoundPool.resume(i);
    }

    public void play(int i, float f, int i2) {
        this.mSoundPool.play(i, f, f, 1, i2, PLAYBACK_RATE);
    }

    public void release() {
        SoundPool soundPool = this.mSoundPool;
        if (soundPool != null) {
            soundPool.release();
            this.mSoundPool = null;
        }
    }

    public void resume(int i) {
        this.mSoundPool.resume(i);
    }

    public void setVolume(int i, float f) {
        this.mSoundPool.setVolume(i, f, f);
    }

    public void stop(int i) {
        this.mSoundPool.stop(i);
    }

    public void suspend() {
        this.mSoundPool.autoPause();
    }

    public void unload(int i) {
        this.mSoundPool.unload(i);
    }

    public void unsuspend() {
        this.mSoundPool.autoResume();
    }
}
