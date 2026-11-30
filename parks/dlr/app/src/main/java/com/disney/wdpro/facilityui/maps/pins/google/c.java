package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.common.collect.d3;
import com.google.common.collect.q1;
import com.google.common.collect.w0;
import java.util.List;
import java.util.Map;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class c extends dc0.c<GoogleFinderClusterItem> {
    private final GoogleMap googleMap;
    private final k mAnalyticsHelper;
    private w0<LatLng, x> mFacilities;
    private GoogleFinderClusterItem mLastSelectedItem;
    private po.e mOnFinderClusterItemSelectedListener;
    private final r mapConfiguration;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private i waitTimesEvent;

    public c(k kVar, Context context, GoogleMap googleMap, r rVar) {
        super(context, googleMap, new fc0.b(googleMap));
        this.mapConfiguration = rVar;
        this.googleMap = googleMap;
        this.mAnalyticsHelper = kVar;
        n(new dc0.c.e() { // from class: com.disney.wdpro.facilityui.maps.pins.google.b
            public final boolean a(dc0.b bVar) {
                return this.a.t((GoogleFinderClusterItem) bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean t(GoogleFinderClusterItem googleFinderClusterItem) {
        if (this.mOnFinderClusterItemSelectedListener != null) {
            if (googleFinderClusterItem.a()) {
                this.mAnalyticsHelper.e("ExpandPinStack", new Map.Entry[]{ao.f.a(), q1.m("entity.type", googleFinderClusterItem.getFacility().v1().name()), q1.m("view.type", AnalyticsConstants.FINDER_VIEW_TYPE_MAP)});
                u();
            } else {
                this.mAnalyticsHelper.e("ExpandPin", new Map.Entry[]{ao.f.a(), q1.m("entity.type", googleFinderClusterItem.getFacility().v1().name()), q1.m("page.detailname", googleFinderClusterItem.getFacility().getName()), q1.m("onesourceid", googleFinderClusterItem.getFacility().getId().split(";")[0]), q1.m("view.type", AnalyticsConstants.FINDER_VIEW_TYPE_MAP)});
                this.mLastSelectedItem = googleFinderClusterItem;
            }
            this.mOnFinderClusterItemSelectedListener.C(googleFinderClusterItem);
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

    public void v(w0<LatLng, x> w0Var) {
        if (w0Var == null || !w0Var.equals(this.mFacilities)) {
            this.mFacilities = w0Var;
            z();
        }
    }

    public void w(po.e eVar) {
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
            w0<LatLng, x> w0Var = this.mFacilities;
            if (w0Var == null) {
                return;
            }
            d3 d3VarJ = w0Var.z().j();
            while (d3VarJ.hasNext()) {
                GoogleFinderClusterItem googleFinderClusterItem = new GoogleFinderClusterItem((List<x>) this.mFacilities.I((LatLng) d3VarJ.next()));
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
