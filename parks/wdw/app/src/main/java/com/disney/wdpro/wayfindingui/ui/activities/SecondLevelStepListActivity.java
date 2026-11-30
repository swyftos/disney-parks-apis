package com.disney.wdpro.wayfindingui.ui.activities;

import android.os.Bundle;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.wayfindingui.ui.fragments.a0;

/* JADX INFO: loaded from: classes30.dex */
public class SecondLevelStepListActivity extends com.disney.wdpro.support.activities.d {
    public static final String CURRENT_STEP = "currentStep";
    public static final String DESTINATION = "destination";
    public static final String ORIGIN = "origin";
    public static final String SELECTED_ROUTE = "selectedRoute";
    private int currentStep;
    private Facility destination;
    private Facility origin;
    private com.disney.wdpro.wayfinding.model.d selectedRoute;
    private a0 stepListFragment;
    private f wayfindingActivityDelegate;

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        a0 a0Var = this.stepListFragment;
        if (a0Var != null) {
            a0Var.h0();
        }
        setResult(-1, getIntent());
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
            this.currentStep = getIntent().getIntExtra(CURRENT_STEP, 0);
        }
        if (bundle == null && (dVar = this.selectedRoute) != null) {
            a0 a0VarJ0 = a0.j0(dVar, this.origin, this.destination, this.currentStep);
            this.stepListFragment = a0VarJ0;
            ((com.disney.wdpro.commons.d) this).navigator.v(a0VarJ0).m().navigate();
        }
        this.wayfindingActivityDelegate = new f(this);
    }

    protected void onResume() {
        com.disney.wdpro.wayfindingui.utils.a.h(((com.disney.wdpro.commons.d) this).analyticsHelper, this.origin, this.destination, this.selectedRoute, this.currentStep);
        super/*com.disney.wdpro.commons.d*/.onResume();
    }
}
