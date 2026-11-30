package com.looksery.sdk.audio;

import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import com.looksery.sdk.io.ResourceResolver;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
final class MediaExtractorAudioSampleInfoExtractor implements AudioSampleInfoExtractor {
    private static final String TAG = "MediaExtractorAudioSampleInfoExtractor";
    private final ResourceResolver mResourceResolver;

    public MediaExtractorAudioSampleInfoExtractor(ResourceResolver resourceResolver) {
        this.mResourceResolver = resourceResolver;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0094 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0087 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.looksery.sdk.audio.AudioSampleInfoExtractor
    public AudioSampleInfo extract(String str) {
        Throwable th;
        AssetFileDescriptor assetFileDescriptorOpenResourceFd;
        MediaExtractor mediaExtractor;
        try {
            assetFileDescriptorOpenResourceFd = this.mResourceResolver.openResourceFd(Uri.parse(str));
            try {
                mediaExtractor = new MediaExtractor();
                try {
                    mediaExtractor.setDataSource(assetFileDescriptorOpenResourceFd.getFileDescriptor(), assetFileDescriptorOpenResourceFd.getStartOffset(), assetFileDescriptorOpenResourceFd.getLength());
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(0);
                    try {
                        mediaExtractor.release();
                    } catch (Throwable th2) {
                        LogInstrumentation.e(TAG, "release failed:", th2);
                    }
                    try {
                        assetFileDescriptorOpenResourceFd.close();
                    } catch (IOException e) {
                        LogInstrumentation.e(TAG, "close failed: ", e);
                    }
                    AudioSampleInfo.Builder builderCreate = AudioSampleInfo.create(str);
                    if (trackFormat.containsKey("channel-count")) {
                        builderCreate.channelCount(trackFormat.getInteger("channel-count"));
                    }
                    if (trackFormat.containsKey("sample-rate")) {
                        builderCreate.sampleRate(trackFormat.getInteger("sample-rate"));
                    }
                    if (trackFormat.containsKey("durationUs")) {
                        builderCreate.durationUs(trackFormat.getLong("durationUs"));
                    }
                    return builderCreate.build();
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        LogInstrumentation.e(TAG, "setDataSource failed: ", th);
                        return null;
                    } finally {
                        if (mediaExtractor != null) {
                            try {
                                mediaExtractor.release();
                            } catch (Throwable th4) {
                                LogInstrumentation.e(TAG, "release failed:", th4);
                            }
                        }
                        if (assetFileDescriptorOpenResourceFd != null) {
                            try {
                                assetFileDescriptorOpenResourceFd.close();
                            } catch (IOException e2) {
                                LogInstrumentation.e(TAG, "close failed: ", e2);
                            }
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                mediaExtractor = null;
                LogInstrumentation.e(TAG, "setDataSource failed: ", th);
                return null;
            }
        } catch (Throwable th6) {
            th = th6;
            assetFileDescriptorOpenResourceFd = null;
        }
    }
}
