package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import android.location.Location;
import android.view.View;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.maps.pins.google.GenericGoogleMapClusterItem;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.common.collect.i3;
import com.google.common.collect.z0;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import so.FinderMapListItem;
import so.MapPinModel;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B9\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u00152\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020\u00152\u0014\u0010!\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0 \u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0016¢\u0006\u0004\b/\u0010.J#\u00103\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010\u00042\b\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u00152\u0006\u00106\u001a\u000205H\u0014¢\u0006\u0004\b7\u00108J\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020<0?2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020<0BH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010K¨\u0006L"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/m0;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x;", "Lcom/disney/wdpro/facilityui/maps/provider/k;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x0;", "Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lfp/a;", "tileProvider", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lep/a;", "clusterRendererHelper", "<init>", "(Lcom/disney/wdpro/facilityui/maps/r;Lfp/a;Lcom/disney/wdpro/analytics/k;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lep/a;)V", "", "follow", "", "followUser", "(Z)V", "Lcom/google/common/collect/z0;", "Lcom/disney/wdpro/commons/utils/p;", "Lso/o;", "mapItems", "clearPinCacheBeforeUpdate", "k", "(Lcom/google/common/collect/z0;Z)V", "Lcom/disney/wdpro/facilityui/activities/l;", "Lep/c;", "listener", "b", "(Lcom/disney/wdpro/facilityui/activities/l;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lcom/disney/wdpro/facilityui/maps/provider/a$a;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$b;", "onInfoWindowClickListener", "setOnInfoWindowClickListener", "(Lcom/disney/wdpro/facilityui/maps/provider/a$b;)V", "", "mapLayoutResourceId", "()I", "detailMapResourceId", "clusterItem", "Lcom/google/android/gms/maps/model/Marker;", "marker", "J0", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;Lcom/google/android/gms/maps/model/Marker;)V", "Lcom/google/android/gms/location/LocationResult;", "location", "p0", "(Lcom/google/android/gms/location/LocationResult;)V", "Lcom/google/android/gms/maps/GoogleMap;", dp.c.GOOGLE_MAPS_DISABLED_LOB_ID, "Lld0/c;", "Lld0/b;", "S", "(Lcom/google/android/gms/maps/GoogleMap;)Lld0/c;", "Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "T", "(Lcom/google/android/gms/maps/GoogleMap;)Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "Lcom/google/maps/android/clustering/algo/b;", "X", "()Lcom/google/maps/android/clustering/algo/b;", "o0", "(Lcom/google/android/gms/maps/model/Marker;)V", "Lep/a;", "Lcom/disney/wdpro/facilityui/maps/pins/google/f;", "clusterManager", "Lcom/disney/wdpro/facilityui/maps/pins/google/f;", "Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericGoogleMapProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericGoogleMapProvider.kt\ncom/disney/wdpro/facilityui/maps/provider/google/GenericGoogleMapProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
public class m0 extends x implements com.disney.wdpro.facilityui.maps.provider.k, x0<GenericGoogleMapClusterItem> {

    @Nullable
    private com.disney.wdpro.facilityui.maps.pins.google.f clusterManager;

    @NotNull
    private final ep.a clusterRendererHelper;
    private boolean followUser;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/facilityui/maps/provider/google/m0$a", "Lcom/google/android/gms/maps/GoogleMap$InfoWindowAdapter;", "Lcom/google/android/gms/maps/model/Marker;", "marker", "Landroid/view/View;", "getInfoWindow", "(Lcom/google/android/gms/maps/model/Marker;)Landroid/view/View;", "getInfoContents", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements GoogleMap.InfoWindowAdapter {
        final /* synthetic */ com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a $infoWindowAdapter;

        a(com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a) {
            this.$infoWindowAdapter = interfaceC0022a;
        }

        public View getInfoContents(Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a = this.$infoWindowAdapter;
            if (interfaceC0022a != null) {
                return interfaceC0022a.m();
            }
            return null;
        }

        public View getInfoWindow(Marker marker) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a = this.$infoWindowAdapter;
            if (interfaceC0022a != null) {
                return interfaceC0022a.getInfoWindow(new x.c(marker));
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public m0(@NotNull com.disney.wdpro.facilityui.maps.r rVar, @NotNull fp.a aVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull Context context, @NotNull LiveConfigurations liveConfigurations, @NotNull ep.a aVar2) {
        super(rVar, aVar, kVar, context, liveConfigurations);
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "tileProvider");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(aVar2, "clusterRendererHelper");
        this.clusterRendererHelper = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I0(GoogleMap googleMap, m0 m0Var, ld0.a aVar) {
        float cluster_zoom_increment = googleMap.getCameraPosition().zoom + m0Var.getCLUSTER_ZOOM_INCREMENT();
        if (cluster_zoom_increment > m0Var.mapConfiguration.getMaxZoom()) {
            cluster_zoom_increment = m0Var.mapConfiguration.getMaxZoom();
        }
        GenericGoogleMapClusterItem genericGoogleMapClusterItem = (GenericGoogleMapClusterItem) aVar.getItems().iterator().next();
        MapPinModel item = genericGoogleMapClusterItem != null ? genericGoogleMapClusterItem.getItem() : null;
        if (!((item != null ? item.getMapPinItemBubble() : null) instanceof FinderMapListItem)) {
            return true;
        }
        Map<String, String> mapA = item.a();
        if (mapA != null) {
            mapA.put("view.type", "Map");
            mapA.put("zoom.level", String.valueOf(cluster_zoom_increment));
            m0Var.analyticsHelper.b("ExpandPinCluster", mapA);
        }
        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(aVar.getPosition(), cluster_zoom_increment));
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = m0Var.clusterManager;
        Intrinsics.checkNotNull(fVar);
        fVar.d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(final m0 m0Var, com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a interfaceC0022a, GoogleMap googleMap) {
        nd0.b.a aVarH;
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        a aVar = new a(interfaceC0022a);
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = m0Var.clusterManager;
        if (fVar != null && (aVarH = fVar.h()) != null) {
            aVarH.j(aVar);
        }
        googleMap.setOnInfoWindowCloseListener(new GoogleMap.OnInfoWindowCloseListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.k0
            public final void onInfoWindowClose(Marker marker) {
                m0.L0(this.a, marker);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(m0 m0Var, Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        m0Var.o0(marker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(z0 z0Var, boolean z, m0 m0Var, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        z0.a aVarD = z0.D();
        i3 i3VarJ = z0Var.u().j();
        Intrinsics.checkNotNullExpressionValue(i3VarJ, "iterator(...)");
        while (i3VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) i3VarJ.next();
            Intrinsics.checkNotNull(entry);
            com.disney.wdpro.commons.utils.p pVar = (com.disney.wdpro.commons.utils.p) entry.getKey();
            MapPinModel mapPinModel = (MapPinModel) entry.getValue();
            if (pVar.hasCoordinates()) {
                aVarD.f(new LatLng(pVar.getLatitude(), pVar.getLongitude()), mapPinModel);
            }
        }
        if (z) {
            com.disney.wdpro.facilityui.maps.pins.google.f fVar = m0Var.clusterManager;
            com.disney.wdpro.facilityui.maps.pins.google.g gVar = (com.disney.wdpro.facilityui.maps.pins.google.g) (fVar != null ? fVar.j() : null);
            if (gVar != null) {
                gVar.i0();
            }
        }
        com.disney.wdpro.facilityui.maps.pins.google.f fVar2 = m0Var.clusterManager;
        Intrinsics.checkNotNull(fVar2);
        fVar2.y(aVarD.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(m0 m0Var, com.disney.wdpro.facilityui.activities.l lVar, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = m0Var.clusterManager;
        Intrinsics.checkNotNull(fVar);
        fVar.z(lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(m0 m0Var, final com.disney.wdpro.facilityui.maps.provider.a.b bVar, GoogleMap googleMap) {
        nd0.b.a aVarH;
        Intrinsics.checkNotNullParameter(googleMap, "it");
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = m0Var.clusterManager;
        if (fVar == null || (aVarH = fVar.h()) == null) {
            return;
        }
        aVarH.k(new GoogleMap.OnInfoWindowClickListener() { // from class: com.disney.wdpro.facilityui.maps.provider.google.j0
            public final void onInfoWindowClick(Marker marker) {
                m0.w0(bVar, marker);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(com.disney.wdpro.facilityui.maps.provider.a.b bVar, Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        if (bVar != null) {
            bVar.s(new x.c(marker));
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x0
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void g(@Nullable GenericGoogleMapClusterItem clusterItem, @Nullable Marker marker) {
        MapView mapView;
        Marker markerO;
        GenericGoogleMapClusterItem mLastSelectedItem;
        MapPinModel item;
        MapPinModel item2;
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = this.clusterManager;
        if ((fVar != null ? fVar.getMLastSelectedItem() : null) == null || (mapView = getMapView()) == null || !mapView.isShown()) {
            return;
        }
        String uniqueId = (clusterItem == null || (item2 = clusterItem.getItem()) == null) ? null : item2.getUniqueId();
        com.disney.wdpro.facilityui.maps.pins.google.f fVar2 = this.clusterManager;
        if (Intrinsics.areEqual(uniqueId, (fVar2 == null || (mLastSelectedItem = fVar2.getMLastSelectedItem()) == null || (item = mLastSelectedItem.getItem()) == null) ? null : item.getUniqueId())) {
            com.disney.wdpro.facilityui.maps.pins.google.f fVar3 = this.clusterManager;
            md0.a aVarJ = fVar3 != null ? fVar3.j() : null;
            md0.h hVar = aVarJ instanceof md0.h ? (md0.h) aVarJ : null;
            if (hVar != null && (markerO = hVar.O(clusterItem)) != null) {
                marker = markerO;
            }
            if (marker != null) {
                marker.hideInfoWindow();
                marker.showInfoWindow();
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public ld0.c<ld0.b> S(@NotNull final GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        com.disney.wdpro.facilityui.maps.pins.google.f fVar = new com.disney.wdpro.facilityui.maps.pins.google.f(this.analyticsHelper, this.context, googleMap, this.mapConfiguration);
        this.clusterManager = fVar;
        fVar.m(new ld0.c.b() { // from class: com.disney.wdpro.facilityui.maps.provider.google.l0
            public final boolean a(ld0.a aVar) {
                return m0.I0(googleMap, this, aVar);
            }
        });
        com.disney.wdpro.facilityui.maps.pins.google.f fVar2 = this.clusterManager;
        Intrinsics.checkNotNull(fVar2, "null cannot be cast to non-null type com.google.maps.android.clustering.ClusterManager<com.google.maps.android.clustering.ClusterItem>");
        return fVar2;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public com.disney.wdpro.facilityui.maps.provider.google.a<ld0.b> T(@NotNull GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, dp.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        com.disney.wdpro.facilityui.maps.pins.google.g gVar = new com.disney.wdpro.facilityui.maps.pins.google.g(this.context, googleMap, this.clusterManager, this.clusterRendererHelper);
        gVar.c(this);
        return gVar;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    @NotNull
    public com.google.maps.android.clustering.algo.b<ld0.b> X() {
        return new com.disney.wdpro.facilityui.maps.pins.google.a(this.mapConfiguration);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.k
    public void b(@Nullable final com.disney.wdpro.facilityui.activities.l<ep.c<MapPinModel>> listener) {
        MapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView);
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.i0
            public final void onMapReady(GoogleMap googleMap) {
                m0.N0(this.a, listener, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public int detailMapResourceId() {
        return m2.google_recommender_detail_map;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.k
    public void followUser(boolean follow) {
        this.followUser = follow;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.k
    public void k(@NotNull final z0<com.disney.wdpro.commons.utils.p, MapPinModel> mapItems, final boolean clearPinCacheBeforeUpdate) {
        Intrinsics.checkNotNullParameter(mapItems, "mapItems");
        MapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView);
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.g0
            public final void onMapReady(GoogleMap googleMap) {
                m0.M0(mapItems, clearPinCacheBeforeUpdate, this, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public int mapLayoutResourceId() {
        return m2.fragment_map;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    public void o0(@NotNull Marker marker) {
        String uniqueId;
        com.disney.wdpro.facilityui.maps.pins.google.f fVar;
        GenericGoogleMapClusterItem mLastSelectedItem;
        MapPinModel item;
        ld0.b bVarJ;
        MapPinModel item2;
        Intrinsics.checkNotNullParameter(marker, "marker");
        com.disney.wdpro.facilityui.maps.pins.google.f fVar2 = this.clusterManager;
        String uniqueId2 = null;
        md0.a aVarJ = fVar2 != null ? fVar2.j() : null;
        com.disney.wdpro.facilityui.maps.provider.google.a aVar = aVarJ instanceof com.disney.wdpro.facilityui.maps.provider.google.a ? (com.disney.wdpro.facilityui.maps.provider.google.a) aVarJ : null;
        if (aVar == null || (bVarJ = aVar.j(marker)) == null) {
            uniqueId = null;
        } else {
            GenericGoogleMapClusterItem genericGoogleMapClusterItem = bVarJ instanceof GenericGoogleMapClusterItem ? (GenericGoogleMapClusterItem) bVarJ : null;
            if (genericGoogleMapClusterItem == null || (item2 = genericGoogleMapClusterItem.getItem()) == null) {
                uniqueId = null;
            } else {
                uniqueId = item2.getUniqueId();
            }
        }
        com.disney.wdpro.facilityui.maps.pins.google.f fVar3 = this.clusterManager;
        if (fVar3 != null && (mLastSelectedItem = fVar3.getMLastSelectedItem()) != null && (item = mLastSelectedItem.getItem()) != null) {
            uniqueId2 = item.getUniqueId();
        }
        if (uniqueId == null || !Intrinsics.areEqual(uniqueId, uniqueId2) || (fVar = this.clusterManager) == null) {
            return;
        }
        fVar.x();
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x
    protected void p0(@NotNull LocationResult location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (this.followUser && com.disney.wdpro.commons.utils.t.c(this.mapConfiguration.getDestinationPropertyBounds(), location.getLastLocation())) {
            centerOnUserLocation();
        }
        Location lastLocation = location.getLastLocation();
        if (getLocationListener() == null || lastLocation == null) {
            return;
        }
        x.b locationListener = getLocationListener();
        Intrinsics.checkNotNull(locationListener);
        locationListener.onLocationChanged(lastLocation);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.b
    public void setInfoWindowAdapter(@Nullable final com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a infoWindowAdapter) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.f0
                public final void onMapReady(GoogleMap googleMap) {
                    m0.K0(this.a, infoWindowAdapter, googleMap);
                }
            });
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.b
    public void setOnInfoWindowClickListener(@Nullable final com.disney.wdpro.facilityui.maps.provider.a.b onInfoWindowClickListener) {
        MapView mapView = getMapView();
        if (mapView != null) {
            mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.h0
                public final void onMapReady(GoogleMap googleMap) {
                    m0.O0(this.a, onInfoWindowClickListener, googleMap);
                }
            });
        }
    }
}
