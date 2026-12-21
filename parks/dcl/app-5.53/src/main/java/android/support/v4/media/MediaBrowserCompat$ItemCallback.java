package android.support.v4.media;

import android.media.browse.MediaBrowser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public abstract class MediaBrowserCompat$ItemCallback {
    final MediaBrowser.ItemCallback mItemCallbackFwk = new ItemCallbackApi23();

    public void onError(String str) {
    }

    public void onItemLoaded(MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem) {
    }

    private class ItemCallbackApi23 extends MediaBrowser.ItemCallback {
        ItemCallbackApi23() {
        }

        @Override // android.media.browse.MediaBrowser.ItemCallback
        public void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
            MediaBrowserCompat$ItemCallback.this.onItemLoaded(MediaBrowserCompat$MediaItem.fromMediaItem(mediaItem));
        }

        @Override // android.media.browse.MediaBrowser.ItemCallback
        public void onError(String str) {
            MediaBrowserCompat$ItemCallback.this.onError(str);
        }
    }
}
