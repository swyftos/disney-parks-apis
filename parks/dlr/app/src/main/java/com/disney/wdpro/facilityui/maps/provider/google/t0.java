package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.maps.pins.google.GoogleFinderClusterItem;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.common.collect.d3;
import com.google.common.collect.q1;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 J2\u00020\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003:\u0001KBA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010$J#\u0010*\u001a\u00020\u00152\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J#\u0010/\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0015H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u00152\u0006\u00104\u001a\u000203H\u0014¢\u0006\u0004\b5\u00106J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020:0=2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020:0@H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u00152\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010ER\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010I¨\u0006L"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/t0;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x;", "Lcom/disney/wdpro/facilityui/maps/provider/a;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x0;", "Lcom/disney/wdpro/facilityui/maps/pins/google/GoogleFinderClusterItem;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lqo/a;", "tileProvider", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/facilityui/maps/r;Lqo/a;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/analytics/k;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "follow", "", "followUser", "(Z)V", "Lcom/google/common/collect/w0;", "Lcom/disney/wdpro/commons/utils/p;", "Lro/x;", "facilities", "setFacilities", "(Lcom/google/common/collect/w0;)V", "Lpo/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnFacilitySelectedListener", "(Lpo/e;)V", "", "mapLayoutResourceId", "()I", "detailMapResourceId", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "reloadWaitTimes", "(Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;)V", "clusterItem", "Lcom/google/android/gms/maps/model/Marker;", "marker", "u0", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GoogleFinderClusterItem;Lcom/google/android/gms/maps/model/Marker;)V", "showFacilityPin", "()V", "Lcom/google/android/gms/location/LocationResult;", "location", "c0", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/maps/GoogleMap;", oo.c.GOOGLE_MAPS_DISABLED_LOB_ID, "Ldc0/c;", "Ldc0/b;", "F", "(Lcom/google/android/gms/maps/GoogleMap;)Ldc0/c;", "Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "G", "(Lcom/google/android/gms/maps/GoogleMap;)Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "Lcom/google/maps/android/clustering/algo/b;", "K", "()Lcom/google/maps/android/clustering/algo/b;", "b0", "(Lcom/google/android/gms/maps/model/Marker;)V", "Lcom/disney/wdpro/facilityui/business/v;", "Lcom/disney/wdpro/facilityui/maps/pins/google/c;", "finderClusterManager", "Lcom/disney/wdpro/facilityui/maps/pins/google/c;", "Z", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class t0 extends x implements com.disney.wdpro.facilityui.maps.provider.a, x0<GoogleFinderClusterItem> {
    public static final float CLUSTER_ZOOM_INCREMENT = 2.0f;
    public static final int LOCATION_UPDATE_INTERVAL = 5000;

    @NotNull
    private final com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @Nullable
    private com.disney.wdpro.facilityui.maps.pins.google.c finderClusterManager;
    private boolean followUser;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public t0(@NotNull com.disney.wdpro.facilityui.maps.r rVar, @Nullable qo.a aVar, @NotNull com.disney.wdpro.facilityui.business.v vVar, @Nullable com.disney.wdpro.analytics.k kVar, @Nullable Context context, @Nullable LiveConfigurations liveConfigurations) {
        super(rVar, aVar, kVar, context, liveConfigurations);
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNull(aVar);
        Intrinsics.checkNotNull(kVar);
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNull(liveConfigurations);
        this.facilityStatusRule = vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t0(GoogleMap googleMap, t0 t0Var, dc0.a aVar) {
        float maxZoom = googleMap.getCameraPosition().zoom + 2.0f;
        if (maxZoom > t0Var.mapConfiguration.getMaxZoom()) {
            maxZoom = t0Var.mapConfiguration.getMaxZoom();
        }
        t0Var.analyticsHelper.e("ExpandPinCluster", new Map.Entry[]{ao.f.INSTANCE.a(), q1.m("zoom.level", String.valueOf(maxZoom)), q1.m("view.type", AnalyticsConstants.FINDER_VIEW_TYPE_MAP), q1.m("entity.type", ((GoogleFinderClusterItem) aVar.getItems().iterator().next()).getFacility().v1().name())});
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(aVar.getPosition(), maxZoom));
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = t0Var.finderClusterManager;
        Intrinsics.checkNotNull(cVar);
        cVar.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(t0 t0Var, com.disney.wdpro.facilityui.event.g gVar, com.disney.wdpro.facilityui.event.i iVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = t0Var.finderClusterManager;
        if (cVar != null) {
            Intrinsics.checkNotNull(cVar);
            ec0.a aVarJ = cVar.j();
            Intrinsics.checkNotNull(aVarJ, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.pins.google.FinderClusterRenderer");
            ((com.disney.wdpro.facilityui.maps.pins.google.d) aVarJ).h0(false);
            com.disney.wdpro.facilityui.maps.pins.google.c cVar2 = t0Var.finderClusterManager;
            Intrinsics.checkNotNull(cVar2);
            cVar2.x(gVar);
            com.disney.wdpro.facilityui.maps.pins.google.c cVar3 = t0Var.finderClusterManager;
            Intrinsics.checkNotNull(cVar3);
            cVar3.y(iVar);
            com.disney.wdpro.facilityui.maps.pins.google.c cVar4 = t0Var.finderClusterManager;
            Intrinsics.checkNotNull(cVar4);
            cVar4.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(com.google.common.collect.w0 w0Var, t0 t0Var, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.google.common.collect.w0.a aVarE = com.google.common.collect.w0.E();
        if (w0Var != null) {
            d3 d3VarJ = w0Var.v().j();
            Intrinsics.checkNotNullExpressionValue(d3VarJ, "iterator(...)");
            while (d3VarJ.hasNext()) {
                Map.Entry entry = (Map.Entry) d3VarJ.next();
                Intrinsics.checkNotNull(entry);
                com.disney.wdpro.commons.utils.p pVar = (com.disney.wdpro.commons.utils.p) entry.getKey();
                ro.x xVar = (ro.x) entry.getValue();
                if (pVar.hasCoordinates()) {
                    aVarE.f(new LatLng(pVar.getLatitude(), pVar.getLongitude()), xVar);
                }
            }
        }
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = t0Var.finderClusterManager;
        Intrinsics.checkNotNull(cVar);
        cVar.v(aVarE.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x0(t0 t0Var, po.e eVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = t0Var.finderClusterManager;
        Intrinsics.checkNotNull(cVar);
        cVar.w(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(t0 t0Var, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = t0Var.finderClusterManager;
        Intrinsics.checkNotNull(cVar);
        ec0.a aVarJ = cVar.j();
        Intrinsics.checkNotNull(aVarJ, "null cannot be cast to non-null type com.disney.wdpro.facilityui.maps.pins.google.FinderClusterRenderer");
        ((com.disney.wdpro.facilityui.maps.pins.google.d) aVarJ).h0(true);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public dc0.c<dc0.b> F(@NotNull final GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, oo.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = new com.disney.wdpro.facilityui.maps.pins.google.c(this.analyticsHelper, this.context, googleMap, this.mapConfiguration);
        this.finderClusterManager = cVar;
        cVar.m(new dc0.c.b() { // from class: com.disney.wdpro.facilityui.maps.provider.google.s0
            public final boolean a(dc0.a aVar) {
                return t0.t0(googleMap, this, aVar);
            }
        });
        com.disney.wdpro.facilityui.maps.pins.google.c cVar2 = this.finderClusterManager;
        Intrinsics.checkNotNull(cVar2, "null cannot be cast to non-null type com.google.maps.android.clustering.ClusterManager<com.google.maps.android.clustering.ClusterItem>");
        return cVar2;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public a<dc0.b> G(@NotNull GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, oo.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        com.disney.wdpro.facilityui.maps.pins.google.d dVar = new com.disney.wdpro.facilityui.maps.pins.google.d(this.context, googleMap, this.finderClusterManager, this.facilityStatusRule);
        dVar.b(this);
        return dVar;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public com.google.maps.android.clustering.algo.b<dc0.b> K() {
        return new com.disney.wdpro.facilityui.maps.pins.google.a(this.mapConfiguration);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    public void b0(@NotNull Marker marker) {
        com.disney.wdpro.facilityui.maps.pins.google.c cVar;
        Intrinsics.checkNotNullParameter(marker, "marker");
        a<dc0.b> aVarP = P();
        dc0.b bVarK = aVarP != null ? aVarP.k(marker) : null;
        com.disney.wdpro.facilityui.maps.pins.google.c cVar2 = this.finderClusterManager;
        if (bVarK != (cVar2 != null ? cVar2.r() : null) || (cVar = this.finderClusterManager) == null) {
            return;
        }
        cVar.u();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    protected void c0(@NotNull LocationResult location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (this.followUser && com.disney.wdpro.commons.utils.t.c(this.mapConfiguration.getDestinationPropertyBounds(), location.getLastLocation())) {
            centerOnUserLocation();
        }
        Location lastLocation = location.getLastLocation();
        if (getLocationListener() == null || lastLocation == null) {
            return;
        }
        x.b bVarM = getLocationListener();
        Intrinsics.checkNotNull(bVarM);
        bVarM.onLocationChanged(lastLocation);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public int detailMapResourceId() {
        return l2.google_detail_map;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a
    public void followUser(boolean follow) {
        this.followUser = follow;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public int mapLayoutResourceId() {
        return l2.fragment_map;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a
    public void reloadWaitTimes(@Nullable final com.disney.wdpro.facilityui.event.i waitTimesEvent, @Nullable final com.disney.wdpro.facilityui.event.g schedulesEvent) {
        if (waitTimesEvent == null || schedulesEvent == null) {
            return;
        }
        MapView mapViewQ = getMapView();
        Intrinsics.checkNotNull(mapViewQ);
        mapViewQ.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.p0
            public final void onMapReady(GoogleMap googleMap) {
                t0.v0(this.a, schedulesEvent, waitTimesEvent, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a
    public void setFacilities(@NotNull final com.google.common.collect.w0<com.disney.wdpro.commons.utils.p, ro.x> facilities) {
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        MapView mapViewQ = getMapView();
        Intrinsics.checkNotNull(mapViewQ);
        mapViewQ.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.o0
            public final void onMapReady(GoogleMap googleMap) {
                t0.w0(facilities, this, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a
    public void setOnFacilitySelectedListener(@NotNull final po.e listener) {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        MapView mapViewQ = getMapView();
        Intrinsics.checkNotNull(mapViewQ);
        mapViewQ.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.r0
            public final void onMapReady(GoogleMap googleMap) {
                t0.x0(this.a, listener, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.a
    public void showFacilityPin() {
        MapView mapViewQ = getMapView();
        Intrinsics.checkNotNull(mapViewQ);
        mapViewQ.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.q0
            public final void onMapReady(GoogleMap googleMap) {
                t0.y0(this.a, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x0
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void b(@Nullable GoogleFinderClusterItem clusterItem, @Nullable Marker marker) {
        com.disney.wdpro.facilityui.maps.pins.google.c cVar = this.finderClusterManager;
        Intrinsics.checkNotNull(cVar);
        if (cVar.r() != null) {
            MapView mapViewQ = getMapView();
            Intrinsics.checkNotNull(mapViewQ);
            if (mapViewQ.isShown()) {
                ro.x facility = clusterItem != null ? clusterItem.getFacility() : null;
                com.disney.wdpro.facilityui.maps.pins.google.c cVar2 = this.finderClusterManager;
                Intrinsics.checkNotNull(cVar2);
                if (facility == cVar2.r().getFacility() && marker != null && marker.isInfoWindowShown()) {
                    marker.showInfoWindow();
                }
            }
        }
    }
}
