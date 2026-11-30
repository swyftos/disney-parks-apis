package io.flutter.plugins.videoplayer;

import android.content.Context;
import b7.d0;
import e6.r;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class VideoAsset {
    protected final String assetUrl;

    enum StreamingFormat {
        UNKNOWN,
        SMOOTH,
        DYNAMIC_ADAPTIVE,
        HTTP_LIVE
    }

    protected VideoAsset(String str) {
        this.assetUrl = str;
    }

    static VideoAsset fromAssetUrl(String str) {
        if (str.startsWith("asset:///")) {
            return new LocalVideoAsset(str);
        }
        throw new IllegalArgumentException("assetUrl must start with 'asset:///'");
    }

    static VideoAsset fromRemoteUrl(String str, StreamingFormat streamingFormat, Map<String, String> map, String str2) {
        return new HttpVideoAsset(str, streamingFormat, new HashMap(map), str2);
    }

    static VideoAsset fromRtspUrl(String str) {
        if (str.startsWith("rtsp://")) {
            return new RtspVideoAsset(str);
        }
        throw new IllegalArgumentException("rtspUrl must start with 'rtsp://'");
    }

    public abstract r getMediaItem();

    public abstract d0.a getMediaSourceFactory(Context context);
}
