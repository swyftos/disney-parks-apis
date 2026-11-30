package com.disney.wdpro.wayfindingui.ui.activities;

import android.os.Bundle;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.wayfindingui.ui.fragments.a0;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import r90.h;

/* JADX INFO: loaded from: classes30.dex */
public class StepListActivity extends com.disney.wdpro.support.activities.d {
    private static final String CURRENT_STEP = "currentStep";
    private static final String DESTINATION = "destination";
    private static final String ORIGIN = "origin";
    private static final int RESULT_DESTINATION_ARRIVED = 1;
    public static final int RESULT_NO_ROUTE_AVAILABLE = 2;
    private static final String SELECTED_ROUTE = "selectedRoute";
    private static final String STEP_LIST_ROUTING_TAG = "stepListTag";
    private int currentStep;
    private Facility destination;
    private Facility origin;
    private a0 routeFragment;

    @Inject
    u90.a routingHandler;
    private com.disney.wdpro.wayfinding.model.d selectedRoute;
    private f wayfindingActivityDelegate;

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void f1(u90.a.C0045a c0045a) {
        com.disney.wdpro.wayfindingui.utils.a.p(((com.disney.wdpro.commons.d) this).analyticsHelper, "List", this.selectedRoute, this.origin, this.destination, getClass().getSimpleName());
        a0 a0Var = this.routeFragment;
        if (a0Var != null) {
            a0Var.k0();
        }
        setResult(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public void g1(u90.a.b bVar) {
        if (this.routeFragment == null) {
            return;
        }
        if (bVar.a() != null) {
            this.routeFragment.o0(bVar.a());
            com.disney.wdpro.wayfindingui.utils.a.l(((com.disney.wdpro.commons.d) this).analyticsHelper, "List", this.origin, this.destination, bVar.a(), 0);
        } else {
            this.routeFragment.h0();
            setResult(2);
            this.wayfindingActivityDelegate.a();
        }
    }

    protected int getContentContainerId() {
        return r90.f.dynamic_steplist_container;
    }

    public int getLayoutResourceId() {
        return h.activity_dynamic_step_list;
    }

    public void onBackPressed() {
        a0 a0Var = this.routeFragment;
        if (a0Var != null) {
            a0Var.h0();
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
            this.currentStep = getIntent().getIntExtra("currentStep", 0);
        }
        if (bundle == null && (dVar = this.selectedRoute) != null) {
            a0 a0VarJ0 = a0.j0(dVar, this.origin, this.destination, this.currentStep);
            this.routeFragment = a0VarJ0;
            ((com.disney.wdpro.commons.d) this).navigator.v(a0VarJ0).m().o(r90.f.dynamic_steplist_container).navigate();
        }
        this.wayfindingActivityDelegate = new f(this);
    }

    protected void onPause() {
        this.routingHandler.c(STEP_LIST_ROUTING_TAG);
        super/*com.disney.wdpro.commons.d*/.onPause();
    }

    protected void onResume() {
        this.routingHandler.d(STEP_LIST_ROUTING_TAG);
        com.disney.wdpro.wayfindingui.utils.a.h(((com.disney.wdpro.commons.d) this).analyticsHelper, this.origin, this.destination, this.selectedRoute, this.currentStep);
        super/*com.disney.wdpro.commons.d*/.onResume();
    }
}
