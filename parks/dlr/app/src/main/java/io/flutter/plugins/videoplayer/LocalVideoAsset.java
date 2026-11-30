package io.flutter.plugins.videoplayer;

import android.content.Context;
import b7.d0;
import e6.r;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
final class LocalVideoAsset extends VideoAsset {
    LocalVideoAsset(String str) {
        super(str);
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public r getMediaItem() {
        return new r.c().h(this.assetUrl).a();
    }

    @Override // io.flutter.plugins.videoplayer.VideoAsset
    public d0.a getMediaSourceFactory(Context context) {
        return new b7.r(context);
    }
}
