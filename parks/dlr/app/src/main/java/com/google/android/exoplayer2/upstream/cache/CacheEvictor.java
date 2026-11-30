package com.google.android.exoplayer2.upstream.cache;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public interface CacheEvictor extends Cache.Listener {
    void onCacheInitialized();

    void onStartFile(Cache cache, String str, long j, long j2);

    boolean requiresCacheSpanTouches();
}
