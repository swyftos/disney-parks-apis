package xt;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.e0;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.TextureMapView;
import com.baidu.mapapi.model.LatLng;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.r;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"¨\u0006#"}, d2 = {"Lxt/l;", "Lxt/j;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "Lzt/a;", "tileProvider", "Lqm/j;", "analyticsHelper", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lut/a;", "clusterRendererHelper", "<init>", "(Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/facilityui/maps/r;Lzt/a;Lqm/j;Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lut/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "view", "Landroidx/lifecycle/e0;", "lifecycleOwner", "", "onCreate", "(Landroid/os/Bundle;Landroid/view/View;Landroidx/lifecycle/e0;)V", "onResume", "()V", "", "hidden", "onHiddenChanged", "(Z)V", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/facilityui/maps/r;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends j {
    private final com.disney.wdpro.commons.monitor.l locationMonitor;
    private final r mapConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public l(com.disney.wdpro.commons.monitor.l lVar, r rVar, zt.a aVar, qm.j jVar, Context context, LiveConfigurations liveConfigurations, ut.a aVar2) {
        super(rVar, aVar, jVar, context, liveConfigurations, aVar2);
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(aVar, "tileProvider");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(aVar2, "clusterRendererHelper");
        this.locationMonitor = lVar;
        this.mapConfiguration = rVar;
    }

    @Override // xt.j, wt.h
    public void onCreate(Bundle savedInstanceState, View view, e0 lifecycleOwner) {
        super.onCreate(savedInstanceState, view, lifecycleOwner);
        g(false);
        Location locationB = this.locationMonitor.b(false);
        MyLocationData myLocationDataBuild = new MyLocationData.Builder().latitude(locationB.getLatitude()).longitude(locationB.getLongitude()).speed(locationB.getSpeed()).accuracy(locationB.getAccuracy()).build();
        TextureMapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.baidu.mapapi.map.TextureMapView");
        mapView.getMap().setMyLocationData(myLocationDataBuild);
        LatLng latLng = new LatLng(locationB.getLatitude(), locationB.getLongitude());
        TextureMapView mapView2 = getMapView();
        Intrinsics.checkNotNull(mapView2, "null cannot be cast to non-null type com.baidu.mapapi.map.TextureMapView");
        mapView2.getMap().setMapStatus(MapStatusUpdateFactory.newLatLngZoom(latLng, this.mapConfiguration.l()));
    }

    @Override // xt.j, wt.h
    public void onHiddenChanged(boolean hidden) {
        TextureMapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.baidu.mapapi.map.TextureMapView");
        mapView.getMap().setMyLocationEnabled(!hidden);
    }

    @Override // xt.j, wt.h
    public void onResume() {
        TextureMapView mapView = getMapView();
        Intrinsics.checkNotNull(mapView, "null cannot be cast to non-null type com.baidu.mapapi.map.TextureMapView");
        mapView.onResume();
    }
}
