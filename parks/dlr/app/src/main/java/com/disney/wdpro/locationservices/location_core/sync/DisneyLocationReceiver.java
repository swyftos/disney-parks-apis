package com.disney.wdpro.locationservices.location_core.sync;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.google.android.gms.location.GeofencingEvent;
import com.google.android.gms.location.LocationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisneyLocationReceiver extends BroadcastReceiver {

    @NotNull
    private static final String ACTION_GEOFENCE = "com.disney.wdpro.locationservices.DisneyLocationReceiver.GEOFENCE";

    @NotNull
    private static final String ACTION_LOCATION = "com.disney.wdpro.locationservices.DisneyLocationReceiver.LOCATION";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/sync/DisneyLocationReceiver$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "ACTION_LOCATION", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ACTION_GEOFENCE", "getGeofencePendingIntent", "Landroid/app/PendingIntent;", "context", "Landroid/content/Context;", "getGeofencePendingIntent$location_core_release", "getLocationPendingIntent", "getLocationPendingIntent$location_core_release", "getIntentFlag", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int getIntentFlag() {
            return Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        }

        @NotNull
        public final PendingIntent getGeofencePendingIntent$location_core_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DisneyLocationReceiver.class);
            intent.setAction(DisneyLocationReceiver.ACTION_GEOFENCE);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, getIntentFlag());
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            return broadcast;
        }

        @NotNull
        public final PendingIntent getLocationPendingIntent$location_core_release(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) DisneyLocationReceiver.class);
            intent.setAction(DisneyLocationReceiver.ACTION_LOCATION);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, getIntentFlag());
            Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
            return broadcast;
        }

        private Companion() {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        GeofencingEvent geofencingEventFromIntent;
        Location triggeringLocation;
        DisneyLocationSource disneyLocationSource;
        LocationResult locationResultExtractResult;
        Location lastLocation;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 1210768150) {
                if (iHashCode == 1272262475 && action.equals(ACTION_LOCATION) && (locationResultExtractResult = LocationResult.extractResult(intent)) != null && (lastLocation = locationResultExtractResult.getLastLocation()) != null) {
                    DisneyLocationJobScheduler.INSTANCE.scheduleJob$location_core_release(context, lastLocation, DisneyLocationSource.BACKGROUND_LOCATION);
                    return;
                }
                return;
            }
            if (!action.equals(ACTION_GEOFENCE) || (geofencingEventFromIntent = GeofencingEvent.fromIntent(intent)) == null || (triggeringLocation = geofencingEventFromIntent.getTriggeringLocation()) == null) {
                return;
            }
            int geofenceTransition = geofencingEventFromIntent.getGeofenceTransition();
            if (geofenceTransition != 1) {
                disneyLocationSource = geofenceTransition != 4 ? DisneyLocationSource.GEOFENCE_EXIT : DisneyLocationSource.GEOFENCE_DWELL;
            } else {
                disneyLocationSource = DisneyLocationSource.GEOFENCE_ENTER;
            }
            DisneyLocationJobScheduler.INSTANCE.scheduleJob$location_core_release(context, triggeringLocation, disneyLocationSource);
        }
    }
}
