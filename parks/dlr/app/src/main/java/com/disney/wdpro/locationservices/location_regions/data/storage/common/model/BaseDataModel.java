package com.disney.wdpro.locationservices.location_regions.data.storage.common.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/model/BaseDataModel;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "expiryDateTime", "Ljava/util/Date;", "getExpiryDateTime", "()Ljava/util/Date;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BaseDataModel {
    @Nullable
    Date getExpiryDateTime();
}
