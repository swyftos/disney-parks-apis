package pv;

import android.location.Location;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001b"}, d2 = {"Lpv/e;", "Lqm/e;", "Lqm/i;", "analyticsEnvironment", "Lqm/n;", "crashHelper", "Lrm/d;", "productsCustomFormattingUtil", "Lqm/k;", "analyticsListener", "Lqm/m;", "analyticsSecretConfig", "Lb30/k;", "geofencePolygonVerticesProviderImpl", "<init>", "(Lqm/i;Lqm/n;Lrm/d;Lqm/k;Lqm/m;Lb30/k;)V", "Landroid/location/Location;", "location", "", "", "analyticsContext", "", "l", "(Landroid/location/Location;Ljava/util/Map;)V", "Lb30/k;", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends qm.e {
    private final b30.k geofencePolygonVerticesProviderImpl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public e(qm.i iVar, qm.n nVar, rm.d dVar, qm.k kVar, qm.m mVar, b30.k kVar2) {
        super(iVar, nVar, dVar, kVar, mVar);
        Intrinsics.checkNotNullParameter(iVar, "analyticsEnvironment");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dVar, "productsCustomFormattingUtil");
        Intrinsics.checkNotNullParameter(mVar, "analyticsSecretConfig");
        Intrinsics.checkNotNullParameter(kVar2, "geofencePolygonVerticesProviderImpl");
        this.geofencePolygonVerticesProviderImpl = kVar2;
    }

    @Override // qm.j
    public void l(Location location, Map<String, String> analyticsContext) {
        Location locationA;
        if (!s() || location == null || (locationA = this.geofencePolygonVerticesProviderImpl.a(location)) == null) {
            return;
        }
        Map<String, String> mapT = t(analyticsContext);
        mapT.put("lat", String.valueOf(locationA.getLatitude()));
        mapT.put("long", String.valueOf(locationA.getLongitude()));
        v("Location", mapT);
    }
}
