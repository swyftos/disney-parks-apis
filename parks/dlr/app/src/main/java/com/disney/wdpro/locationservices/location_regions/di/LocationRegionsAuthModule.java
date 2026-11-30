package com.disney.wdpro.locationservices.location_regions.di;

import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import javax.inject.Named;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsAuthModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Lcom/disney/wdpro/httpclient/w;", "optionalDefaultAuthInterceptor", "()Lcom/disney/wdpro/httpclient/w;", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class LocationRegionsAuthModule {

    @NotNull
    public static final String LOCATION_REGIONS_AUTH_INTERCEPTOR = "LocationRegionsAuthInterceptor";

    @Named(LOCATION_REGIONS_AUTH_INTERCEPTOR)
    @NotNull
    public abstract w optionalDefaultAuthInterceptor();
}
