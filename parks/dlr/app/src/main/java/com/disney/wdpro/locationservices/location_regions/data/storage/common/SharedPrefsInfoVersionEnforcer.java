package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\u0006H&J&\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00040\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefsInfoVersionEnforcer;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isSharedPrefsInfoAnnotationPresent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "T", "clazz", "Ljava/lang/Class;", "checkPrefsVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dataToRemoveKey", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SharedPrefsInfoVersionEnforcer {
    <T> void checkPrefsVersion(@NotNull String dataToRemoveKey, @NotNull Class<? extends T> clazz);

    <T> boolean isSharedPrefsInfoAnnotationPresent(@NotNull Class<? extends T> clazz);
}
