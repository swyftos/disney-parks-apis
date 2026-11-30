package com.disney.wdpro.facilityui.maps.provider;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J#\u0010\n\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J/\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u00100J'\u0010-\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u00103J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b5\u0010\u0013J\u0019\u00108\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u00020\u00042\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/l;", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "<init>", "()V", "", "centerOnUserLocation", "Lpo/d;", "marker", "Landroid/view/View;", "infoWindow", "setMarkerWithInfoWindow", "(Lpo/d;Landroid/view/View;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lcom/disney/wdpro/facilityui/maps/provider/a$a;)V", "", "hidden", "onHiddenChanged", "(Z)V", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onPause", "onResume", "onDestroy", "onStart", "onStop", "onLowMemory", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "setPadding", "(IIII)V", "Lcom/disney/wdpro/commons/utils/q;", "bounds", "displayBounds", "(Lcom/disney/wdpro/commons/utils/q;)V", "Lcom/disney/wdpro/commons/utils/p;", TtmlNode.CENTER, "", "zoom", "moveCamera", "(Lcom/disney/wdpro/commons/utils/p;F)V", "padding", "(Lcom/disney/wdpro/commons/utils/q;I)V", "width", "height", "(Lcom/disney/wdpro/commons/utils/q;II)V", "enabled", "setMyLocationEnabled", "Lcom/disney/wdpro/facilityui/maps/provider/h$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnMapClickListener", "(Lcom/disney/wdpro/facilityui/maps/provider/h$a;)V", "Lcom/disney/wdpro/facilityui/maps/provider/g;", "setLocationChangeListener", "(Lcom/disney/wdpro/facilityui/maps/provider/g;)V", "Lcom/disney/wdpro/facilityui/maps/provider/h$b;", "provider", "setZoomLevelProvider", "(Lcom/disney/wdpro/facilityui/maps/provider/h$b;)V", "Landroid/view/ViewGroup;", "getMapView", "()Landroid/view/ViewGroup;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class l implements b {
    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void centerOnUserLocation() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void displayBounds(@NotNull q bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    @Nullable
    public ViewGroup getMapView() {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull p center, float zoom) {
        Intrinsics.checkNotNullParameter(center, TtmlNode.CENTER);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onDestroy() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onHiddenChanged(boolean hidden) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onLowMemory() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onPause() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onResume() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onSaveInstanceState(@Nullable Bundle outState) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onStart() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onStop() {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public void setInfoWindowAdapter(@Nullable a.InterfaceC0017a infoWindowAdapter) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setLocationChangeListener(@Nullable g listener) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public void setMarkerWithInfoWindow(@Nullable po.d marker, @Nullable View infoWindow) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setMyLocationEnabled(boolean enabled) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public /* bridge */ void setOnInfoWindowClickListener(@Nullable a.b bVar) {
        super.setOnInfoWindowClickListener(bVar);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setOnMapClickListener(@Nullable h.a listener) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void setZoomLevelProvider(@Nullable h.b provider) {
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull q bounds, int padding) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void moveCamera(@NotNull q bounds, int width, int height) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
    }
}
