package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import au.x;
import bp.p;
import bp.q;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.google.common.collect.k0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ut.e;
import ws.g;
import ws.i;
import wt.h;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJX\u0010\u0014\u001a\u00020\u00072F\u0010\r\u001aB\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u0011\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00130\u0013 \u0012* \u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u0011\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00100\u0010H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u0019\u001a\u00020\u00072\u000e\u0010\r\u001a\n \u0012*\u0004\u0018\u00010\u00160\u00162\u000e\u0010\u0018\u001a\n \u0012*\u0004\u0018\u00010\u00170\u0017H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u000bJ\u0018\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u001e\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u000bJ\u0010\u0010!\u001a\u00020 H\u0097\u0001¢\u0006\u0004\b!\u0010\"J$\u0010'\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010)H\u0096\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0096\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b1\u00102J@\u00106\u001a\u00020\u00072\u000e\u0010\r\u001a\n \u0012*\u0004\u0018\u000103032\u000e\u0010\u0018\u001a\n \u0012*\u0004\u0018\u00010%0%2\u000e\u00105\u001a\n \u0012*\u0004\u0018\u00010404H\u0096\u0001¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b8\u0010\u000fJ \u00109\u001a\u00020\u00072\u000e\u0010\r\u001a\n \u0012*\u0004\u0018\u00010303H\u0096\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b;\u0010\u000bJ\u0010\u0010<\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b<\u0010\u000bJ\u0010\u0010=\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b=\u0010\u000bJ\u0010\u0010>\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b>\u0010\u000bJ\u0010\u0010?\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b?\u0010\u000bJ\u0010\u0010@\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b@\u0010\u000bJ0\u0010B\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020 2\u0006\u00105\u001a\u00020 2\u0006\u0010A\u001a\u00020 H\u0096\u0001¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u00020\u00072\r\b\u0001\u0010\r\u001a\u00070D¢\u0006\u0002\bEH\u0096\u0001¢\u0006\u0004\bF\u0010GJ'\u0010H\u001a\u00020\u00072\r\b\u0001\u0010\r\u001a\u00070\u0011¢\u0006\u0002\bE2\u0006\u0010\u0018\u001a\u00020\u001cH\u0096\u0001¢\u0006\u0004\bH\u0010IJ'\u0010H\u001a\u00020\u00072\r\b\u0001\u0010\r\u001a\u00070D¢\u0006\u0002\bE2\u0006\u0010\u0018\u001a\u00020 H\u0096\u0001¢\u0006\u0004\bH\u0010JJ/\u0010H\u001a\u00020\u00072\r\b\u0001\u0010\r\u001a\u00070D¢\u0006\u0002\bE2\u0006\u0010\u0018\u001a\u00020 2\u0006\u00105\u001a\u00020 H\u0096\u0001¢\u0006\u0004\bH\u0010KJ\u0018\u0010L\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\bL\u0010\u000fJ \u0010N\u001a\u00020\u00072\u000e\u0010\r\u001a\n \u0012*\u0004\u0018\u00010M0MH\u0096\u0001¢\u0006\u0004\bN\u0010OJ!\u0010Q\u001a\u00020\u00072\u000f\b\u0001\u0010\r\u001a\t\u0018\u00010P¢\u0006\u0002\bEH\u0096\u0001¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u00020\u00072\u000f\b\u0001\u0010\r\u001a\t\u0018\u00010S¢\u0006\u0002\bEH\u0096\u0001¢\u0006\u0004\bT\u0010UJ\u0018\u0010W\u001a\n \u0012*\u0004\u0018\u00010V0VH\u0096\u0001¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020 H\u0097\u0001¢\u0006\u0004\bY\u0010\"R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010ZR\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006^"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MAMapProvider;", "Lwt/a;", "mapProvider", "<init>", "(Lwt/a;)V", "Lut/e;", "listener", "", "setOnFacilitySelectedListener", "(Lut/e;)V", "clearListeners", "()V", "", "p0", "followUser", "(Z)V", "Lcom/google/common/collect/k0;", "Lbp/p;", "kotlin.jvm.PlatformType", "Lau/x;", "setFacilities", "(Lcom/google/common/collect/k0;)V", "Lws/i;", "Lws/g;", "p1", "reloadWaitTimes", "(Lws/i;Lws/g;)V", "showFacilityPin", "", "zoom", "centerOnUserLocation", "(F)V", "", "detailMapResourceId", "()I", "Lut/d;", "marker", "Landroid/view/View;", "infoWindow", "setMarkerWithInfoWindow", "(Lut/d;Landroid/view/View;)V", "Lwt/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lwt/a$a;)V", "Lwt/a$b;", "onInfoWindowClickListener", "setOnInfoWindowClickListener", "(Lwt/a$b;)V", "showLocateMe", "()Z", "Landroid/os/Bundle;", "Landroidx/lifecycle/e0;", "p2", "onCreate", "(Landroid/os/Bundle;Landroid/view/View;Landroidx/lifecycle/e0;)V", "onHiddenChanged", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onPause", "onResume", "onDestroy", "onStart", "onStop", "onLowMemory", "p3", "setPadding", "(IIII)V", "Lbp/q;", "Lkotlin/jvm/internal/EnhancedNullability;", "displayBounds", "(Lbp/q;)V", "moveCamera", "(Lbp/p;F)V", "(Lbp/q;I)V", "(Lbp/q;II)V", "setMyLocationEnabled", "Lwt/h$a;", "setOnMapClickListener", "(Lwt/h$a;)V", "Lwt/g;", "setLocationChangeListener", "(Lwt/g;)V", "Lwt/h$b;", "setZoomLevelProvider", "(Lwt/h$b;)V", "Landroid/view/ViewGroup;", "getMapView", "()Landroid/view/ViewGroup;", "mapLayoutResourceId", "Lwt/a;", "", "facilitySelectedListeners", "Ljava/util/List;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADetailMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADetailMapFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MAMapProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1915#2,2:177\n*S KotlinDebug\n*F\n+ 1 MADetailMapFragment.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MAMapProvider\n*L\n38#1:177,2\n*E\n"})
public final class MAMapProvider implements wt.a {
    private final List<e> facilitySelectedListeners;
    private final wt.a mapProvider;

    public MAMapProvider(wt.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "mapProvider");
        this.mapProvider = aVar;
        this.facilitySelectedListeners = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnFacilitySelectedListener$lambda$0(MAMapProvider mAMapProvider, FinderClusterItem finderClusterItem) {
        Iterator<T> it = mAMapProvider.facilitySelectedListeners.iterator();
        while (it.hasNext()) {
            ((e) it.next()).X0(finderClusterItem);
        }
    }

    public void centerOnUserLocation() {
        this.mapProvider.centerOnUserLocation();
    }

    public final void clearListeners() {
        this.facilitySelectedListeners.clear();
    }

    public int detailMapResourceId() {
        return this.mapProvider.detailMapResourceId();
    }

    public void displayBounds(q p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.mapProvider.displayBounds(p0);
    }

    public void followUser(boolean p0) {
        this.mapProvider.followUser(p0);
    }

    public ViewGroup getMapView() {
        return this.mapProvider.getMapView();
    }

    public int mapLayoutResourceId() {
        return this.mapProvider.mapLayoutResourceId();
    }

    public void moveCamera(p p0, float p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.mapProvider.moveCamera(p0, p1);
    }

    public void onCreate(Bundle p0, View p1, e0 p2) {
        this.mapProvider.onCreate(p0, p1, p2);
    }

    public void onDestroy() {
        this.mapProvider.onDestroy();
    }

    public void onHiddenChanged(boolean p0) {
        this.mapProvider.onHiddenChanged(p0);
    }

    public void onLowMemory() {
        this.mapProvider.onLowMemory();
    }

    public void onPause() {
        this.mapProvider.onPause();
    }

    public void onResume() {
        this.mapProvider.onResume();
    }

    public void onSaveInstanceState(Bundle p0) {
        this.mapProvider.onSaveInstanceState(p0);
    }

    public void onStart() {
        this.mapProvider.onStart();
    }

    public void onStop() {
        this.mapProvider.onStop();
    }

    public void reloadWaitTimes(i p0, g p1) {
        this.mapProvider.reloadWaitTimes(p0, p1);
    }

    public void setFacilities(k0<p, x> p0) {
        this.mapProvider.setFacilities(p0);
    }

    public void setInfoWindowAdapter(wt.a.a infoWindowAdapter) {
        this.mapProvider.setInfoWindowAdapter(infoWindowAdapter);
    }

    public void setLocationChangeListener(wt.g p0) {
        this.mapProvider.setLocationChangeListener(p0);
    }

    public void setMarkerWithInfoWindow(ut.d marker, View infoWindow) {
        this.mapProvider.setMarkerWithInfoWindow(marker, infoWindow);
    }

    public void setMyLocationEnabled(boolean p0) {
        this.mapProvider.setMyLocationEnabled(p0);
    }

    public void setOnFacilitySelectedListener(e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.facilitySelectedListeners.add(listener);
        this.mapProvider.setOnFacilitySelectedListener(new e() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.d
            public final void X0(FinderClusterItem finderClusterItem) {
                MAMapProvider.setOnFacilitySelectedListener$lambda$0(this.a, finderClusterItem);
            }
        });
    }

    public void setOnInfoWindowClickListener(wt.a.b onInfoWindowClickListener) {
        this.mapProvider.setOnInfoWindowClickListener(onInfoWindowClickListener);
    }

    public void setOnMapClickListener(h.a p0) {
        this.mapProvider.setOnMapClickListener(p0);
    }

    public void setPadding(int p0, int p1, int p2, int p3) {
        this.mapProvider.setPadding(p0, p1, p2, p3);
    }

    public void setZoomLevelProvider(h.b p0) {
        this.mapProvider.setZoomLevelProvider(p0);
    }

    public void showFacilityPin() {
        this.mapProvider.showFacilityPin();
    }

    public boolean showLocateMe() {
        return this.mapProvider.showLocateMe();
    }

    public void centerOnUserLocation(float zoom) {
        this.mapProvider.centerOnUserLocation(zoom);
    }

    public void moveCamera(q p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.mapProvider.moveCamera(p0, p1);
    }

    public void moveCamera(q p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.mapProvider.moveCamera(p0, p1, p2);
    }
}
