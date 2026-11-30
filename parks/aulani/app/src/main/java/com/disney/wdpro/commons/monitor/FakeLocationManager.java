package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.analytics.AdobeAnalyticsHelper;
import com.disney.wdpro.commons.R;
import com.disney.wdpro.commons.utils.LatitudeLongitude;
import com.disney.wdpro.commons.utils.LatitudeLongitudeBounds;
import com.disney.wdpro.dlog.DLog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: FakeLocationManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000fH\u0016J*\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\u0016H\u0016J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u0016H\u0016J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/commons/monitor/FakeLocationManager;", "Lcom/disney/wdpro/commons/monitor/LocationMonitor;", "context", "Landroid/content/Context;", "listener", "Lcom/disney/wdpro/commons/monitor/LocationMonitor$LocationMonitorListener;", "(Landroid/content/Context;Lcom/disney/wdpro/commons/monitor/LocationMonitor$LocationMonitorListener;)V", "getContext", "()Landroid/content/Context;", "currentLocation", "Landroid/location/Location;", "getListener", "()Lcom/disney/wdpro/commons/monitor/LocationMonitor$LocationMonitorListener;", "locations", "", "", "Lcom/disney/wdpro/commons/monitor/FakeLocationManager$LocationMockItem;", "getJsonString", "resId", "", "getLastKnownLocation", "refresh", "", "getLocations", "isLastKnownLocationInBounds", "bounds", "Lcom/disney/wdpro/commons/utils/LatitudeLongitudeBounds;", "removeRepeatingLocationUpdates", "", "tag", "scheduleRepeatingLocationUpdates", "minTimeMillis", "", "minDistanceMeters", "", "lowPower", "scheduleSingleLocationUpdate", "setLocation", "key", "Companion", "LocationMockItem", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class FakeLocationManager implements LocationMonitor {
    private static final String LOCATION_SOURCE = "fake_location";
    private final Context context;
    private Location currentLocation;
    private final LocationMonitor.LocationMonitorListener listener;
    private final Map<String, LocationMockItem> locations;

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void removeRepeatingLocationUpdates(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.disney.wdpro.commons.monitor.FakeLocationManager$type$1] */
    @Inject
    public FakeLocationManager(Context context, LocationMonitor.LocationMonitorListener locationMonitorListener) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationMonitorListener, "listener");
        this.context = context;
        this.listener = locationMonitorListener;
        String jsonString = getJsonString(R.string.locations_mock);
        Type type = new TypeToken<Map<String, ? extends LocationMockItem>>() { // from class: com.disney.wdpro.commons.monitor.FakeLocationManager$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<Map<S…tionMockItem>?>() {}.type");
        Gson gson = new Gson();
        Map<String, LocationMockItem> map = (Map) (!(gson instanceof Gson) ? gson.fromJson(jsonString, type) : GsonInstrumentation.fromJson(gson, jsonString, type));
        this.locations = map == null ? MapsKt.emptyMap() : map;
        this.currentLocation = new Location(LOCATION_SOURCE);
    }

    public final Context getContext() {
        return this.context;
    }

    public final LocationMonitor.LocationMonitorListener getListener() {
        return this.listener;
    }

    public final Map<String, LocationMockItem> getLocations() {
        return this.locations;
    }

    public final void setLocation(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LocationMockItem locationMockItem = this.locations.get(key);
        this.currentLocation.setLatitude(locationMockItem != null ? locationMockItem.getLatitude() : 0.0d);
        this.currentLocation.setLongitude(locationMockItem != null ? locationMockItem.getLongitude() : 0.0d);
        this.currentLocation.setAccuracy(1.0f);
        this.currentLocation.setTime(System.currentTimeMillis());
        this.currentLocation.setSpeed(0.0f);
        this.currentLocation.setAltitude(1.0d);
        this.currentLocation.setBearing(0.0f);
    }

    private final String getJsonString(int resId) throws IOException {
        InputStream inputStreamOpen = this.context.getResources().getAssets().open(this.context.getString(resId));
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "context.resources.assets…context.getString(resId))");
        try {
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, Charsets.UTF_8);
        } catch (IOException e) {
            DLog.e(e, "Error parsing Fake Location JSON", new Object[0]);
            return "";
        }
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public boolean isLastKnownLocationInBounds(LatitudeLongitudeBounds bounds) {
        if (bounds != null) {
            return bounds.contains(new LatitudeLongitude(this.currentLocation.getLatitude(), this.currentLocation.getLongitude()));
        }
        return false;
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void scheduleRepeatingLocationUpdates(long minTimeMillis, float minDistanceMeters, String tag, boolean lowPower) {
        this.listener.onLocationUpdate(this.currentLocation);
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public void scheduleSingleLocationUpdate(boolean lowPower) {
        this.listener.onLocationUpdate(this.currentLocation);
    }

    @Override // com.disney.wdpro.commons.monitor.LocationMonitor
    public Location getLastKnownLocation(boolean refresh) {
        return this.currentLocation;
    }

    /* JADX INFO: compiled from: FakeLocationManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commons/monitor/FakeLocationManager$LocationMockItem;", "", "name", "", AdobeAnalyticsHelper.KEY_LATITUDE, "", AdobeAnalyticsHelper.KEY_LONGITUDE, "(Ljava/lang/String;DD)V", "getLatitude", "()D", "getLongitude", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class LocationMockItem {
        private final double latitude;
        private final double longitude;
        private final String name;

        public static /* synthetic */ LocationMockItem copy$default(LocationMockItem locationMockItem, String str, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = locationMockItem.name;
            }
            if ((i & 2) != 0) {
                d = locationMockItem.latitude;
            }
            if ((i & 4) != 0) {
                d2 = locationMockItem.longitude;
            }
            return locationMockItem.copy(str, d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        public final LocationMockItem copy(String name, double latitude, double longitude) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new LocationMockItem(name, latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocationMockItem)) {
                return false;
            }
            LocationMockItem locationMockItem = (LocationMockItem) other;
            return Intrinsics.areEqual(this.name, locationMockItem.name) && Double.compare(this.latitude, locationMockItem.latitude) == 0 && Double.compare(this.longitude, locationMockItem.longitude) == 0;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude);
        }

        public String toString() {
            return "LocationMockItem(name=" + this.name + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ')';
        }

        public LocationMockItem(String str, double d, double d2) {
            Intrinsics.checkNotNullParameter(str, "name");
            this.name = str;
            this.latitude = d;
            this.longitude = d2;
        }

        public /* synthetic */ LocationMockItem(String str, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? 0.0d : d2);
        }

        public final String getName() {
            return this.name;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }
    }
}
