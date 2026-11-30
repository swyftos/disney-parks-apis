package com.disney.wdpro.locationservices.location_regions;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.CurrentPlace;
import com.disney.wdpro.locationservices.location_regions.commons.models.Region;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.locationservices.location_regions.domain.common.Result;
import com.disney.wdpro.locationservices.location_regions.domain.use_case.get_entered_regions.DisneyLocationRegionsMonitorError;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J*\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000f0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\fH¦@¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f0\fH¦@¢\u0006\u0002\u0010\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "initialize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "configuration", "Lcom/disney/wdpro/locationservices/location_regions/configuration/LocationRegionsConfiguration;", "startTracking", "stopTracking", "isTrackingStarted", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isAnonymousMode", "getEnteredRegions", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/commons/models/Region;", "Lcom/disney/wdpro/locationservices/location_regions/domain/use_case/get_entered_regions/DisneyLocationRegionsMonitorError;", "cacheTtlInMillis", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCountryCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentPlace", "Lcom/disney/wdpro/locationservices/location_core/geofence/model/CurrentPlace;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyLocationRegionsMonitor {
    static /* synthetic */ Object getEnteredRegions$default(DisneyLocationRegionsMonitor disneyLocationRegionsMonitor, long j, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEnteredRegions");
        }
        if ((i & 1) != 0) {
            j = 10000;
        }
        return disneyLocationRegionsMonitor.getEnteredRegions(j, continuation);
    }

    @Nullable
    Object getCountryCode(@NotNull Continuation<? super Result<String, ? extends DisneyLocationRegionsMonitorError>> continuation);

    @Nullable
    Object getCurrentPlace(@NotNull Continuation<? super Result<CurrentPlace, ? extends DisneyLocationRegionsMonitorError>> continuation);

    @Nullable
    Object getEnteredRegions(long j, @NotNull Continuation<? super Result<? extends Set<Region>, ? extends DisneyLocationRegionsMonitorError>> continuation);

    void initialize(@NotNull LocationRegionsConfiguration configuration);

    boolean isAnonymousMode();

    boolean isTrackingStarted();

    void startTracking();

    void stopTracking();
}
