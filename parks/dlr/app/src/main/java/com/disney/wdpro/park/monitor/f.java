package com.disney.wdpro.park.monitor;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.utils.x;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u000fB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/monitor/f;", "", "Landroid/content/Context;", "appContext", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/braze/c;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/monitor/l;)V", "Landroid/location/Location;", "a", "()Landroid/location/Location;", "location", "", "b", "(Landroid/location/Location;)V", "", "isRequestImmediateDataFlush", "isForeground", "forceTrack", "d", "(ZZZ)V", "Landroid/content/Context;", "Lcom/disney/wdpro/park/braze/c;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/monitor/l;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    @NotNull
    private static final String MOST_RECENT_LOCATION = "most_recent_location";

    @NotNull
    private static final String STORAGE = "storage";
    private static final double TEN_METERS = 10.0d;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context appContext;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull Context context, @NotNull com.disney.wdpro.park.braze.c cVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        this.appContext = context;
        this.brazeHelper = cVar;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        this.locationMonitor = lVar;
    }

    private final Location a() {
        LocationWrapper locationWrapper = (LocationWrapper) x.d(this.appContext, MOST_RECENT_LOCATION, (String) null, LocationWrapper.class);
        if (locationWrapper == null) {
            return null;
        }
        Location location = new Location(STORAGE);
        location.setLatitude(locationWrapper.getLatitude());
        location.setLongitude(locationWrapper.getLongitude());
        location.setAltitude(locationWrapper.getAltitude());
        location.setAccuracy(locationWrapper.getAccuracy());
        return location;
    }

    private final void b(Location location) {
        x.r(this.appContext, MOST_RECENT_LOCATION, new LocationWrapper(location.getLatitude(), location.getLongitude(), location.getAltitude(), location.getAccuracy()), LocationWrapper.class);
    }

    public static /* synthetic */ void e(f fVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        fVar.d(z, z2, z3);
    }

    @JvmOverloads
    public final void c() {
        e(this, false, false, false, 7, null);
    }

    @JvmOverloads
    public final synchronized void d(boolean isRequestImmediateDataFlush, boolean isForeground, boolean forceTrack) {
        try {
            Location locationC = this.locationMonitor.c(true);
            if (locationC != null) {
                Location locationA = a();
                if (locationA == null || locationC.distanceTo(locationA) > TEN_METERS || forceTrack) {
                    this.brazeHelper.h(locationC, isRequestImmediateDataFlush);
                    if (isForeground) {
                        this.analyticsHelper.p(locationC, MapsKt.emptyMap());
                        if (isRequestImmediateDataFlush) {
                            this.analyticsHelper.q();
                        }
                    }
                    this.crashHelper.setAttribute("wifiLat", String.valueOf(locationC.getLatitude()));
                    this.crashHelper.setAttribute("wifiLong", String.valueOf(locationC.getLongitude()));
                    b(locationC);
                }
            } else {
                this.crashHelper.removeAttribute("wifiLat");
                this.crashHelper.removeAttribute("wifiLong");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
