package com.disney.wdpro.ma.orion.domain.repositories.guest.cache;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionInMemoryGuestsCache;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/OrionGuestsCache;", "ttlInSeconds", "", "<init>", "(J)V", "guestsCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/CacheEntry;", OrionPamPaymentAnalyticsConstants.STORE_KEY, "", "key", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionInMemoryGuestsCache implements OrionGuestsCache {

    @NotNull
    private ConcurrentHashMap<String, CacheEntry> guestsCache = new ConcurrentHashMap<>();
    private final long ttlInSeconds;

    @Inject
    public OrionInMemoryGuestsCache(@OrionGuestCacheTTLInSeconds long j) {
        this.ttlInSeconds = j;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache
    @Nullable
    public Object get(@NotNull String str, @NotNull Continuation<? super OrionGuests> continuation) {
        this.guestsCache.size();
        CacheEntry cacheEntry = this.guestsCache.get(str);
        if (cacheEntry == null) {
            return null;
        }
        if (LocalDateTime.now().compareTo((ChronoLocalDateTime<?>) cacheEntry.getLastUpdated().plusSeconds(this.ttlInSeconds)) <= 0) {
            return cacheEntry.getGuests();
        }
        this.guestsCache.remove(str);
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.guest.cache.OrionGuestsCache
    @Nullable
    public Object store(@NotNull String str, @NotNull OrionGuests orionGuests, @NotNull Continuation<? super Unit> continuation) {
        this.guestsCache.size();
        ConcurrentHashMap<String, CacheEntry> concurrentHashMap = this.guestsCache;
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        concurrentHashMap.put(str, new CacheEntry(localDateTimeNow, orionGuests));
        return Unit.INSTANCE;
    }
}
