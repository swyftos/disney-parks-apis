package com.disney.wdpro.locationservices.location_core;

import android.location.Location;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_core.geofence.model.DisneyGeofence;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0005H&J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\r\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\bJ\u001c\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH¦@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH¦@¢\u0006\u0002\u0010\u0010J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/DisneyLocationManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "start", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locationRequestConfig", "Lcom/disney/wdpro/locationservices/location_core/LocationRequestConfig;", "getImmediateLocation", "Landroid/location/Location;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveLocationRequestConfig", "getAllGeofences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_core/geofence/model/DisneyGeofence;", "removeAllGeofences", "geofenceIds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addGeofences", "geofences", "isActive", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "stopLocationPolling", "stop", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DisneyLocationManager {
    static /* synthetic */ void start$default(DisneyLocationManager disneyLocationManager, LocationRequestConfig locationRequestConfig, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i & 1) != 0) {
            locationRequestConfig = null;
        }
        disneyLocationManager.start(locationRequestConfig);
    }

    @Nullable
    Object addGeofences(@NotNull List<DisneyGeofence> list, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    LocationRequestConfig getActiveLocationRequestConfig();

    @Nullable
    Object getAllGeofences(@NotNull Continuation<? super List<DisneyGeofence>> continuation);

    @Nullable
    Object getImmediateLocation(@NotNull Continuation<? super Location> continuation);

    boolean isActive();

    @Nullable
    Object removeAllGeofences(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object removeAllGeofences(@NotNull Continuation<? super Unit> continuation);

    void start(@Nullable LocationRequestConfig locationRequestConfig);

    void stop();

    void stopLocationPolling();
}
