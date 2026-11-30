package com.disney.wdpro.ma.orion.domain.cache;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/cache/MAOrionInMemoryCacheImpl;", "T", "Lcom/disney/wdpro/ma/orion/domain/cache/MAOrionCache;", "ttlInSeconds", "", "<init>", "(J)V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/ma/orion/domain/cache/MAOrionInMemoryCacheImpl$CacheEntry;", OrionPamPaymentAnalyticsConstants.STORE_KEY, "", "key", "value", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CacheEntry", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAOrionInMemoryCacheImpl<T> implements MAOrionCache<T> {

    @NotNull
    private final ConcurrentHashMap<String, CacheEntry<T>> cache = new ConcurrentHashMap<>();
    private final long ttlInSeconds;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u000e\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u000bJ(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/cache/MAOrionInMemoryCacheImpl$CacheEntry;", "T", "", "lastUpdated", "Ljava/time/LocalDateTime;", "value", "<init>", "(Ljava/time/LocalDateTime;Ljava/lang/Object;)V", "getLastUpdated", "()Ljava/time/LocalDateTime;", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/time/LocalDateTime;Ljava/lang/Object;)Lcom/disney/wdpro/ma/orion/domain/cache/MAOrionInMemoryCacheImpl$CacheEntry;", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CacheEntry<T> {

        @NotNull
        private final LocalDateTime lastUpdated;
        private final T value;

        public CacheEntry(@NotNull LocalDateTime localDateTime, T t) {
            Intrinsics.checkNotNullParameter(localDateTime, "lastUpdated");
            this.lastUpdated = localDateTime;
            this.value = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, LocalDateTime localDateTime, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                localDateTime = cacheEntry.lastUpdated;
            }
            if ((i & 2) != 0) {
                obj = cacheEntry.value;
            }
            return cacheEntry.copy(localDateTime, obj);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDateTime getLastUpdated() {
            return this.lastUpdated;
        }

        public final T component2() {
            return this.value;
        }

        @NotNull
        public final CacheEntry<T> copy(@NotNull LocalDateTime lastUpdated, T value) {
            Intrinsics.checkNotNullParameter(lastUpdated, "lastUpdated");
            return new CacheEntry<>(lastUpdated, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) other;
            return Intrinsics.areEqual(this.lastUpdated, cacheEntry.lastUpdated) && Intrinsics.areEqual(this.value, cacheEntry.value);
        }

        @NotNull
        public final LocalDateTime getLastUpdated() {
            return this.lastUpdated;
        }

        public final T getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.lastUpdated.hashCode() * 31;
            T t = this.value;
            return iHashCode + (t == null ? 0 : t.hashCode());
        }

        @NotNull
        public String toString() {
            return "CacheEntry(lastUpdated=" + this.lastUpdated + ", value=" + this.value + ")";
        }
    }

    @Inject
    public MAOrionInMemoryCacheImpl(long j) {
        this.ttlInSeconds = j;
    }

    @Override // com.disney.wdpro.ma.orion.domain.cache.MAOrionCache
    @Nullable
    public Object clear(@NotNull Continuation<? super Unit> continuation) {
        this.cache.clear();
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.orion.domain.cache.MAOrionCache
    @Nullable
    public Object get(@NotNull String str, @NotNull Continuation<? super T> continuation) {
        this.cache.size();
        CacheEntry<T> cacheEntry = this.cache.get(str);
        if (cacheEntry == null) {
            return null;
        }
        if (LocalDateTime.now().compareTo((ChronoLocalDateTime<?>) cacheEntry.getLastUpdated().plusSeconds(this.ttlInSeconds)) <= 0) {
            return cacheEntry.getValue();
        }
        this.cache.remove(str);
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.domain.cache.MAOrionCache
    @Nullable
    public Object store(@NotNull String str, T t, @NotNull Continuation<? super Unit> continuation) {
        this.cache.size();
        if (str.length() > 0) {
            ConcurrentHashMap<String, CacheEntry<T>> concurrentHashMap = this.cache;
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
            concurrentHashMap.put(str, new CacheEntry<>(localDateTimeNow, t));
        }
        return Unit.INSTANCE;
    }
}
