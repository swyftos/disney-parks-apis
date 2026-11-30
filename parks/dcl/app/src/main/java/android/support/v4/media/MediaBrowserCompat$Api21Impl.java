package android.support.v4.media;

import android.media.MediaDescription;
import android.media.browse.MediaBrowser;

/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$Api21Impl {
    private MediaBrowserCompat$Api21Impl() {
    }

    static MediaDescription getDescription(MediaBrowser.MediaItem mediaItem) {
        return mediaItem.getDescription();
    }

    static int getFlags(MediaBrowser.MediaItem mediaItem) {
        return mediaItem.getFlags();
    }
}
