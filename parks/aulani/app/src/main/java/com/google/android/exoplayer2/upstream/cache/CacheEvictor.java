package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public interface CacheEvictor extends Cache.Listener {
    void onCacheInitialized();

    void onStartFile(Cache cache, String str, long j, long j2);

    boolean requiresCacheSpanTouches();
}
