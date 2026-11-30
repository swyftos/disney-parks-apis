package androidx.media3.datasource.cache;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface CacheEvictor extends Cache.Listener {
    void onCacheInitialized();

    void onStartFile(Cache cache, String str, long j, long j2);

    boolean requiresCacheSpanTouches();
}
