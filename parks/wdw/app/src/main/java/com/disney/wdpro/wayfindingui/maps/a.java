package com.disney.wdpro.wayfindingui.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.wayfinding.model.d;
import com.disney.wdpro.wayfindingui.manager.b;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import r90.h;
import s90.o;
import t90.c;

/* JADX INFO: loaded from: classes30.dex */
public abstract class a extends f {
    protected r mapConfiguration;
    protected c mapProvider;
    protected d selectedRoute;
    protected b wayfindingConfig;

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.maps.a$a, reason: collision with other inner class name */
    private static class C0004a implements GoogleMap.InfoWindowAdapter {
        private Context context;

        public C0004a(Context context) {
            this.context = context;
        }

        @Override // com.google.android.gms.maps.GoogleMap.InfoWindowAdapter
        public View getInfoContents(Marker marker) {
            return null;
        }

        @Override // com.google.android.gms.maps.GoogleMap.InfoWindowAdapter
        public View getInfoWindow(Marker marker) {
            return ((Activity) this.context).getLayoutInflater().inflate(h.no_info_window, (ViewGroup) null);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void h0() {
        this.mapProvider.j();
    }

    protected void j0(p pVar, float f) {
        this.mapProvider.moveCamera(pVar, f);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mapConfiguration = requireActivity().getApplication().q().c();
        o oVarO = ((s90.p) requireActivity().getApplication()).o();
        this.wayfindingConfig = oVarO.a();
        this.mapProvider = oVarO.b();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.mapProvider.mapLayoutResourceId(), viewGroup, false);
        this.mapProvider.onCreate(bundle, viewInflate, this);
        if (this.wayfindingConfig.e()) {
            this.mapProvider.displayBounds(this.mapConfiguration.getDestinationPropertyBounds());
        }
        this.mapProvider.l(new C0004a(requireActivity()));
        this.mapProvider.o(this.wayfindingConfig.b());
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        this.mapProvider.onDestroy();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.mapProvider.onHiddenChanged(z);
    }

    public void onLowMemory() {
        super/*androidx.fragment.app.Fragment*/.onLowMemory();
        this.mapProvider.onLowMemory();
    }

    public void onPause() {
        super.onPause();
        this.mapProvider.onPause();
    }

    public void onResume() {
        super.onResume();
        this.mapProvider.onResume();
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.mapProvider.onSaveInstanceState(bundle);
        super.onSaveInstanceState(bundle);
    }
}
