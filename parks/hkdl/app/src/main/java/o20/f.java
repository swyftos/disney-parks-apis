package o20;

import android.content.Context;
import android.location.Location;
import bp.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u000fB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006!"}, d2 = {"Lo20/f;", "", "Landroid/content/Context;", "appContext", "Lc10/c;", "brazeHelper", "Lqm/j;", "analyticsHelper", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "<init>", "(Landroid/content/Context;Lc10/c;Lqm/j;Lqm/n;Lcom/disney/wdpro/commons/monitor/l;)V", "Landroid/location/Location;", "a", "()Landroid/location/Location;", "location", "", "b", "(Landroid/location/Location;)V", "", "isRequestImmediateDataFlush", "isForeground", "forceTrack", "d", "(ZZZ)V", "Landroid/content/Context;", "Lc10/c;", "Lqm/j;", "Lqm/n;", "Lcom/disney/wdpro/commons/monitor/l;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class f {
    private final qm.j analyticsHelper;
    private final Context appContext;
    private final c10.c brazeHelper;
    private final n crashHelper;
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    public static final int $stable = 8;

    @Inject
    public f(Context context, c10.c cVar, qm.j jVar, n nVar, com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        this.appContext = context;
        this.brazeHelper = cVar;
        this.analyticsHelper = jVar;
        this.crashHelper = nVar;
        this.locationMonitor = lVar;
    }

    private final Location a() {
        LocationWrapper locationWrapper = (LocationWrapper) x.d(this.appContext, "most_recent_location", (String) null, LocationWrapper.class);
        if (locationWrapper == null) {
            return null;
        }
        Location location = new Location("storage");
        location.setLatitude(locationWrapper.getLatitude());
        location.setLongitude(locationWrapper.getLongitude());
        location.setAltitude(locationWrapper.getAltitude());
        location.setAccuracy(locationWrapper.getAccuracy());
        return location;
    }

    private final void b(Location location) {
        x.r(this.appContext, "most_recent_location", new LocationWrapper(location.getLatitude(), location.getLongitude(), location.getAltitude(), location.getAccuracy()), LocationWrapper.class);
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
            Location locationB = this.locationMonitor.b(true);
            if (locationB != null) {
                Location locationA = a();
                if (locationA == null || locationB.distanceTo(locationA) > 10.0d || forceTrack) {
                    this.brazeHelper.h(locationB, isRequestImmediateDataFlush);
                    if (isForeground) {
                        this.analyticsHelper.l(locationB, MapsKt.emptyMap());
                        if (isRequestImmediateDataFlush) {
                            this.analyticsHelper.n();
                        }
                    }
                    this.crashHelper.setAttribute("wifiLat", String.valueOf(locationB.getLatitude()));
                    this.crashHelper.setAttribute("wifiLong", String.valueOf(locationB.getLongitude()));
                    b(locationB);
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
