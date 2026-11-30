package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.facility.model.Facility;
import com.squareup.otto.Subscribe;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class w extends com.disney.wdpro.wayfindingui.maps.a implements com.disney.wdpro.facilityui.maps.provider.g {
    private static final String TAG_ROUTING_LOCATION_LISTENER = "routing_location_listener";
    private com.disney.wdpro.commons.utils.p currentLocation;
    private com.disney.wdpro.wayfindingui.maps.provider.google.c.q currentMarker;
    private com.disney.wdpro.wayfinding.model.e currentStep;
    private boolean currentStepStartReached;
    private Facility destinationFacility;

    @Inject
    protected com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    protected com.disney.wdpro.commons.monitor.l locationMonitor;
    private SensorEventListener mSensorListener = new a();

    @Inject
    protected com.disney.wdpro.facilityui.maps.r mapConfigurationReference;
    private SensorManager sensorManager;

    class a implements SensorEventListener {
        a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float f = sensorEvent.values[0];
            if (w.this.currentMarker != null) {
                ((com.disney.wdpro.wayfindingui.maps.a) w.this).mapProvider.d(w.this.currentMarker, f);
            }
        }
    }

    public static w m0(com.disney.wdpro.wayfinding.model.d dVar, Facility facility) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selectedRoute", dVar);
        bundle.putSerializable("destination", facility);
        w wVar = new w();
        wVar.setArguments(bundle);
        return wVar;
    }

    private void r0() {
        if (this.currentStep != null) {
            s0();
        } else if (this.currentLocation != null) {
            this.mapProvider.centerOnUserLocation();
        } else {
            this.mapConfigurationReference.getDefZoom();
            j0(new com.disney.wdpro.commons.utils.p(this.mapConfigurationReference.getDefLat(), this.mapConfigurationReference.getDefLng()), (int) this.mapConfigurationReference.getDefZoom());
        }
    }

    private void s0() {
        com.disney.wdpro.commons.utils.p pVar = this.currentLocation;
        if (pVar == null) {
            pVar = new com.disney.wdpro.commons.utils.p(this.selectedRoute.h().m().lat, this.selectedRoute.h().m().lng);
        }
        com.disney.wdpro.commons.utils.p pVar2 = this.currentStepStartReached ? new com.disney.wdpro.commons.utils.p(this.currentStep.e().lat, this.currentStep.e().lng) : new com.disney.wdpro.commons.utils.p(this.currentStep.m().lat, this.currentStep.m().lng);
        com.disney.wdpro.commons.utils.q.a aVar = new com.disney.wdpro.commons.utils.q.a();
        aVar.b(pVar);
        aVar.b(pVar2);
        t90.c cVar = this.mapProvider;
        com.disney.wdpro.commons.utils.q qVarA = aVar.a();
        View view = getView();
        Objects.requireNonNull(view);
        cVar.a(qVarA, view.getHeight(), getView().getWidth(), false);
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Subscribe
    public void o0(u90.a.d dVar) {
        this.currentStep = this.selectedRoute.o().get(dVar.a());
        this.currentStepStartReached = dVar.b();
        r0();
    }

    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Location locationC = this.locationMonitor.c(true);
        if (locationC != null) {
            this.currentLocation = new com.disney.wdpro.commons.utils.p(locationC.getLatitude(), locationC.getLongitude());
        }
        if (getArguments() == null || getArguments().isEmpty()) {
            return;
        }
        this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) getArguments().getSerializable("selectedRoute");
        this.destinationFacility = getArguments().getSerializable("destination");
    }

    public void onLocationChange(Location location) {
        this.currentLocation = new com.disney.wdpro.commons.utils.p(location.getLatitude(), location.getLongitude());
        r0();
    }

    @Subscribe
    public void onLocationUpdate(com.disney.wdpro.commons.monitor.m.d dVar) {
        this.currentLocation = new com.disney.wdpro.commons.utils.p(dVar.a().getLatitude(), dVar.a().getLongitude());
        if (this.mapProvider.m().d()) {
            com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar = (com.disney.wdpro.wayfindingui.maps.provider.google.c.q) this.mapProvider.m().c();
            this.currentMarker = qVar;
            if (qVar == null) {
                this.mapProvider.i(this.currentLocation, r90.d.current_location_on);
                this.currentMarker = (com.disney.wdpro.wayfindingui.maps.provider.google.c.q) this.mapProvider.m().c();
            } else {
                this.mapProvider.p(qVar, this.currentLocation);
            }
        }
        r0();
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onPause() {
        super.onPause();
        this.locationMonitor.e(TAG_ROUTING_LOCATION_LISTENER);
        this.sensorManager.unregisterListener(this.mSensorListener);
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onResume() {
        super.onResume();
        this.locationMonitor.d(5000L, 2.0f, TAG_ROUTING_LOCATION_LISTENER, false);
        SensorManager sensorManager = (SensorManager) requireActivity().getSystemService("sensor");
        this.sensorManager = sensorManager;
        sensorManager.registerListener(this.mSensorListener, sensorManager.getDefaultSensor(3), 3);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.mapProvider.setLocationChangeListener(this);
        this.mapProvider.h(false);
        this.mapProvider.setMyLocationEnabled(false);
        this.mapProvider.n(false);
        this.mapProvider.i(this.currentLocation, r90.d.current_location_on);
        if (this.mapProvider.m().d()) {
            this.currentMarker = (com.disney.wdpro.wayfindingui.maps.provider.google.c.q) this.mapProvider.m().c();
        }
        this.mapProvider.e(this.currentMarker);
        com.disney.wdpro.wayfinding.model.d dVar = this.selectedRoute;
        if (dVar != null) {
            q0(dVar);
        } else {
            r0();
        }
    }

    public void p0(com.disney.wdpro.commons.utils.p pVar) {
        this.mapProvider.p(this.currentMarker, pVar);
        this.mapProvider.moveCamera(pVar, this.mapConfigurationReference.getDefZoom());
    }

    public void q0(com.disney.wdpro.wayfinding.model.d dVar) {
        this.selectedRoute = dVar;
        gp.w wVarD = this.facilityTypeContainer.d(this.destinationFacility);
        this.mapProvider.c(dVar, 0, (wVarD == null || wVarD.getFinderIcon() == 0) ? r90.i.icon_location_pin : wVarD.getFinderIcon(), false);
        this.currentStep = this.selectedRoute.h();
        r0();
    }
}
