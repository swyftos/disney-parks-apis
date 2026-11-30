package io.flutter.plugins.videoplayer;

import android.content.Context;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import x5.r;
import z6.d0;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
final class RtspVideoAsset extends VideoAsset {
    RtspVideoAsset(String str) {
        super(str);
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public r getMediaItem() {
        return new r.c().j(this.assetUrl).a();
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public d0.a getMediaSourceFactory(Context context) {
        return new RtspMediaSource.Factory();
    }
}
