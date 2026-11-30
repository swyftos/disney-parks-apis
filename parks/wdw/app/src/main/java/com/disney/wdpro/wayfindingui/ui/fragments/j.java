package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.facility.model.Facility;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class j extends com.disney.wdpro.wayfindingui.maps.a {
    private static final String SELECTED_ROUTE = "selectedRoute";
    private boolean cameraUpdated = false;

    @Inject
    protected com.disney.wdpro.facilityui.manager.m facilityTypeContainer;
    protected c listener;

    class a implements t90.c.a {
        a() {
        }

        @Override // t90.c.a
        public void onMapLoaded() {
            j.this.m0();
        }
    }

    class b implements com.disney.wdpro.facilityui.maps.provider.h.a {
        b() {
        }

        public void a(com.disney.wdpro.commons.utils.p pVar) {
            j.this.listener.p();
        }
    }

    public interface c extends com.disney.wdpro.wayfindingui.ui.activities.b {
        Facility l();

        void p();
    }

    public static j k0(com.disney.wdpro.wayfinding.model.d dVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selectedRoute", dVar);
        j jVar = new j();
        jVar.setArguments(bundle);
        return jVar;
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void l0(com.disney.wdpro.wayfinding.model.d dVar) {
        this.selectedRoute = dVar;
        c cVar = this.listener;
        if (cVar != null) {
            gp.w wVarD = this.facilityTypeContainer.d(cVar.l());
            int finderIcon = (wVarD == null || wVarD.getFinderIcon() == 0) ? r90.i.icon_location_pin : wVarD.getFinderIcon();
            if (this.listener.isOnProperty() && this.listener.N0()) {
                this.mapProvider.c(dVar, 0, finderIcon, true);
            } else {
                this.mapProvider.c(dVar, r90.i.icon_current_location, finderIcon, true);
            }
            if (this.cameraUpdated) {
                return;
            }
            m0();
        }
    }

    protected void m0() {
        com.disney.wdpro.wayfinding.googlemaps.model.b bVarD = this.selectedRoute.d();
        com.disney.wdpro.commons.utils.q qVar = new com.disney.wdpro.commons.utils.q(new com.disney.wdpro.commons.utils.p(bVarD.b().lat, bVarD.b().lng), new com.disney.wdpro.commons.utils.p(bVarD.a().lat, bVarD.a().lng));
        View view = getView();
        if (view == null || view.getHeight() <= 0) {
            return;
        }
        this.cameraUpdated = true;
        this.mapProvider.a(qVar, view.getHeight(), view.getWidth(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        this.listener = (c) context;
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) bundle.getSerializable("selectedRoute");
        } else {
            if (arguments == null || arguments.isEmpty()) {
                return;
            }
            this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) arguments.getSerializable("selectedRoute");
        }
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.disney.wdpro.wayfinding.model.d dVar = this.selectedRoute;
        if (dVar != null) {
            l0(dVar);
        }
        this.mapProvider.h(false);
        this.mapProvider.setMyLocationEnabled(false);
        this.mapProvider.n(false);
        this.mapProvider.e(null);
        this.mapProvider.f(new a());
        this.mapProvider.setOnMapClickListener(new b());
    }
}
