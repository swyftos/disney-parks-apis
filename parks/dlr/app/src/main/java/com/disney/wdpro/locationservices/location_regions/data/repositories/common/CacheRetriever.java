package com.disney.wdpro.locationservices.location_regions.data.repositories.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.BaseDataModel;
import java.util.Date;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J\u0016\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/CacheRetriever;", "Input", "DataType", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCachedData", "input", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCacheExpired", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "baseDataModel", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/BaseDataModel;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CacheRetriever<Input, DataType> {
    @Nullable
    Object getCachedData(Input input, @NotNull Continuation<? super DataType> continuation);

    default boolean isCacheExpired(@NotNull BaseDataModel baseDataModel) {
        Intrinsics.checkNotNullParameter(baseDataModel, "baseDataModel");
        Date expiryDateTime = baseDataModel.getExpiryDateTime();
        Date date = new Date();
        if (expiryDateTime != null) {
            return expiryDateTime.before(date);
        }
        return true;
    }
}
