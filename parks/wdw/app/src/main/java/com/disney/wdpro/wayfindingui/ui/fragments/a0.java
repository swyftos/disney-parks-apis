package com.disney.wdpro.wayfindingui.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.wayfindingui.ui.activities.SecondLevelStepListActivity;
import com.squareup.otto.Subscribe;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes30.dex */
public class a0 extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.bottombar.b0 {
    private com.disney.wdpro.wayfindingui.ui.adapters.a adapter;
    private int currentStep;
    private Facility destination;

    @Inject
    protected com.disney.wdpro.facilityui.manager.m facilityTypeContainer;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private View loaderContainer;
    private VistaRadialLoader loadingSpinner;
    private Facility origin;
    private RecyclerView recyclerView;
    private com.disney.wdpro.wayfinding.model.d selectedRoute;
    private View stepListView;

    public static a0 j0(com.disney.wdpro.wayfinding.model.d dVar, Facility facility, Facility facility2, int i) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("selectedRoute", dVar);
        bundle.putSerializable("origin", facility);
        bundle.putSerializable("destination", facility2);
        bundle.putInt(SecondLevelStepListActivity.CURRENT_STEP, i);
        a0 a0Var = new a0();
        a0Var.setArguments(bundle);
        return a0Var;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return androidx.camera.core.i.a(this.recyclerView);
    }

    public void h0() {
        this.loadingSpinner.stop();
        this.loaderContainer.setVisibility(8);
    }

    public void k0() {
        this.adapter.i0(this.selectedRoute.j());
        this.recyclerView.scrollToPosition(this.selectedRoute.j());
    }

    @Subscribe
    public void l0(u90.a.c cVar) {
        this.loaderContainer.setVisibility(0);
        this.stepListView.setVisibility(8);
        this.loadingSpinner.u();
    }

    @Subscribe
    public void m0(u90.a.d dVar) {
        if (dVar != null) {
            int iA = dVar.a();
            this.currentStep = iA;
            this.adapter.i0(iA);
            this.recyclerView.scrollToPosition(this.currentStep);
            com.disney.wdpro.wayfindingui.utils.a.j(((com.disney.wdpro.commons.f) this).analyticsHelper, "List", this.selectedRoute, this.origin, this.destination, this.currentStep);
        }
    }

    public void o0(com.disney.wdpro.wayfinding.model.d dVar) {
        this.loadingSpinner.stop();
        this.loaderContainer.setVisibility(8);
        this.selectedRoute = dVar;
        this.currentStep = 0;
        this.adapter.h0(dVar.o());
        this.stepListView.setVisibility(0);
        this.adapter.i0(this.currentStep);
        this.recyclerView.scrollToPosition(this.currentStep);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null || getArguments().isEmpty()) {
            return;
        }
        this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) getArguments().getSerializable("selectedRoute");
        this.origin = getArguments().getSerializable("origin");
        this.destination = getArguments().getSerializable("destination");
        this.currentStep = getArguments().getInt(SecondLevelStepListActivity.CURRENT_STEP);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.fragment_step_list, viewGroup, false);
        this.recyclerView = viewInflate.findViewById(r90.f.route_recycler_view_fragment);
        this.stepListView = viewInflate.findViewById(r90.f.step_list);
        this.loaderContainer = viewInflate.findViewById(r90.f.rerouting_loader_layout);
        this.loadingSpinner = viewInflate.findViewById(r90.f.rerouting_loader);
        this.loadingSpinner.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(this.glueTextUtil.c(getString(r90.i.cb_updating_route)), (String) null, (Integer) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("StepList", a0.class.getCanonicalName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.PARTIAL, Collections.EMPTY_MAP));
        TextView textView = (TextView) viewInflate.findViewById(r90.f.list_header);
        Facility facility = this.destination;
        if (facility == null || facility.getName().isEmpty()) {
            viewInflate.findViewById(r90.f.list_route_header).setVisibility(8);
        } else {
            textView.setText(this.destination.getName());
            viewInflate.findViewById(r90.f.list_route_header).setVisibility(0);
        }
        if (this.selectedRoute != null) {
            Facility facility2 = this.destination;
            com.disney.wdpro.wayfindingui.ui.adapters.a aVar = new com.disney.wdpro.wayfindingui.ui.adapters.a(getContext(), this.selectedRoute.o(), this.currentStep, (facility2 == null || facility2.getName() == null) ? "" : this.destination.getName(), this.facilityTypeContainer.d(this.destination), this.glueTextUtil);
            this.adapter = aVar;
            this.recyclerView.setAdapter(aVar);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        linearLayoutManager.scrollToPositionWithOffset(this.currentStep, 0);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.setHasFixedSize(true);
        com.disney.wdpro.wayfindingui.utils.a.q(((com.disney.wdpro.commons.f) this).analyticsHelper, "List", this.selectedRoute, this.origin, this.destination, getClass().getSimpleName());
        return viewInflate;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader = this.loadingSpinner;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        super.onDestroyView();
    }
}
