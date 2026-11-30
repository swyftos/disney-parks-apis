package com.disney.wdpro.locationservices.location_regions.log;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventDebugHandler;", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "<init>", "()V", "logEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "event", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEvent;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationEventDebugHandler implements DisneyLocationEventHandler {
    @Inject
    public DisneyLocationEventDebugHandler() {
    }

    @Override // com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler
    public void logEvent(@NotNull DisneyLocationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
