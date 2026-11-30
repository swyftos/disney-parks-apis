package com.disney.wdpro.locationservices.location_regions.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086B¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"invoke", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "R", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/BaseIOUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BaseIOUseCaseKt {
    @Nullable
    public static final <R> Object invoke(@NotNull BaseIOUseCase<? super Unit, R> baseIOUseCase, @NotNull Continuation<? super Result<? extends R, ? extends Exception>> continuation) {
        return baseIOUseCase.invoke(Unit.INSTANCE, continuation);
    }
}
