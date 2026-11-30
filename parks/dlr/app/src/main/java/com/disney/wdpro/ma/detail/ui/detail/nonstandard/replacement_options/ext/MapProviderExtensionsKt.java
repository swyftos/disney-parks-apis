package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.ext;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.provider.h;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.ext.MapProviderExtensionsKt;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ro.x;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/h;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "", "Lro/x;", "facilities", "Landroid/view/View;", "mapViewWrapper", "", "moveFacilitiesIntoView", "(Lcom/disney/wdpro/facilityui/maps/provider/h;Landroid/content/Context;Lcom/disney/wdpro/facilityui/maps/r;Ljava/util/Collection;Landroid/view/View;)V", "ma-detail-ui_release"}, k = 2, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MapProviderExtensionsKt {
    public static final void moveFacilitiesIntoView(@NotNull h hVar, @NotNull final Context context, @NotNull r rVar, @NotNull Collection<? extends x> collection, @NotNull final View view) {
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(collection, "facilities");
        Intrinsics.checkNotNullParameter(view, "mapViewWrapper");
        if (collection.isEmpty()) {
            return;
        }
        if (collection.size() == 1) {
            x next = collection.iterator().next();
            hVar.moveCamera(new p(next.getLatitude(), next.getLongitude()), rVar.getDefZoom());
            return;
        }
        final LatLngBounds.Builder builder = LatLngBounds.builder();
        Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
        for (x xVar : collection) {
            builder.include(new LatLng(xVar.getLatitude(), xVar.getLongitude()));
        }
        view.post(new Runnable() { // from class: cz.a
            @Override // java.lang.Runnable
            public final void run() {
                MapProviderExtensionsKt.moveFacilitiesIntoView$lambda$0(view, builder, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void moveFacilitiesIntoView$lambda$0(View view, final LatLngBounds.Builder builder, final Context context) {
        final MapView mapViewFindViewById = view.findViewById(R.id.map_view);
        mapViewFindViewById.getMapAsync(new OnMapReadyCallback() { // from class: cz.b
            public final void onMapReady(GoogleMap googleMap) {
                MapProviderExtensionsKt.moveFacilitiesIntoView$lambda$0$0(mapViewFindViewById, builder, context, googleMap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void moveFacilitiesIntoView$lambda$0$0(MapView mapView, LatLngBounds.Builder builder, Context context, GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        CameraUpdate cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), mapView.getMeasuredWidth(), mapView.getMeasuredHeight(), (int) context.getResources().getDimension(R.dimen.zero_dimen));
        Intrinsics.checkNotNullExpressionValue(cameraUpdateNewLatLngBounds, "newLatLngBounds(...)");
        int dimension = (int) context.getResources().getDimension(R.dimen.zero_dimen);
        googleMap.setPadding(dimension, (int) context.getResources().getDimension(R.dimen.ma_replacement_map_top_padding), dimension, dimension);
        googleMap.setMaxZoomPreference(20.0f);
        googleMap.animateCamera(cameraUpdateNewLatLngBounds);
    }
}
