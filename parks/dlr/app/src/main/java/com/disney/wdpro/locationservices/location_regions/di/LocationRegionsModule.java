package com.disney.wdpro.locationservices.location_regions.di;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManager;
import com.disney.wdpro.locationservices.location_core.DisneyLocationManagerImpl;
import com.disney.wdpro.locationservices.location_core.LocationManagerConfig;
import com.disney.wdpro.locationservices.location_core.data.storage.LastSavedGeofencePrefs;
import com.disney.wdpro.locationservices.location_core.geocoder.GeocoderHelper;
import com.disney.wdpro.locationservices.location_core.geofence.DisneyLocationGeofenceRepository;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitorImpl;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandler;
import com.disney.wdpro.locationservices.location_regions.analytics.LocationServicesEventHandlerImpl;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceInfo;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.input_resource.GPSPointsCacheManagerImpl;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManager;
import com.disney.wdpro.locationservices.location_regions.data.storage.region_resource.AvailableRegionsManagerImpl;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventDebugHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventHandler;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLogger;
import com.disney.wdpro.locationservices.location_regions.log.DisneyLocationEventLoggerImpl;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyRegionStatusManager;
import com.disney.wdpro.locationservices.location_regions.strategy.DisneyUberRegionStatusManager;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u001b\u0010\u001d\u001a\u00020\u001e2\u0011\u0010\u001f\u001a\r\u0012\t\u0012\u00070\u001a¢\u0006\u0002\b!0 H\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0007J\u0016\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007J\u0010\u0010-\u001a\u00020.2\u0006\u0010,\u001a\u00020\u0006H\u0007J\u0016\u0010/\u001a\u0002002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007J\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0007J\b\u00107\u001a\u000204H\u0007J\b\u00108\u001a\u000206H\u0007J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0007¨\u0006="}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/di/LocationRegionsModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "provideAppContextWeakReference", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "context", "provideLocationManagerConfig", "Lcom/disney/wdpro/locationservices/location_core/LocationManagerConfig;", "provideDisneyLocationManager", "Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", "locationManagerConfig", "geofenceRepository", "Lcom/disney/wdpro/locationservices/location_core/geofence/DisneyLocationGeofenceRepository;", "provideDisneyLocationRegionsMonitor", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitor;", "disneyLocationRegionsMonitorImpl", "Lcom/disney/wdpro/locationservices/location_regions/DisneyLocationRegionsMonitorImpl;", "provideDisneyLocationRegionsMonitor$location_regions_release", "provideDisneyRegionStatusManager", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyRegionStatusManager;", "disneyClassicRegionStatusManager", "Lcom/disney/wdpro/locationservices/location_regions/strategy/DisneyUberRegionStatusManager;", "provideDisneyRegionStatusManager$location_regions_release", "provideEventHandler", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventHandler;", "eventDebugHandler", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventDebugHandler;", "provideLocationEventLogger", "Lcom/disney/wdpro/locationservices/location_regions/log/DisneyLocationEventLogger;", "eventHandlers", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lkotlin/jvm/JvmSuppressWildcards;", "provideGPSPointsCacheManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManager;", "gpsPointsCacheManagerImpl", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/input_resource/GPSPointsCacheManagerImpl;", "provideAvailableRegionsManager", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManager;", "availableRegionsManagerImpl", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/region_resource/AvailableRegionsManagerImpl;", "provideLastSavedGeofencePrefs", "Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs;", "appContext", "provideGeocoderHelper", "Lcom/disney/wdpro/locationservices/location_core/geocoder/GeocoderHelper;", "provideDeviceInfo", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceInfo;", "provideDeviceTime", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "timeZone", "Ljava/util/TimeZone;", "locale", "Ljava/util/Locale;", "provideTimeZone", "provideLocale", "provideLocationServiceEventHandler", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandler;", "locationServicesEventHandlerImpl", "Lcom/disney/wdpro/locationservices/location_regions/analytics/LocationServicesEventHandlerImpl;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsModule {
    @Singleton
    @NotNull
    public final WeakReference<Context> provideAppContextWeakReference(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new WeakReference<>(context);
    }

    @Singleton
    @NotNull
    public final AvailableRegionsManager provideAvailableRegionsManager(@NotNull AvailableRegionsManagerImpl availableRegionsManagerImpl) {
        Intrinsics.checkNotNullParameter(availableRegionsManagerImpl, "availableRegionsManagerImpl");
        return availableRegionsManagerImpl;
    }

    @Singleton
    @NotNull
    public final DeviceInfo provideDeviceInfo(@NotNull WeakReference<Context> appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new DeviceInfo(appContext);
    }

    @Singleton
    @NotNull
    public final DeviceTime provideDeviceTime(@NotNull TimeZone timeZone, @NotNull Locale locale) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new DeviceTime(locale, timeZone);
    }

    @Singleton
    @NotNull
    public final DisneyLocationManager provideDisneyLocationManager(@NotNull LocationManagerConfig locationManagerConfig, @NotNull DisneyLocationGeofenceRepository geofenceRepository) {
        Intrinsics.checkNotNullParameter(locationManagerConfig, "locationManagerConfig");
        Intrinsics.checkNotNullParameter(geofenceRepository, "geofenceRepository");
        return new DisneyLocationManagerImpl(locationManagerConfig, geofenceRepository);
    }

    @Singleton
    @NotNull
    public final DisneyLocationRegionsMonitor provideDisneyLocationRegionsMonitor$location_regions_release(@NotNull DisneyLocationRegionsMonitorImpl disneyLocationRegionsMonitorImpl) {
        Intrinsics.checkNotNullParameter(disneyLocationRegionsMonitorImpl, "disneyLocationRegionsMonitorImpl");
        return disneyLocationRegionsMonitorImpl;
    }

    @Singleton
    @NotNull
    public final DisneyRegionStatusManager provideDisneyRegionStatusManager$location_regions_release(@NotNull DisneyUberRegionStatusManager disneyClassicRegionStatusManager) {
        Intrinsics.checkNotNullParameter(disneyClassicRegionStatusManager, "disneyClassicRegionStatusManager");
        return disneyClassicRegionStatusManager;
    }

    @NotNull
    public final DisneyLocationEventHandler provideEventHandler(@NotNull DisneyLocationEventDebugHandler eventDebugHandler) {
        Intrinsics.checkNotNullParameter(eventDebugHandler, "eventDebugHandler");
        return eventDebugHandler;
    }

    @Singleton
    @NotNull
    public final GPSPointsCacheManager provideGPSPointsCacheManager(@NotNull GPSPointsCacheManagerImpl gpsPointsCacheManagerImpl) {
        Intrinsics.checkNotNullParameter(gpsPointsCacheManagerImpl, "gpsPointsCacheManagerImpl");
        return gpsPointsCacheManagerImpl;
    }

    @Singleton
    @NotNull
    public final GeocoderHelper provideGeocoderHelper(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new GeocoderHelper(appContext);
    }

    @Singleton
    @NotNull
    public final LastSavedGeofencePrefs provideLastSavedGeofencePrefs(@NotNull WeakReference<Context> appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new LastSavedGeofencePrefs(appContext);
    }

    @Singleton
    @NotNull
    public final Locale provideLocale() {
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        return locale;
    }

    @Singleton
    @NotNull
    public final DisneyLocationEventLogger provideLocationEventLogger(@NotNull Set<DisneyLocationEventHandler> eventHandlers) {
        Intrinsics.checkNotNullParameter(eventHandlers, "eventHandlers");
        return new DisneyLocationEventLoggerImpl(eventHandlers);
    }

    @Singleton
    @NotNull
    public final LocationManagerConfig provideLocationManagerConfig(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LocationManagerConfig(new WeakReference(context.getApplicationContext()));
    }

    @Singleton
    @NotNull
    public final LocationServicesEventHandler provideLocationServiceEventHandler(@NotNull LocationServicesEventHandlerImpl locationServicesEventHandlerImpl) {
        Intrinsics.checkNotNullParameter(locationServicesEventHandlerImpl, "locationServicesEventHandlerImpl");
        return locationServicesEventHandlerImpl;
    }

    @Singleton
    @NotNull
    public final TimeZone provideTimeZone() {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Intrinsics.checkNotNullExpressionValue(timeZone, "getTimeZone(...)");
        return timeZone;
    }
}
