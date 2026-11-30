package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.maps.r;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.common.collect.i3;
import com.google.common.collect.t1;
import com.google.common.collect.z0;
import gp.x;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class c extends ld0.c<GoogleFinderClusterItem> {
    private final GoogleMap googleMap;
    private final k mAnalyticsHelper;
    private z0<LatLng, x> mFacilities;
    private GoogleFinderClusterItem mLastSelectedItem;
    private ep.e mOnFinderClusterItemSelectedListener;
    private final r mapConfiguration;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private i waitTimesEvent;

    public c(k kVar, Context context, GoogleMap googleMap, r rVar) {
        super(context, googleMap, new nd0.b(googleMap));
        this.mapConfiguration = rVar;
        this.googleMap = googleMap;
        this.mAnalyticsHelper = kVar;
        n(new ld0.c.e() { // from class: com.disney.wdpro.facilityui.maps.pins.google.b
            public final boolean a(ld0.b bVar) {
                return this.a.t((GoogleFinderClusterItem) bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t(GoogleFinderClusterItem googleFinderClusterItem) {
        if (this.mOnFinderClusterItemSelectedListener != null) {
            if (googleFinderClusterItem.a()) {
                this.mAnalyticsHelper.e("ExpandPinStack", new Map.Entry[]{qo.f.a(), t1.m("entity.type", googleFinderClusterItem.getFacility().getBuildingFacilityType().name()), t1.m("view.type", "Map")});
                u();
            } else {
                this.mAnalyticsHelper.e("ExpandPin", new Map.Entry[]{qo.f.a(), t1.m("entity.type", googleFinderClusterItem.getFacility().getBuildingFacilityType().name()), t1.m(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, googleFinderClusterItem.getFacility().getName()), t1.m(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, googleFinderClusterItem.getFacility().getId().split(";")[0]), t1.m("view.type", "Map")});
                this.mLastSelectedItem = googleFinderClusterItem;
            }
            this.mOnFinderClusterItemSelectedListener.L(googleFinderClusterItem);
        }
        return false;
    }

    public void onCameraIdle() {
        super.onCameraIdle();
        CameraPosition cameraPosition = this.googleMap.getCameraPosition();
        if (cameraPosition.zoom > this.mapConfiguration.getMaxZoom()) {
            this.googleMap.moveCamera(CameraUpdateFactory.zoomTo(this.mapConfiguration.getMaxZoom()));
        } else if (cameraPosition.zoom < this.mapConfiguration.getMinZoom()) {
            this.googleMap.moveCamera(CameraUpdateFactory.zoomTo(this.mapConfiguration.getMinZoom()));
        }
        d();
    }

    public GoogleFinderClusterItem r() {
        return this.mLastSelectedItem;
    }

    public i s() {
        return this.waitTimesEvent;
    }

    public void u() {
        this.mLastSelectedItem = null;
    }

    public void v(z0<LatLng, x> z0Var) {
        if (z0Var == null || !z0Var.equals(this.mFacilities)) {
            this.mFacilities = z0Var;
            z();
        }
    }

    public void w(ep.e eVar) {
        this.mOnFinderClusterItemSelectedListener = eVar;
    }

    public void x(com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
    }

    public void y(i iVar) {
        this.waitTimesEvent = iVar;
    }

    public synchronized void z() {
        try {
            c();
            z0<LatLng, x> z0Var = this.mFacilities;
            if (z0Var == null) {
                return;
            }
            i3 i3VarJ = z0Var.y().j();
            while (i3VarJ.hasNext()) {
                GoogleFinderClusterItem googleFinderClusterItem = new GoogleFinderClusterItem((List<x>) this.mFacilities.H((LatLng) i3VarJ.next()));
                if (googleFinderClusterItem.getPosition() != null) {
                    b(googleFinderClusterItem);
                }
                GoogleFinderClusterItem googleFinderClusterItem2 = this.mLastSelectedItem;
                if (googleFinderClusterItem2 != null && googleFinderClusterItem2.getFacility() == googleFinderClusterItem.getFacility()) {
                    this.mLastSelectedItem = googleFinderClusterItem;
                }
            }
            d();
        } catch (Throwable th) {
            throw th;
        }
    }
}
