package wt;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bp.p;
import bp.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J/\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u00100J'\u0010-\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u00103J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0013J\u0019\u00108\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lwt/l;", "Lwt/b;", "<init>", "()V", "", "centerOnUserLocation", "Lut/d;", "marker", "Landroid/view/View;", "infoWindow", "setMarkerWithInfoWindow", "(Lut/d;Landroid/view/View;)V", "Lwt/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lwt/a$a;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onPause", "onResume", "onDestroy", "onStart", "onStop", "onLowMemory", "", "left", "top", "right", "bottom", "setPadding", "(IIII)V", "Lbp/q;", "bounds", "displayBounds", "(Lbp/q;)V", "Lbp/p;", "center", "", "zoom", "moveCamera", "(Lbp/p;F)V", "padding", "(Lbp/q;I)V", "width", "height", "(Lbp/q;II)V", "enabled", "setMyLocationEnabled", "Lwt/h$a;", "listener", "setOnMapClickListener", "(Lwt/h$a;)V", "Lwt/g;", "setLocationChangeListener", "(Lwt/g;)V", "Lwt/h$b;", "provider", "setZoomLevelProvider", "(Lwt/h$b;)V", "Landroid/view/ViewGroup;", "getMapView", "()Landroid/view/ViewGroup;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class l implements b {
    @Override // wt.h
    public void centerOnUserLocation() {
    }

    @Override // wt.h
    public void displayBounds(q bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }

    @Override // wt.h
    public ViewGroup getMapView() {
        return null;
    }

    @Override // wt.h
    public void moveCamera(p center, float zoom) {
        Intrinsics.checkNotNullParameter(center, "center");
    }

    @Override // wt.h
    public void onDestroy() {
    }

    @Override // wt.h
    public void onHiddenChanged(boolean hidden) {
    }

    @Override // wt.h
    public void onLowMemory() {
    }

    @Override // wt.h
    public void onPause() {
    }

    @Override // wt.h
    public void onResume() {
    }

    @Override // wt.h
    public void onSaveInstanceState(Bundle outState) {
    }

    @Override // wt.h
    public void onStart() {
    }

    @Override // wt.h
    public void onStop() {
    }

    @Override // wt.b
    public void setInfoWindowAdapter(a.InterfaceC0143a infoWindowAdapter) {
    }

    @Override // wt.h
    public void setLocationChangeListener(g listener) {
    }

    @Override // wt.b
    public void setMarkerWithInfoWindow(ut.d marker, View infoWindow) {
    }

    @Override // wt.h
    public void setMyLocationEnabled(boolean enabled) {
    }

    @Override // wt.b
    public /* bridge */ void setOnInfoWindowClickListener(a.b bVar) {
        super.setOnInfoWindowClickListener(bVar);
    }

    @Override // wt.h
    public void setOnMapClickListener(h.a listener) {
    }

    @Override // wt.h
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // wt.h
    public void setZoomLevelProvider(h.b provider) {
    }

    @Override // wt.h
    public void moveCamera(q bounds, int padding) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }

    @Override // wt.h
    public void moveCamera(q bounds, int width, int height) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }
}
