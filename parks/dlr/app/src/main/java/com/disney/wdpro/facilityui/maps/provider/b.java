package com.disney.wdpro.facilityui.maps.provider;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/b;", "Lcom/disney/wdpro/facilityui/maps/provider/h;", "", "zoom", "", "centerOnUserLocation", "(F)V", "", "detailMapResourceId", "()I", "Lpo/d;", "marker", "Landroid/view/View;", "infoWindow", "setMarkerWithInfoWindow", "(Lpo/d;Landroid/view/View;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$a;", "infoWindowAdapter", "setInfoWindowAdapter", "(Lcom/disney/wdpro/facilityui/maps/provider/a$a;)V", "Lcom/disney/wdpro/facilityui/maps/provider/a$b;", "onInfoWindowClickListener", "setOnInfoWindowClickListener", "(Lcom/disney/wdpro/facilityui/maps/provider/a$b;)V", "", "showLocateMe", "()Z", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b extends h {
    void centerOnUserLocation(float zoom);

    int detailMapResourceId();

    void setInfoWindowAdapter(@Nullable a.InterfaceC0017a infoWindowAdapter);

    void setMarkerWithInfoWindow(@Nullable po.d marker, @Nullable View infoWindow);

    default void setOnInfoWindowClickListener(@Nullable a.b onInfoWindowClickListener) {
    }

    default boolean showLocateMe() {
        return true;
    }
}
