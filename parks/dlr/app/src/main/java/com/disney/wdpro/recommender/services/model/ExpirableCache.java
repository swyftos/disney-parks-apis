package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.core.interfaces.Cache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B%\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J(\u0010\u0019\u001a\"\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\nj\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u0001`\u000bH\u0016J\u0019\u0010\u001a\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010\u001bR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\nj\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/ExpirableCache;", "K", "V", "Lcom/disney/wdpro/recommender/core/interfaces/Cache;", "delegate", "flushInterval", "", "<init>", "(Lcom/disney/wdpro/recommender/core/interfaces/Cache;J)V", "lastFlushTime", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "size", "", "getSize", "()I", "set", "", "key", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "get", "clear", "getCache", "recycle", "(Ljava/lang/Object;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExpirableCache<K, V> implements Cache<K, V> {
    public static final int $stable = 8;

    @NotNull
    private final Cache<K, V> delegate;
    private final long flushInterval;

    @NotNull
    private HashMap<K, Long> lastFlushTime;

    public ExpirableCache(@NotNull Cache<K, V> cache, long j) {
        Intrinsics.checkNotNullParameter(cache, "delegate");
        this.delegate = cache;
        this.flushInterval = j;
        this.lastFlushTime = new LinkedHashMap();
    }

    private final void recycle(K key) {
        if (key != null && this.lastFlushTime.containsKey(key)) {
            long jNanoTime = System.nanoTime();
            Long l = this.lastFlushTime.get(key);
            Intrinsics.checkNotNull(l, "null cannot be cast to non-null type kotlin.Long");
            if (jNanoTime - l.longValue() < this.flushInterval || this.delegate.get(key) == null) {
                return;
            }
            this.delegate.remove(key);
            this.lastFlushTime.remove(key);
            return;
        }
        Iterator<Map.Entry<K, Long>> it = this.lastFlushTime.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, Long> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<K, Long> entry = next;
            long jNanoTime2 = System.nanoTime();
            Long value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            if (jNanoTime2 - value.longValue() >= this.flushInterval && this.delegate.get(entry.getKey()) != null) {
                this.delegate.remove(entry.getKey());
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void recycle$default(ExpirableCache expirableCache, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        expirableCache.recycle(obj);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    public void clear() {
        this.delegate.clear();
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    @Nullable
    public V get(K key) {
        recycle(key);
        return this.delegate.get(key);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    @Nullable
    public HashMap<K, V> getCache() {
        return this.delegate.getCache();
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    public int getSize() {
        recycle$default(this, null, 1, null);
        return this.delegate.getSize();
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    @Nullable
    public V remove(K key) {
        recycle(key);
        return this.delegate.remove(key);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.Cache
    public void set(K key, V value) {
        this.delegate.set(key, value);
        this.lastFlushTime.put(key, Long.valueOf(System.nanoTime()));
    }

    public /* synthetic */ ExpirableCache(Cache cache, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cache, (i & 2) != 0 ? TimeUnit.NANOSECONDS.convert(1L, TimeUnit.MINUTES) : j);
    }
}
