package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.MediaItem;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface DrmSessionManagerProvider {
    DrmSessionManager get(MediaItem mediaItem);
}
