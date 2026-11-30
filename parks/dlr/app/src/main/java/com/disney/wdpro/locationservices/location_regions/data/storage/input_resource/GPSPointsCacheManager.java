package com.disney.wdpro.locationservices.location_regions.data.storage.input_resource;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.repositories.common.model.GuestLocationsDTO;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH&J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH&J\b\u0010\u0010\u001a\u00020\rH&J\u0016\u0010\u0011\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H&J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isCacheExpiredForGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestLocation", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/model/GuestLocationsDTO;", "limit", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createGPSPointsForGuest", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestLocationsDTO", "updateGPSPointsForGuest", "removeAllGPSPoints", "deleteLocationsByIds", "ids", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "deleteAllLocationsOlderThanDate", "date", "Ljava/util/Date;", "deleteOldestItemsThatExceedRowLimit", "rowLimit", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GPSPointsCacheManager {
    static /* synthetic */ Object getGuestLocation$default(GPSPointsCacheManager gPSPointsCacheManager, Integer num, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGuestLocation");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        return gPSPointsCacheManager.getGuestLocation(num, continuation);
    }

    void createGPSPointsForGuest(@NotNull GuestLocationsDTO guestLocationsDTO);

    void deleteAllLocationsOlderThanDate(@NotNull Date date);

    void deleteLocationsByIds(@NotNull Set<String> ids);

    void deleteOldestItemsThatExceedRowLimit(int rowLimit);

    @Nullable
    Object getGuestLocation(@Nullable Integer num, @NotNull Continuation<? super GuestLocationsDTO> continuation);

    @Nullable
    Object isCacheExpiredForGuest(@NotNull String str, @NotNull Continuation<? super Boolean> continuation);

    void removeAllGPSPoints();

    void updateGPSPointsForGuest(@NotNull GuestLocationsDTO guestLocationsDTO);
}
