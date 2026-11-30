package qv;

import android.location.Location;
import b30.k;
import com.disney.wdpro.commons.monitor.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ps.c;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lqv/a;", "Lps/c;", "Lqm/j;", "analyticsHelper", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lb30/k;", "geofencePolygonCoordinatesProviderImpl", "<init>", "(Lqm/j;Lcom/disney/wdpro/commons/monitor/l;Lb30/k;)V", "Landroid/location/Location;", "a", "()Landroid/location/Location;", "Lcom/disney/wdpro/commons/monitor/l;", "Lb30/k;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHKDLFacilityUIAnalyticsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLFacilityUIAnalyticsTracker.kt\ncom/disney/wdpro/hkdl/analytics/HKDLFacilityUIAnalyticsTracker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class a extends c {
    private final k geofencePolygonCoordinatesProviderImpl;
    private final l locationMonitor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(j jVar, l lVar, k kVar) {
        super(jVar, lVar);
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar, "geofencePolygonCoordinatesProviderImpl");
        this.locationMonitor = lVar;
        this.geofencePolygonCoordinatesProviderImpl = kVar;
    }

    @Override // ps.c
    public Location a() {
        Location locationB = this.locationMonitor.b(true);
        if (locationB != null) {
            return this.geofencePolygonCoordinatesProviderImpl.a(locationB);
        }
        return null;
    }
}
