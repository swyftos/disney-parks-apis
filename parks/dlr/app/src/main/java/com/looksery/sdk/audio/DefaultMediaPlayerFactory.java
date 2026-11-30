package com.looksery.sdk.audio;

import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import com.looksery.sdk.io.ResourceResolver;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class DefaultMediaPlayerFactory implements MediaPlayerFactory {
    private static final String TAG = "DefaultMediaPlayerFactory";
    private final ResourceResolver mResourceResolver;

    public DefaultMediaPlayerFactory(ResourceResolver resourceResolver) {
        this.mResourceResolver = resourceResolver;
    }

    public static DefaultMediaPlayerFactory newInstance(ResourceResolver resourceResolver) {
        return new DefaultMediaPlayerFactory(resourceResolver);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[SYNTHETIC] */
    @Override // com.looksery.sdk.audio.MediaPlayerFactory
    public MediaPlayer create(String str) throws Throwable {
        Throwable th;
        AssetFileDescriptor assetFileDescriptorOpenResourceFd;
        AssetFileDescriptor assetFileDescriptor = null;
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().build());
            assetFileDescriptorOpenResourceFd = this.mResourceResolver.openResourceFd(Uri.parse(str));
            try {
                try {
                    mediaPlayer.setDataSource(assetFileDescriptorOpenResourceFd.getFileDescriptor(), assetFileDescriptorOpenResourceFd.getStartOffset(), assetFileDescriptorOpenResourceFd.getLength());
                    mediaPlayer.prepare();
                    try {
                        assetFileDescriptorOpenResourceFd.close();
                    } catch (IOException unused) {
                    }
                    return mediaPlayer;
                } catch (IOException | IllegalArgumentException | SecurityException e) {
                    e = e;
                    LogInstrumentation.e(TAG, "Failed to create media player for " + str, e);
                    if (assetFileDescriptorOpenResourceFd != null) {
                        try {
                            assetFileDescriptorOpenResourceFd.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                assetFileDescriptor = assetFileDescriptorOpenResourceFd;
                if (assetFileDescriptor != null) {
                    throw th;
                }
                try {
                    assetFileDescriptor.close();
                    throw th;
                } catch (IOException unused3) {
                    throw th;
                }
            }
        } catch (IOException | IllegalArgumentException | SecurityException e2) {
            e = e2;
            assetFileDescriptorOpenResourceFd = null;
        } catch (Throwable th3) {
            th = th3;
            if (assetFileDescriptor != null) {
                throw th;
            }
            assetFileDescriptor.close();
            throw th;
        }
    }
}
