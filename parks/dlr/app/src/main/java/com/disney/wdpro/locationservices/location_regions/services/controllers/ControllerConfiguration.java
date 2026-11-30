package com.disney.wdpro.locationservices.location_regions.services.controllers;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.w;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.services.environment.LocationRegionsEnvironment;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJV\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b3\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b9\u0010\u001f¨\u0006:"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/l;", "apiClient", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/httpclient/j;", "encoder", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "deviceTime", "Lcom/disney/wdpro/httpclient/w;", "interceptor", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", "sdkClientVersion", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;Lcom/disney/wdpro/httpclient/w;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;)V", "component1", "()Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "component2", "()Lcom/disney/wdpro/httpclient/l;", "component3", "()Lcom/disney/wdpro/httpclient/h;", "component4", "()Lcom/disney/wdpro/httpclient/j;", "component5", "()Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "component6", "()Lcom/disney/wdpro/httpclient/w;", "component7", "()Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", "copy", "(Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;Lcom/disney/wdpro/httpclient/l;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/httpclient/j;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;Lcom/disney/wdpro/httpclient/w;Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;)Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "()Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", "()I", "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/locationservices/location_regions/services/environment/LocationRegionsEnvironment;", "getEnvironment", "Lcom/disney/wdpro/httpclient/l;", "getApiClient", "Lcom/disney/wdpro/httpclient/h;", "getDecoder", "Lcom/disney/wdpro/httpclient/j;", "getEncoder", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "getDeviceTime", "Lcom/disney/wdpro/httpclient/w;", "getInterceptor", "Lcom/disney/wdpro/locationservices/location_regions/services/models/common/LocationServicesSDKClientVersion;", "getSdkClientVersion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ControllerConfiguration {

    @NotNull
    private final l apiClient;

    @NotNull
    private final h decoder;

    @NotNull
    private final DeviceTime deviceTime;

    @NotNull
    private final j encoder;

    @NotNull
    private final LocationRegionsEnvironment environment;

    @NotNull
    private final w interceptor;

    @NotNull
    private final LocationServicesSDKClientVersion sdkClientVersion;

    public ControllerConfiguration(@NotNull LocationRegionsEnvironment locationRegionsEnvironment, @NotNull l lVar, @NotNull h hVar, @NotNull j jVar, @NotNull DeviceTime deviceTime, @NotNull w wVar, @NotNull LocationServicesSDKClientVersion locationServicesSDKClientVersion) {
        Intrinsics.checkNotNullParameter(locationRegionsEnvironment, "environment");
        Intrinsics.checkNotNullParameter(lVar, "apiClient");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(jVar, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(wVar, "interceptor");
        Intrinsics.checkNotNullParameter(locationServicesSDKClientVersion, "sdkClientVersion");
        this.environment = locationRegionsEnvironment;
        this.apiClient = lVar;
        this.decoder = hVar;
        this.encoder = jVar;
        this.deviceTime = deviceTime;
        this.interceptor = wVar;
        this.sdkClientVersion = locationServicesSDKClientVersion;
    }

    public static /* synthetic */ ControllerConfiguration copy$default(ControllerConfiguration controllerConfiguration, LocationRegionsEnvironment locationRegionsEnvironment, l lVar, h hVar, j jVar, DeviceTime deviceTime, w wVar, LocationServicesSDKClientVersion locationServicesSDKClientVersion, int i, Object obj) {
        if ((i & 1) != 0) {
            locationRegionsEnvironment = controllerConfiguration.environment;
        }
        if ((i & 2) != 0) {
            lVar = controllerConfiguration.apiClient;
        }
        if ((i & 4) != 0) {
            hVar = controllerConfiguration.decoder;
        }
        if ((i & 8) != 0) {
            jVar = controllerConfiguration.encoder;
        }
        if ((i & 16) != 0) {
            deviceTime = controllerConfiguration.deviceTime;
        }
        if ((i & 32) != 0) {
            wVar = controllerConfiguration.interceptor;
        }
        if ((i & 64) != 0) {
            locationServicesSDKClientVersion = controllerConfiguration.sdkClientVersion;
        }
        w wVar2 = wVar;
        LocationServicesSDKClientVersion locationServicesSDKClientVersion2 = locationServicesSDKClientVersion;
        DeviceTime deviceTime2 = deviceTime;
        h hVar2 = hVar;
        return controllerConfiguration.copy(locationRegionsEnvironment, lVar, hVar2, jVar, deviceTime2, wVar2, locationServicesSDKClientVersion2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocationRegionsEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final l getApiClient() {
        return this.apiClient;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final h getDecoder() {
        return this.decoder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final j getEncoder() {
        return this.encoder;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final DeviceTime getDeviceTime() {
        return this.deviceTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final w getInterceptor() {
        return this.interceptor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocationServicesSDKClientVersion getSdkClientVersion() {
        return this.sdkClientVersion;
    }

    @NotNull
    public final ControllerConfiguration copy(@NotNull LocationRegionsEnvironment environment, @NotNull l apiClient, @NotNull h decoder, @NotNull j encoder, @NotNull DeviceTime deviceTime, @NotNull w interceptor, @NotNull LocationServicesSDKClientVersion sdkClientVersion) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(sdkClientVersion, "sdkClientVersion");
        return new ControllerConfiguration(environment, apiClient, decoder, encoder, deviceTime, interceptor, sdkClientVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ControllerConfiguration)) {
            return false;
        }
        ControllerConfiguration controllerConfiguration = (ControllerConfiguration) other;
        return Intrinsics.areEqual(this.environment, controllerConfiguration.environment) && Intrinsics.areEqual(this.apiClient, controllerConfiguration.apiClient) && Intrinsics.areEqual(this.decoder, controllerConfiguration.decoder) && Intrinsics.areEqual(this.encoder, controllerConfiguration.encoder) && Intrinsics.areEqual(this.deviceTime, controllerConfiguration.deviceTime) && Intrinsics.areEqual(this.interceptor, controllerConfiguration.interceptor) && this.sdkClientVersion == controllerConfiguration.sdkClientVersion;
    }

    @NotNull
    public final l getApiClient() {
        return this.apiClient;
    }

    @NotNull
    public final h getDecoder() {
        return this.decoder;
    }

    @NotNull
    public final DeviceTime getDeviceTime() {
        return this.deviceTime;
    }

    @NotNull
    public final j getEncoder() {
        return this.encoder;
    }

    @NotNull
    public final LocationRegionsEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final w getInterceptor() {
        return this.interceptor;
    }

    @NotNull
    public final LocationServicesSDKClientVersion getSdkClientVersion() {
        return this.sdkClientVersion;
    }

    public int hashCode() {
        return (((((((((((this.environment.hashCode() * 31) + this.apiClient.hashCode()) * 31) + this.decoder.hashCode()) * 31) + this.encoder.hashCode()) * 31) + this.deviceTime.hashCode()) * 31) + this.interceptor.hashCode()) * 31) + this.sdkClientVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "ControllerConfiguration(environment=" + this.environment + ", apiClient=" + this.apiClient + ", decoder=" + this.decoder + ", encoder=" + this.encoder + ", deviceTime=" + this.deviceTime + ", interceptor=" + this.interceptor + ", sdkClientVersion=" + this.sdkClientVersion + ")";
    }
}
