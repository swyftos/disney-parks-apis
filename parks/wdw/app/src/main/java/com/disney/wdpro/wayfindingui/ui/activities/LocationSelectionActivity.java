package com.disney.wdpro.wayfindingui.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.wayfindingui.ui.fragments.d0;
import com.disney.wdpro.wayfindingui.ui.fragments.j;
import com.disney.wdpro.wayfindingui.ui.fragments.u;
import com.disney.wdpro.wayfindingui.ui.fragments.y;
import com.disney.wdpro.wayfindingui.utils.g;
import com.disney.wdpro.wayfindingui.utils.h;
import com.disney.wdpro.wayfindingui.utils.i;
import com.squareup.otto.Subscribe;
import gp.q;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes30.dex */
public class LocationSelectionActivity extends com.disney.wdpro.support.activities.d implements u.b, com.disney.wdpro.wayfindingui.ui.fragments.c.g, d0.a, y.e, j.c {
    public static final String DESTINATION_FACILITY_KEY = "destination_facility";
    public static final String EXTRA_IS_FOUNDATION_SCREEN = "isFoundationScreen";
    public static final String FACILITY_FILTER_KEY = "facility_filter";
    private static final String LOCATION_SELECTION_FRAGMENT_KEY = "locationSelectionFragment";
    private static final int LOCATION_UPDATE_INTERVAL = 5000;
    private static final String ORIGIN_FACILITY_KEY = "origin_facility";
    private static final String TAG_LOCATION_LISTENER = "location_selection_listener";
    private Facility destinationFacility;
    private String destinationId;
    q facilityFilter;

    @Inject
    l glueTextUtil;

    @Inject
    com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    r mapConfiguration;

    @Inject
    com.disney.wdpro.facilityui.maps.provider.j mapStatus;
    com.disney.wdpro.wayfindingui.ui.fragments.a mapUnavailableFragment;
    private Facility originFacility;
    com.disney.wdpro.wayfindingui.ui.fragments.c selectionFragment;
    private f wayfindingActivityDelegate;

    private void g1() {
        List listF0 = getSupportFragmentManager().F0();
        Fragment fragment = (Fragment) listF0.get(listF0.size() - 1);
        boolean z = this.mapStatus.a() && (fragment instanceof com.disney.wdpro.wayfindingui.ui.fragments.a);
        boolean z2 = !this.mapStatus.a() && (fragment instanceof com.disney.wdpro.wayfindingui.ui.fragments.c);
        if (z || z2) {
            h1(null);
            i1(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h1(Bundle bundle) {
        if (this.mapStatus.a()) {
            if (bundle == null) {
                if (getIntent().getExtras() == null || getIntent().getExtras().isEmpty()) {
                    return;
                }
                this.destinationId = getIntent().getExtras().getString("destination_facility");
                this.facilityFilter = getIntent().getExtras().getSerializable("facility_filter");
                return;
            }
            this.originFacility = bundle.getSerializable(ORIGIN_FACILITY_KEY);
            Facility serializable = bundle.getSerializable("destination_facility");
            this.destinationFacility = serializable;
            if (serializable != null) {
                this.destinationId = serializable.getId();
            }
        }
    }

    private void i1(Bundle bundle) {
        if (!this.mapStatus.a()) {
            com.disney.wdpro.wayfindingui.ui.fragments.a aVarL0 = com.disney.wdpro.wayfindingui.ui.fragments.a.l0();
            this.mapUnavailableFragment = aVarL0;
            ((com.disney.wdpro.commons.d) this).navigator.v(aVarL0).m().o(r90.f.fragment_container).navigate();
            return;
        }
        if (bundle != null) {
            this.selectionFragment = getSupportFragmentManager().B0(bundle, LOCATION_SELECTION_FRAGMENT_KEY);
        }
        if (this.selectionFragment == null || bundle == null) {
            String str = this.destinationId;
            if (str == null || str.isEmpty()) {
                this.selectionFragment = new com.disney.wdpro.wayfindingui.ui.fragments.c();
            } else {
                this.selectionFragment = com.disney.wdpro.wayfindingui.ui.fragments.c.u0(this.destinationId, this.facilityFilter);
            }
            ((com.disney.wdpro.commons.d) this).navigator.v(this.selectionFragment).m().o(r90.f.fragment_container).navigate();
        }
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void A(boolean z) {
        this.selectionFragment.E0(z);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void I0(String str) {
        com.disney.wdpro.wayfindingui.ui.fragments.c cVar = this.selectionFragment;
        Facility facility = this.originFacility;
        if (facility == null) {
            facility = this.destinationFacility;
        }
        cVar.B0(str, facility);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void J() {
        this.selectionFragment.t0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.activities.b
    public boolean N0() {
        return g.a(this, this.originFacility, this.glueTextUtil);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void U(boolean z) {
        this.selectionFragment.D0(z);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void V() {
        this.selectionFragment.q0();
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void Z(boolean z, int i) {
        this.selectionFragment.P0(z, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.fragments.u.b
    public void c0(com.disney.wdpro.wayfinding.model.d dVar) {
        if (!i.a(this) || !isOnProperty()) {
            Toast.makeText((Context) this, (CharSequence) this.glueTextUtil.c(getResources().getString(r90.i.cb_cant_navigate_outside_property)), 1).show();
            return;
        }
        Serializable serializableE0 = e0();
        Serializable serializableL = l();
        com.disney.wdpro.wayfindingui.utils.a.i(((com.disney.wdpro.commons.d) this).analyticsHelper, dVar, serializableE0, serializableL, "StartWalking");
        Intent intent = new Intent((Context) this, (Class<?>) NavigationActivity.class);
        intent.putExtra("origin", serializableE0);
        intent.putExtra("destination", serializableL);
        intent.putExtra("selectedRoute", dVar);
        ((com.disney.wdpro.commons.d) this).navigator.o(this.wayfindingActivityDelegate.b(intent).v(1).m());
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void d0() {
        this.selectionFragment.F0();
    }

    @Override // com.disney.wdpro.wayfindingui.ui.activities.a
    public Facility e0() {
        return this.originFacility;
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void f0() {
        this.selectionFragment.r0();
    }

    @Subscribe
    public void f1(m.b bVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.activities.b
    public boolean isOnProperty() {
        return this.locationMonitor.a(this.mapConfiguration.getDestinationPropertyBounds()) && i.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.activities.b
    public Location k() {
        Location locationC = this.locationMonitor.c(true);
        com.disney.wdpro.wayfindingui.dataModels.a.a(this, locationC, this.glueTextUtil);
        return locationC;
    }

    @Override // com.disney.wdpro.wayfindingui.ui.activities.a, com.disney.wdpro.wayfindingui.ui.fragments.j.c
    public Facility l() {
        return this.destinationFacility;
    }

    @Override // com.disney.wdpro.wayfindingui.ui.activities.a
    public void o(Facility facility) {
        this.destinationFacility = facility;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        if (2 == i2) {
            this.selectionFragment.z0();
        } else if (1 == i2) {
            this.wayfindingActivityDelegate.a();
        }
    }

    public void onBackPressed() {
        com.disney.wdpro.wayfindingui.ui.fragments.c cVar = this.selectionFragment;
        if (cVar != null) {
            cVar.P0(false, 0);
        }
        super/*androidx.activity.s*/.onBackPressed();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        h1(bundle);
        i1(bundle);
        this.wayfindingActivityDelegate = new f(this);
    }

    protected void onPause() {
        this.locationMonitor.e(TAG_LOCATION_LISTENER);
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    protected void onResume() {
        g1();
        this.locationMonitor.d(5000L, 2.0f, TAG_LOCATION_LISTENER, false);
        super/*com.disney.wdpro.commons.d*/.onResume();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        if (this.mapStatus.a()) {
            bundle.putSerializable(ORIGIN_FACILITY_KEY, this.originFacility);
            bundle.putSerializable("destination_facility", this.destinationFacility);
            getSupportFragmentManager().t1(bundle, LOCATION_SELECTION_FRAGMENT_KEY, this.selectionFragment);
        }
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.fragments.j.c
    public void p() {
        h.b(this, false);
        this.selectionFragment.s0();
        this.selectionFragment.p0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.activities.b
    public boolean p0() {
        return g.a(this, this.originFacility, this.glueTextUtil) || g.a(this, this.destinationFacility, this.glueTextUtil);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.d0.a
    public void r(Facility facility) {
        this.selectionFragment.w0(facility);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void r0() {
        this.selectionFragment.Q0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.fragments.u.b
    public void s(com.disney.wdpro.wayfinding.model.d dVar) {
        com.disney.wdpro.wayfindingui.utils.a.i(((com.disney.wdpro.commons.d) this).analyticsHelper, dVar, this.originFacility, this.destinationFacility, "SeeTransitDirections");
        Intent intent = new Intent((Context) this, (Class<?>) SecondLevelStepListActivity.class);
        intent.putExtra("origin", (Serializable) this.originFacility);
        intent.putExtra("destination", (Serializable) this.destinationFacility);
        intent.putExtra("selectedRoute", dVar);
        ((com.disney.wdpro.commons.d) this).navigator.o(this.wayfindingActivityDelegate.b(intent).v(1).m());
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.d0.a
    public void t(boolean z) {
        this.selectionFragment.o0(z);
    }

    @Override // com.disney.wdpro.wayfindingui.ui.fragments.y.e
    public void u() {
        this.selectionFragment.G0();
    }

    @Override // com.disney.wdpro.wayfindingui.ui.activities.a
    public void x0(Facility facility) {
        this.originFacility = facility;
    }
}
