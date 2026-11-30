package com.disney.wdpro.locationservices.location_regions.data.repositories.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"request", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository$FetchOperation;", "O", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/BaseRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BaseRepositoryKt {
    @Nullable
    public static final <O> Object request(@NotNull BaseRepository<Unit, O> baseRepository, @NotNull Continuation<? super BaseRepository.FetchOperation<O>> continuation) {
        return baseRepository.request(Unit.INSTANCE, continuation);
    }
}
