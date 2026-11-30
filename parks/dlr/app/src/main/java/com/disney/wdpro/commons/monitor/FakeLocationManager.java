package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.dash.dao.f0;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.Charsets;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 32\u00020\u0001:\u0002\u0018\"B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/commons/monitor/FakeLocationManager;", "Lcom/disney/wdpro/commons/monitor/l;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/monitor/l$a;", "listener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/monitor/l$a;)V", "", "resId", "", "f", "(I)Ljava/lang/String;", "", "Lcom/disney/wdpro/commons/monitor/FakeLocationManager$b;", "g", "()Ljava/util/Map;", "key", "", "h", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "", "a", "(Lcom/disney/wdpro/commons/utils/q;)Z", "", "minTimeMillis", "", "minDistanceMeters", "tag", "lowPower", "d", "(JFLjava/lang/String;Z)V", "b", "(Z)V", "refresh", "Landroid/location/Location;", "c", "(Z)Landroid/location/Location;", "e", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/monitor/l$a;", "getListener", "()Lcom/disney/wdpro/commons/monitor/l$a;", "locations", "Ljava/util/Map;", "currentLocation", "Landroid/location/Location;", "Companion", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class FakeLocationManager implements l {

    @NotNull
    private static final String LOCATION_SOURCE = "fake_location";

    @NotNull
    private final Context context;

    @NotNull
    private Location currentLocation;

    @NotNull
    private final l.a listener;

    @NotNull
    private final Map<String, LocationMockItem> locations;

    /* JADX INFO: renamed from: com.disney.wdpro.commons.monitor.FakeLocationManager$b, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/monitor/FakeLocationManager$b;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", f0.NAME_PROPERTY, "Ljava/lang/String;", "c", "", "latitude", "D", "a", "()D", "longitude", "b", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LocationMockItem {
        private final double latitude;
        private final double longitude;

        @NotNull
        private final String name;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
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

        @NotNull
        public String toString() {
            return "LocationMockItem(name=" + this.name + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    @Inject
    public FakeLocationManager(@NotNull Context context, @NotNull l.a aVar) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.context = context;
        this.listener = aVar;
        String strF = f(com.disney.wdpro.commons.s.locations_mock);
        Type type = new TypeToken<Map<String, ? extends LocationMockItem>>() { // from class: com.disney.wdpro.commons.monitor.FakeLocationManager$type$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Map<String, LocationMockItem> map = (Map) GsonInstrumentation.fromJson(new Gson(), strF, type);
        this.locations = map == null ? MapsKt.emptyMap() : map;
        this.currentLocation = new Location(LOCATION_SOURCE);
    }

    private final String f(int resId) throws IOException {
        InputStream inputStreamOpen = this.context.getResources().getAssets().open(this.context.getString(resId));
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        try {
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, Charsets.UTF_8);
        } catch (IOException unused) {
            return "";
        }
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public boolean a(@Nullable com.disney.wdpro.commons.utils.q bounds) {
        if (bounds != null) {
            return bounds.b(new com.disney.wdpro.commons.utils.p(this.currentLocation.getLatitude(), this.currentLocation.getLongitude()));
        }
        return false;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void b(boolean lowPower) {
        this.listener.onLocationUpdate(this.currentLocation);
    }

    @Override // com.disney.wdpro.commons.monitor.l
    @NotNull
    public Location c(boolean refresh) {
        return this.currentLocation;
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void d(long minTimeMillis, float minDistanceMeters, @Nullable String tag, boolean lowPower) {
        this.listener.onLocationUpdate(this.currentLocation);
    }

    @Override // com.disney.wdpro.commons.monitor.l
    public void e(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @NotNull
    public final Map<String, LocationMockItem> g() {
        return this.locations;
    }

    public final void h(@NotNull String key) {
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
}
