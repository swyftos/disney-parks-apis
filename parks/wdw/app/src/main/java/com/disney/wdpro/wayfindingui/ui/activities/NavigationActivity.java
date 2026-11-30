package com.disney.wdpro.wayfindingui.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.wayfindingui.ui.fragments.w;
import com.disney.wdpro.wayfindingui.utils.m;
import com.disney.wdpro.wayfindingui.utils.t;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.Objects;
import javax.inject.Inject;
import r90.h;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public class NavigationActivity extends com.disney.wdpro.support.activities.d implements com.disney.wdpro.wayfindingui.ui.fragments.f.a {
    public static final String DESTINATION = "destination";
    public static final String FOOTER_FRAGMENT_KEY = "footerFragment";
    public static final String MAP_FRAGMENT_KEY = "mapFragment";
    public static final String NAVIGATION_ROUTING_TAG = "navigationActivityTag";
    public static final String ORIGIN = "origin";
    public static final int REQUEST_STEP_LIST_CODE = 1;
    public static final int RESULT_DESTINATION_ARRIVED = 1;
    public static final int RESULT_NO_ROUTE_AVAILABLE = 2;
    public static final String SELECTED_ROUTE = "selectedRoute";
    private TextView arrivalDestinationFacility;
    private View arrivalLayout;
    private int currentStep;
    private Facility destination;
    private boolean destinationArrived;

    @Inject
    l glueTextUtil;

    @Inject
    r mapConfiguration;
    private View mapFooterContainer;
    private com.disney.wdpro.wayfindingui.ui.fragments.f mapFooterFragment;
    private w mapFragment;
    private TextView mapHeader;
    private Facility origin;

    @Inject
    u90.a routingHandler;
    private com.disney.wdpro.wayfinding.model.d selectedRoute;
    private f wayfindingActivityDelegate;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.disney.wdpro.wayfindingui.utils.a.d(((com.disney.wdpro.commons.d) NavigationActivity.this).analyticsHelper);
            ((com.disney.wdpro.commons.d) NavigationActivity.this).navigator.o(NavigationActivity.this.wayfindingActivityDelegate.b(new Intent((Context) NavigationActivity.this, (Class<?>) LocationSelectionActivity.class)).m());
            NavigationActivity.this.wayfindingActivityDelegate.a();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.disney.wdpro.wayfindingui.utils.a.e(((com.disney.wdpro.commons.d) NavigationActivity.this).analyticsHelper);
            NavigationActivity.this.setResult(1, NavigationActivity.this.getIntent());
            NavigationActivity.this.wayfindingActivityDelegate.a();
        }
    }

    private void k1() {
        com.disney.wdpro.wayfinding.model.d dVar = this.selectedRoute;
        if (dVar == null || this.currentStep >= dVar.j()) {
            return;
        }
        int i = this.currentStep;
        this.mapFooterFragment.m0(this.selectedRoute.n(i), i == 0);
    }

    private void l1() {
        this.arrivalDestinationFacility.setText(this.destination.getName());
        this.arrivalLayout.setVisibility(0);
        this.mapFooterContainer.setVisibility(8);
        com.disney.wdpro.wayfindingui.utils.a.p(((com.disney.wdpro.commons.d) this).analyticsHelper, "Map", this.selectedRoute, this.origin, this.destination, getClass().getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.wayfindingui.ui.fragments.f.a
    public void Y() {
        Intent intent = new Intent((Context) this, (Class<?>) StepListActivity.class);
        intent.putExtra("selectedRoute", this.selectedRoute);
        intent.putExtra("origin", (Serializable) this.origin);
        intent.putExtra("destination", (Serializable) this.destination);
        intent.putExtra(SecondLevelStepListActivity.CURRENT_STEP, this.currentStep);
        ((com.disney.wdpro.commons.d) this).navigator.o(this.wayfindingActivityDelegate.b(intent).v(1).m());
    }

    @Subscribe
    public void g1(u90.a.C0045a c0045a) {
        this.destinationArrived = true;
        l1();
    }

    protected int getContentContainerId() {
        return r90.f.map_navigation_container;
    }

    public int getLayoutResourceId() {
        return h.activity_navigation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void h1(u90.a.b bVar) {
        if (bVar.a() == null) {
            this.mapFooterFragment.j0();
            setResult(2, getIntent());
            this.wayfindingActivityDelegate.a();
        } else {
            this.selectedRoute = bVar.a();
            this.currentStep = this.routingHandler.a();
            this.mapFooterFragment.j0();
            k1();
            this.mapFragment.q0(bVar.a());
            com.disney.wdpro.wayfindingui.utils.a.l(((com.disney.wdpro.commons.d) this).analyticsHelper, "Map", this.origin, this.destination, this.selectedRoute, 0);
        }
    }

    @Subscribe
    public void i1(u90.a.c cVar) {
        this.mapFooterFragment.l0();
        this.mapFragment.h0();
    }

    @Subscribe
    public void j1(u90.a.d dVar) {
        this.currentStep = this.routingHandler.a();
        k1();
        com.disney.wdpro.wayfindingui.utils.a.j(((com.disney.wdpro.commons.d) this).analyticsHelper, "Map", this.selectedRoute, this.origin, this.destination, this.currentStep);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        if (1 == i && 2 == i2) {
            this.mapFooterFragment.j0();
            setResult(2);
            this.wayfindingActivityDelegate.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        com.disney.wdpro.wayfindingui.ui.fragments.f fVar = this.mapFooterFragment;
        if (fVar != null) {
            fVar.j0();
        }
        setResult(this.destinationArrived ? 1 : -1, getIntent());
        if (!this.destinationArrived) {
            com.disney.wdpro.wayfindingui.utils.a.m(((com.disney.wdpro.commons.d) this).analyticsHelper, this.origin, this.destination, this.selectedRoute, this.currentStep);
        }
        this.wayfindingActivityDelegate.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        com.disney.wdpro.wayfinding.model.d dVar;
        super.onCreate(bundle);
        if (getIntent().getExtras() != null && !getIntent().getExtras().isEmpty()) {
            this.origin = getIntent().getExtras().getSerializable("origin");
            this.destination = getIntent().getExtras().getSerializable("destination");
            this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) getIntent().getExtras().getSerializable("selectedRoute");
        }
        if (this.selectedRoute != null && !this.routingHandler.f()) {
            this.routingHandler.b(this.selectedRoute);
        }
        this.currentStep = 0;
        this.mapHeader = (TextView) findViewById(r90.f.map_view_header);
        this.arrivalLayout = findViewById(r90.f.arrived_layout);
        this.mapFooterContainer = findViewById(r90.f.map_footer_container);
        this.arrivalDestinationFacility = (TextView) findViewById(r90.f.destination_name);
        Button button = (Button) findViewById(r90.f.arrival_im_done);
        Button button2 = (Button) findViewById(r90.f.arrival_find_another_destination);
        button.setText(this.glueTextUtil.c(getString(i.cb_button_im_done_arrival)));
        button2.setText(this.glueTextUtil.c(getString(i.cb_button_find_another_destination_arrival)));
        this.mapHeader.setText(this.destination.getName());
        button2.setOnClickListener(new a());
        button.setOnClickListener(new b());
        if (bundle != null || (dVar = this.selectedRoute) == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Objects.requireNonNull(bundle);
            w wVarB0 = supportFragmentManager.B0(bundle, MAP_FRAGMENT_KEY);
            this.mapFragment = wVarB0;
            if (wVarB0 == null || !wVarB0.isAdded()) {
                com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
                Fragment fragment = this.mapFragment;
                Objects.requireNonNull(fragment);
                cVar.v(fragment).o(r90.f.map_navigation_container).m().navigate();
            } else {
                getSupportFragmentManager().r().v(r90.f.map_navigation_container, this.mapFragment).k();
            }
            com.disney.wdpro.wayfindingui.ui.fragments.f fVarB0 = getSupportFragmentManager().B0(bundle, FOOTER_FRAGMENT_KEY);
            this.mapFooterFragment = fVarB0;
            if (fVarB0 == null || !fVarB0.isAdded()) {
                com.disney.wdpro.aligator.c cVar2 = ((com.disney.wdpro.commons.d) this).navigator;
                Fragment fragment2 = this.mapFooterFragment;
                Objects.requireNonNull(fragment2);
                cVar2.v(fragment2).o(r90.f.map_footer_container).m().navigate();
            } else {
                getSupportFragmentManager().r().v(r90.f.map_footer_container, this.mapFooterFragment).k();
            }
        } else {
            w wVarM0 = w.m0(dVar, this.destination);
            this.mapFragment = wVarM0;
            ((com.disney.wdpro.commons.d) this).navigator.v(wVarM0).o(r90.f.map_navigation_container).m().navigate();
            com.disney.wdpro.wayfindingui.ui.fragments.f fVarK0 = com.disney.wdpro.wayfindingui.ui.fragments.f.k0();
            this.mapFooterFragment = fVarK0;
            ((com.disney.wdpro.commons.d) this).navigator.v(fVarK0).o(r90.f.map_footer_container).m().navigate();
        }
        getWindow().addFlags(128);
        com.disney.wdpro.wayfindingui.utils.a.q(((com.disney.wdpro.commons.d) this).analyticsHelper, "Map", this.selectedRoute, this.origin, this.destination, getClass().getSimpleName());
        this.wayfindingActivityDelegate = new f(this);
    }

    protected void onPause() {
        this.routingHandler.c(NAVIGATION_ROUTING_TAG);
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        com.disney.wdpro.wayfinding.model.d route = this.routingHandler.getRoute();
        this.routingHandler.d(NAVIGATION_ROUTING_TAG);
        if (route == null || this.routingHandler.a() >= route.j()) {
            l1();
            this.mapFragment.p0(t.c(this.routingHandler.k()));
            return;
        }
        if (!m.c(route, this.selectedRoute)) {
            this.selectedRoute = route;
            this.mapFragment.q0(route);
        }
        if (this.currentStep != 0) {
            this.currentStep = this.routingHandler.a();
        }
        k1();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.commons.d*/.onSaveInstanceState(bundle);
        getSupportFragmentManager().t1(bundle, MAP_FRAGMENT_KEY, this.mapFragment);
        getSupportFragmentManager().t1(bundle, FOOTER_FRAGMENT_KEY, this.mapFooterFragment);
    }
}
