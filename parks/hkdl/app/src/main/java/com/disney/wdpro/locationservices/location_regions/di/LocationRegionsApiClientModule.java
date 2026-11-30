package com.disney.wdpro.locationservices.location_regions.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.OptionalTypeAdapterFactory;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClient;
import com.disney.wdpro.locationservices.location_regions.services.client.LocationRegionsApiClientImpl;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.google.common.base.m;
import com.google.gson.GsonBuilder;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nx.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsApiClientModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/httpclient/l;", "httpApiClient", "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "environment", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "deviceTime", "Lcom/google/common/base/m;", "Lcom/disney/wdpro/httpclient/w;", "authInterceptor", "Lnx/a;", "authProvider", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", "sdkClientVersion", "Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "provideApiClient", "(Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;Lcom/google/common/base/m;Lnx/a;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;)Lcom/disney/wdpro/locationservices/location_regions/services/client/LocationRegionsApiClient;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationRegionsApiClientModule {
    @Singleton
    public final LocationRegionsApiClient provideApiClient(l httpApiClient, LocationRegionsEnvironment environment, DeviceTime deviceTime, @Named(LocationRegionsAuthModule.LOCATION_REGIONS_AUTH_INTERCEPTOR) m<w> authInterceptor, a authProvider, LocationServicesSDKClientVersion sdkClientVersion) {
        Intrinsics.checkNotNullParameter(httpApiClient, "httpApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(authInterceptor, "authInterceptor");
        Intrinsics.checkNotNullParameter(authProvider, "authProvider");
        Intrinsics.checkNotNullParameter(sdkClientVersion, "sdkClientVersion");
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(new OptionalTypeAdapterFactory());
        j.b bVar = new j.b(gsonBuilder);
        h.a aVar = new h.a(gsonBuilder);
        w aVar2 = authInterceptor.d() ? (w) authInterceptor.c() : new ox.a(authProvider);
        Intrinsics.checkNotNull(aVar2);
        return new LocationRegionsApiClientImpl(httpApiClient, environment, aVar, bVar, deviceTime, aVar2, sdkClientVersion, null, 128, null);
    }
}
