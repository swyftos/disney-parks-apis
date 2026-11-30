package com.disney.wdpro.locationservices.location_core.data.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0012J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "sharedPreferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "prefsReader", "prefsEditor", "Landroid/content/SharedPreferences$Editor;", "getLastSavedGeofenceEventFor", "Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventData;", "regionId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "saveGeofenceEvent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "geofenceEventData", "clear", "saveEventType", "eventType", "Lcom/disney/wdpro/locationservices/location_core/data/storage/GeofenceEventType;", "getEventTypeFor", "getEventTypeKeyFor", "Companion", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LastSavedGeofencePrefs {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String EVENT_TYPE_KEY = "EVENT_TYPE_";

    @NotNull
    private static final String PREFS_FILENAME = "LocationRegionsLastSavedGeofencePrefs";

    @NotNull
    private final SharedPreferences.Editor prefsEditor;

    @NotNull
    private final SharedPreferences prefsReader;
    private final SharedPreferences sharedPreferences;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/locationservices/location_core/data/storage/LastSavedGeofencePrefs$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "EVENT_TYPE_KEY", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "PREFS_FILENAME", "location-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public LastSavedGeofencePrefs(@NotNull WeakReference<Context> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Context context = weakReference.get();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILENAME, 0);
        this.sharedPreferences = sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        this.prefsReader = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        this.prefsEditor = editorEdit;
    }

    private final GeofenceEventType getEventTypeFor(String regionId) {
        return GeofenceEventType.INSTANCE.from(this.prefsReader.getInt(getEventTypeKeyFor(regionId), -1));
    }

    private final String getEventTypeKeyFor(String regionId) {
        return EVENT_TYPE_KEY + regionId;
    }

    private final void saveEventType(String regionId, GeofenceEventType eventType) {
        this.prefsEditor.putInt(getEventTypeKeyFor(regionId), eventType.getValue()).apply();
    }

    public final void clear() {
        this.prefsEditor.clear().apply();
    }

    @Nullable
    public final GeofenceEventData getLastSavedGeofenceEventFor(@NotNull String regionId) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        GeofenceEventType eventTypeFor = getEventTypeFor(regionId);
        if (eventTypeFor != GeofenceEventType.UNKNOWN) {
            return new GeofenceEventData(regionId, eventTypeFor);
        }
        return null;
    }

    public final void saveGeofenceEvent(@NotNull GeofenceEventData geofenceEventData) {
        Intrinsics.checkNotNullParameter(geofenceEventData, "geofenceEventData");
        saveEventType(geofenceEventData.getRegionId(), geofenceEventData.getEventType());
    }
}
