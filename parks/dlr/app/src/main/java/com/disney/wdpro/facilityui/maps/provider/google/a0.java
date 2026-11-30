package com.disney.wdpro.facilityui.maps.provider.google;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/a0;", "Lcom/disney/wdpro/facilityui/maps/provider/google/t0;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lqo/a;", "tileProvider", "Lcom/disney/wdpro/facilityui/business/v;", "facilityStatusRule", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/maps/r;Lqo/a;Lcom/disney/wdpro/facilityui/business/v;Lcom/disney/wdpro/analytics/k;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "", "centerOnUserLocation", "()V", "", "zoom", "(F)V", "", "hidden", "onHiddenChanged", "(Z)V", "onResume", "Lcom/disney/wdpro/commons/monitor/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 extends t0 {

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a0(@NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull com.disney.wdpro.facilityui.maps.r rVar, @NotNull qo.a aVar, @NotNull com.disney.wdpro.facilityui.business.v vVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull Context context, @NotNull LiveConfigurations liveConfigurations) {
        super(rVar, aVar, vVar, kVar, context, liveConfigurations);
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "tileProvider");
        Intrinsics.checkNotNullParameter(vVar, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        this.locationMonitor = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(a0 a0Var, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, oo.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        Location locationC = a0Var.locationMonitor.c(false);
        googleMap.animateCamera(CameraUpdateFactory.newLatLng(new LatLng(locationC.getLatitude(), locationC.getLongitude())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(a0 a0Var, float f, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "<unused var>");
        Location locationC = a0Var.locationMonitor.c(false);
        a0Var.moveCamera(new com.disney.wdpro.commons.utils.p(locationC.getLatitude(), locationC.getLongitude()), f);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.h
    public void centerOnUserLocation() {
        MapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.google.android.gms.maps.MapView");
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.z
            public final void onMapReady(GoogleMap googleMap) {
                a0.B0(this.a, googleMap);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.h
    public void onHiddenChanged(boolean hidden) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.h
    public void onResume() {
        MapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.google.android.gms.maps.MapView");
        mapView.onResume();
        LocationResult locationResultCreate = LocationResult.create(CollectionsKt.listOf(this.locationMonitor.c(false)));
        Intrinsics.checkNotNullExpressionValue(locationResultCreate, "create(...)");
        x.d locationSource = getLocationSource();
        if (locationSource != null) {
            locationSource.onLocationResult(locationResultCreate);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.x, com.disney.wdpro.facilityui.maps.provider.b
    public void centerOnUserLocation(final float zoom) {
        MapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.google.android.gms.maps.MapView");
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: com.disney.wdpro.facilityui.maps.provider.google.y
            public final void onMapReady(GoogleMap googleMap) {
                a0.C0(this.a, zoom, googleMap);
            }
        });
    }
}
