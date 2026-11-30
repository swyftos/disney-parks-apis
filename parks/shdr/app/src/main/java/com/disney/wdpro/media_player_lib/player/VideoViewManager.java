package com.disney.wdpro.media_player_lib.player;

import android.os.Looper;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class VideoViewManager {
    private static VideoViewManager agencyInstance;
    private static VideoViewConfig sConfig;
    private static VideoViewManager sInstance;
    private LinkedHashMap<String, VideoView> mVideoViews = new LinkedHashMap<>();
    private boolean mPlayOnMobileNetwork = getConfig().mPlayOnMobileNetwork;

    private VideoViewManager() {
    }

    public static VideoViewManager createNewInstance() {
        return new VideoViewManager();
    }

    public static VideoViewConfig getConfig() {
        setConfig(null);
        return sConfig;
    }

    public static VideoViewManager instance() {
        VideoViewManager videoViewManager = agencyInstance;
        if (videoViewManager != null) {
            return videoViewManager;
        }
        if (sInstance == null) {
            synchronized (VideoViewManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new VideoViewManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public static VideoViewManager setAgency(VideoViewManager videoViewManager) {
        if (!Looper.getMainLooper().isCurrentThread()) {
            throw new RuntimeException("setAgency muster call on main thread");
        }
        agencyInstance = videoViewManager;
        return videoViewManager;
    }

    public static void setConfig(VideoViewConfig videoViewConfig) {
        if (sConfig == null) {
            synchronized (VideoViewConfig.class) {
                try {
                    if (sConfig == null) {
                        if (videoViewConfig == null) {
                            videoViewConfig = VideoViewConfig.newBuilder().build();
                        }
                        sConfig = videoViewConfig;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean playOnMobileNetwork() {
        return this.mPlayOnMobileNetwork;
    }

    public void removeAll() {
        this.mVideoViews.clear();
    }

    public void setPlayOnMobileNetwork(boolean z) {
        this.mPlayOnMobileNetwork = z;
    }
}
