package com.disney.wdpro.wayfindingui.ui.fragments;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class h extends j {
    private static final String CURRENT_LOCATION = "currentLocation";
    private static final String SELECTED_ROUTE = "selectedRoute";
    private com.disney.wdpro.wayfindingui.maps.provider.google.c.q currentMarker;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    protected com.disney.wdpro.commons.monitor.l locationMonitor;
    SensorEventListener mSensorListener = new b();
    private SensorManager sensorManager;

    class a implements com.disney.wdpro.facilityui.maps.provider.h.a {
        a() {
        }

        public void a(com.disney.wdpro.commons.utils.p pVar) {
            h.this.listener.p();
            if (h.this.currentMarker != null) {
                h.this.currentMarker.c();
            }
        }
    }

    class b implements SensorEventListener {
        b() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            float f = sensorEvent.values[0];
            if (h.this.currentMarker != null) {
                ((com.disney.wdpro.wayfindingui.maps.a) h.this).mapProvider.d(h.this.currentMarker, f);
            }
        }
    }

    public static h q0(com.disney.wdpro.wayfinding.model.d dVar) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selectedRoute", dVar);
        h hVar = new h();
        hVar.setArguments(bundle);
        return hVar;
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.j, com.disney.wdpro.wayfindingui.maps.a
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            com.disney.wdpro.wayfindingui.dataModels.a.b(requireActivity(), bundle.getSerializable(CURRENT_LOCATION), this.glueTextUtil);
            return;
        }
        com.disney.wdpro.wayfindingui.dataModels.a.a(requireActivity(), this.locationMonitor.c(true), this.glueTextUtil);
        if (getArguments() == null || getArguments().isEmpty()) {
            return;
        }
        this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) getArguments().getSerializable("selectedRoute");
    }

    @Subscribe
    public void onLocationUpdate(com.disney.wdpro.commons.monitor.m.d dVar) {
        com.disney.wdpro.wayfindingui.dataModels.a.a(requireActivity(), dVar.a(), this.glueTextUtil);
        if (com.disney.wdpro.wayfindingui.dataModels.a.e(requireActivity(), this.glueTextUtil) == null || !com.disney.wdpro.wayfindingui.dataModels.a.c().d()) {
            return;
        }
        com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar = this.currentMarker;
        if (qVar != null) {
            this.mapProvider.p(qVar, (com.disney.wdpro.commons.utils.p) com.disney.wdpro.wayfindingui.dataModels.a.c().c());
            return;
        }
        this.mapProvider.i((com.disney.wdpro.commons.utils.p) com.disney.wdpro.wayfindingui.dataModels.a.c().c(), r90.d.current_location_on);
        if (this.mapProvider.m().d()) {
            this.currentMarker = (com.disney.wdpro.wayfindingui.maps.provider.google.c.q) this.mapProvider.m().c();
        }
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onPause() {
        super.onPause();
        this.sensorManager.unregisterListener(this.mSensorListener);
    }

    @Override // com.disney.wdpro.wayfindingui.maps.a
    public void onResume() {
        super.onResume();
        SensorManager sensorManager = (SensorManager) requireActivity().getSystemService("sensor");
        this.sensorManager = sensorManager;
        sensorManager.registerListener(this.mSensorListener, sensorManager.getDefaultSensor(3), 3);
        com.disney.wdpro.wayfindingui.dataModels.a.a(requireActivity(), this.locationMonitor.c(true), this.glueTextUtil);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.j, com.disney.wdpro.wayfindingui.maps.a
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(CURRENT_LOCATION, com.disney.wdpro.wayfindingui.dataModels.a.e(requireActivity(), this.glueTextUtil));
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.j
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (com.disney.wdpro.wayfindingui.dataModels.a.c().d() && this.mapProvider.m().d()) {
            this.mapProvider.i((com.disney.wdpro.commons.utils.p) com.disney.wdpro.wayfindingui.dataModels.a.c().c(), r90.d.current_location_on);
            if (this.mapProvider.m().d()) {
                com.disney.wdpro.wayfindingui.maps.provider.google.c.q qVar = (com.disney.wdpro.wayfindingui.maps.provider.google.c.q) this.mapProvider.m().c();
                this.currentMarker = qVar;
                if (qVar != null) {
                    qVar.c();
                }
            }
        }
        this.mapProvider.h(false);
        this.mapProvider.setMyLocationEnabled(false);
        this.mapProvider.n(false);
        this.mapProvider.e(this.currentMarker);
        this.mapProvider.setOnMapClickListener(new a());
        com.disney.wdpro.wayfinding.model.d dVar = this.selectedRoute;
        if (dVar != null) {
            l0(dVar);
        }
    }
}
