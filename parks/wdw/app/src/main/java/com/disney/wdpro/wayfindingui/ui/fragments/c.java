package com.disney.wdpro.wayfindingui.ui.fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.squareup.otto.Subscribe;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes30.dex */
public class c extends com.disney.wdpro.commons.f {
    public static final String DESTINATION_FACILITY_KEY = "destination_facility";
    public static final String FACILITY_FILTER_KEY = "facility_filter";
    private static final String ROUTE_SELECTION_FRAGMENT_STATE = "routeSelectionFragment";
    private static final String SEARCH_FRAGMENT_STATE = "searchModuleFragment";
    private static final int SEARCH_NUMBER_RESULTS = 40;
    private static final String SERVICE_ERROR_BANNER_TAG = "service_error_banner";
    private static final String SUGGESTION_FRAGMENT_STATE = "suggestionsFragment";
    private Location currentLocation;
    private gp.q facilityFilter;
    private View generalContainer;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private Date lastSearchResult;
    private String lastSearchString;
    private ViewGroup loading;
    private VistaRadialLoader loadingSpinner;
    private ViewGroup locationAlertHeader;

    @Inject
    com.disney.wdpro.facilityui.maps.r mapConfiguration;

    @Inject
    protected cp.b mapPermissionFlowOrchestratorFactory;
    private cp.a mapPermissionLifecycleObserver;
    private ViewGroup noResults;
    private ImageView noResultsImage;
    private View resultsFragmentContainer;

    @Inject
    u90.a routeHandler;
    private u routeSelectionFragment;
    private y searchModuleFragment;
    private g selectionListener;
    private View suggActivityHeader;
    private d0 suggestionsFragment;
    private TextView txtNoResultsMessage;
    private TextView txtNoResultsTitle;

    @Inject
    com.disney.wdpro.wayfindingui.manager.c wayfindingUIManager;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c cVar = c.this;
            com.disney.wdpro.wayfindingui.utils.s.j(((com.disney.wdpro.commons.f) cVar).analyticsHelper, cVar.requireActivity(), c.this.glueTextUtil);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.suggActivityHeader.setVisibility(8);
            c.this.generalContainer.setY(BitmapDescriptorFactory.HUE_RED);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.wayfindingui.ui.fragments.c$c, reason: collision with other inner class name */
    class C0010c extends AnimatorListenerAdapter {
        C0010c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            c.this.suggActivityHeader.setVisibility(0);
            c.this.generalContainer.setY(BitmapDescriptorFactory.HUE_RED);
        }
    }

    class d implements com.disney.wdpro.support.dialog.p.d {
        d() {
        }

        public void onErrorBannerDismiss(String str) {
        }

        public void onErrorBannerRetry(String str) {
            c.this.F0();
        }
    }

    class e implements com.disney.wdpro.support.dialog.p.d {
        e() {
        }

        public void onErrorBannerDismiss(String str) {
        }

        public void onErrorBannerRetry(String str) {
            c cVar = c.this;
            com.disney.wdpro.wayfindingui.manager.c cVar2 = cVar.wayfindingUIManager;
            Bundle arguments = cVar.getArguments();
            Objects.requireNonNull(arguments);
            cVar2.e(arguments.getString("destination_facility"), c.this.facilityFilter);
        }
    }

    class f implements com.disney.wdpro.support.dialog.p.d {
        f() {
        }

        public void onErrorBannerDismiss(String str) {
        }

        public void onErrorBannerRetry(String str) {
            Facility facilityE0 = c.this.selectionListener.e0();
            c cVar = c.this;
            String str2 = cVar.lastSearchString;
            if (facilityE0 == null) {
                facilityE0 = c.this.selectionListener.l();
            }
            cVar.B0(str2, facilityE0);
        }
    }

    public interface g extends com.disney.wdpro.wayfindingui.ui.activities.a, com.disney.wdpro.wayfindingui.ui.activities.b {
    }

    private void A0(Fragment fragment, int i) {
        if (fragment != null) {
            n0 n0VarR = requireActivity().getSupportFragmentManager().r();
            n0VarR.v(i, fragment);
            n0VarR.k();
        }
    }

    private void C0(ViewGroup viewGroup, boolean z, CharSequence charSequence) {
        com.disney.wdpro.wayfindingui.utils.s.i(viewGroup, charSequence);
        viewGroup.setVisibility(z ? 0 : 8);
    }

    private void K0(com.disney.wdpro.support.dialog.p.d dVar) {
        Banner.from(this.glueTextUtil.c(getString(r90.i.cb_error_footer_message)), SERVICE_ERROR_BANNER_TAG, requireActivity()).c(dVar).C(this.glueTextUtil.c(getString(r90.i.cb_error_footer_title))).g().B().y();
    }

    private void L0(boolean z, int i, int i2, boolean z2) {
        this.noResultsImage.setVisibility(z ? 0 : 8);
        this.txtNoResultsTitle.setVisibility(i == 0 ? 8 : 0);
        this.txtNoResultsMessage.setVisibility(i2 == 0 ? 8 : 0);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        if (i != 0) {
            String strC = this.glueTextUtil.c(getString(i));
            this.txtNoResultsTitle.setText(i);
            dVar.m(strC);
        }
        if (i2 != 0) {
            String strC2 = this.glueTextUtil.c(getString(i2));
            this.txtNoResultsMessage.setText(i2);
            dVar.m(strC2);
        }
        P0(false, 0);
        this.resultsFragmentContainer.setVisibility(8);
        this.noResults.setVisibility(0);
        if (z2) {
            this.noResults.announceForAccessibility(dVar.toString());
        }
    }

    private void M0() {
        L0(false, r90.i.cb_error_no_matches_found, r90.i.cb_error_no_matches_text, true);
    }

    private void O0() {
        L0(true, 0, r90.i.cb_no_internet, false);
    }

    private void hideErrorBanner() {
        Banner.dismissCurrentBanner();
    }

    public static c u0(String str, gp.q qVar) {
        Bundle bundle = new Bundle();
        bundle.putString("destination_facility", str);
        bundle.putSerializable("facility_filter", qVar);
        c cVar = new c();
        cVar.setArguments(bundle);
        return cVar;
    }

    public void B0(String str, Facility facility) {
        P0(true, r90.i.cb_facility_loading_message);
        this.lastSearchString = str;
        com.google.common.base.p<String> pVarA = com.google.common.base.p.a();
        if (facility != null && !com.google.common.base.y.b(facility.getId()) && !com.disney.wdpro.wayfindingui.utils.g.a(requireActivity(), facility, this.glueTextUtil)) {
            pVarA = com.google.common.base.p.e(facility.getId());
        }
        this.wayfindingUIManager.c(str, SEARCH_NUMBER_RESULTS, new Date(), pVarA);
    }

    public void D0(boolean z) {
        u uVar = this.routeSelectionFragment;
        if (uVar != null) {
            uVar.Z0(z);
        }
    }

    public void E0(boolean z) {
        this.suggestionsFragment.p0(z);
    }

    public void F0() {
        Facility facilityE0 = this.selectionListener.e0();
        Facility facilityL = this.selectionListener.l();
        if (facilityE0 == null || facilityL == null) {
            return;
        }
        com.disney.wdpro.wayfindingui.dataModels.a.a(requireActivity(), this.selectionListener.k(), this.glueTextUtil);
        com.disney.wdpro.commons.utils.p pVarA = com.disney.wdpro.wayfindingui.utils.t.a(facilityE0);
        com.disney.wdpro.commons.utils.p pVarA2 = com.disney.wdpro.wayfindingui.utils.t.a(facilityL);
        if (pVarA == null || pVarA2 == null) {
            Toast.makeText((Context) requireActivity(), (CharSequence) this.glueTextUtil.c(getResources().getString(r90.i.cb_cant_get_location)), 0).show();
            return;
        }
        this.resultsFragmentContainer.setVisibility(8);
        P0(true, r90.i.cb_route_loading_message);
        com.disney.wdpro.wayfindingui.utils.h.b(requireActivity(), false);
        this.searchModuleFragment.t0();
        this.wayfindingUIManager.b(pVarA, pVarA2, true);
    }

    public void G0() {
        this.resultsFragmentContainer.setVisibility(0);
        this.suggestionsFragment.l0(this.searchModuleFragment.P0());
        if (this.suggestionsFragment.isAdded()) {
            return;
        }
        A0(this.suggestionsFragment, r90.f.fragment_container_results);
    }

    public void P0(boolean z, int i) {
        this.loading.setVisibility(z ? 0 : 8);
        if (!z) {
            this.loadingSpinner.stop();
        } else {
            this.loadingSpinner.x(new com.disney.wdpro.support.radial_spinner.i(i != 0 ? this.glueTextUtil.c(getString(i)) : "", (String) null, (Integer) null));
            this.loadingSpinner.u();
        }
    }

    public void Q0() {
        this.resultsFragmentContainer.setVisibility(0);
        if (this.suggestionsFragment.isAdded()) {
            return;
        }
        A0(this.suggestionsFragment, r90.f.fragment_container_results);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void o0(boolean z) {
        if (z) {
            if (this.suggActivityHeader.isShown()) {
                this.generalContainer.animate().setDuration(300).translationY(-this.suggActivityHeader.getHeight()).setListener(new b());
            }
            com.disney.wdpro.wayfindingui.utils.h.b(requireActivity(), false);
        } else {
            if (this.suggActivityHeader.isShown() || z) {
                return;
            }
            this.generalContainer.animate().setDuration(300).translationY(this.suggActivityHeader.getHeight()).setListener(new C0010c());
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 && i2 == 0) {
            P0(false, 0);
            requireActivity().finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.selectionListener = (g) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.getClass().toString() + " must implement OnLocationSelectionFragmentListener");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.suggestionsFragment = new d0();
            this.searchModuleFragment = new y();
            this.lastSearchResult = new Date();
            if (getArguments() != null && !getArguments().isEmpty()) {
                if (getArguments().containsKey("facility_filter")) {
                    this.facilityFilter = getArguments().getSerializable("facility_filter");
                }
                this.wayfindingUIManager.e(getArguments().getString("destination_facility"), this.facilityFilter);
            }
        } else {
            this.facilityFilter = bundle.getSerializable("facility_filter");
            FragmentManager fragmentManager = getFragmentManager();
            Objects.requireNonNull(fragmentManager);
            this.searchModuleFragment = fragmentManager.B0(bundle, SEARCH_FRAGMENT_STATE);
            this.routeSelectionFragment = fragmentManager.B0(bundle, ROUTE_SELECTION_FRAGMENT_STATE);
            d0 d0VarB0 = fragmentManager.B0(bundle, SUGGESTION_FRAGMENT_STATE);
            this.suggestionsFragment = d0VarB0;
            if (d0VarB0 == null) {
                this.suggestionsFragment = new d0();
            }
        }
        androidx.fragment.app.r activity = getActivity();
        if (activity != null) {
            this.mapPermissionLifecycleObserver = this.mapPermissionFlowOrchestratorFactory.a(activity.getActivityResultRegistry());
            getLifecycle().a(this.mapPermissionLifecycleObserver);
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.fragment_location_selection, viewGroup, false);
        A0(this.searchModuleFragment, r90.f.fragment_container_search);
        u uVar = this.routeSelectionFragment;
        if (uVar != null && uVar.isAdded()) {
            A0(this.routeSelectionFragment, r90.f.fragment_container_results);
        }
        if (!com.disney.wdpro.wayfindingui.utils.i.a(requireActivity())) {
            com.disney.wdpro.wayfindingui.utils.s.j(((com.disney.wdpro.commons.f) this).analyticsHelper, requireActivity(), this.glueTextUtil);
        }
        TextView textView = (TextView) viewInflate.findViewById(r90.f.txt_screen_name);
        textView.setText(this.glueTextUtil.c(getString(r90.i.cb_directions_activity)));
        textView.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).f(this.glueTextUtil.c(getString(r90.i.cb_directions_activity))).k(r90.i.accessibility_heading_suffix).toString());
        View viewFindViewById = viewInflate.findViewById(r90.f.sugg_activity_header);
        this.suggActivityHeader = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.lastSearchResult = new Date();
        this.generalContainer = viewInflate.findViewById(r90.f.general_container);
        this.resultsFragmentContainer = viewInflate.findViewById(r90.f.fragment_container_results);
        this.loading = (ViewGroup) viewInflate.findViewById(r90.f.loading);
        this.loadingSpinner = viewInflate.findViewById(r90.f.loading_spinner);
        this.noResults = (ViewGroup) viewInflate.findViewById(r90.f.no_results);
        this.noResultsImage = (ImageView) viewInflate.findViewById(r90.f.no_results_image);
        this.txtNoResultsTitle = (TextView) viewInflate.findViewById(r90.f.no_results_title);
        this.txtNoResultsMessage = (TextView) viewInflate.findViewById(r90.f.no_results_message);
        ViewGroup viewGroupC = com.disney.wdpro.wayfindingui.utils.s.c((ViewGroup) viewInflate.findViewById(r90.f.alert_header_location));
        this.locationAlertHeader = viewGroupC;
        com.disney.wdpro.wayfindingui.utils.s.h(viewGroupC, new a());
        this.loadingSpinner.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(this.glueTextUtil.c(getString(r90.i.cb_route_loading_message)), (String) null, (Integer) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("GetDirections", c.class.getCanonicalName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.PARTIAL, Collections.EMPTY_MAP));
        return viewInflate;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader = this.loadingSpinner;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        super.onDestroyView();
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    public void onResume() {
        super.onResume();
        if (this.routeHandler.f()) {
            this.routeHandler.e();
        }
        com.disney.wdpro.wayfindingui.utils.s.k(requireActivity(), this.locationAlertHeader, this.glueTextUtil);
        if (com.disney.wdpro.wayfindingui.utils.i.a(requireActivity())) {
            this.currentLocation = this.selectionListener.k();
            C0(this.locationAlertHeader, false, "");
            Facility facilityE0 = this.selectionListener.e0();
            if (!this.selectionListener.isOnProperty()) {
                this.searchModuleFragment.F0(true, false);
                return;
            }
            if (facilityE0 == null) {
                facilityE0 = com.disney.wdpro.wayfindingui.dataModels.a.d(requireActivity(), this.currentLocation, this.glueTextUtil);
            }
            this.searchModuleFragment.G0(facilityE0);
            p0();
            this.suggestionsFragment.p0(this.searchModuleFragment.P0());
            this.searchModuleFragment.F0(false, false);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        FragmentManager fragmentManager = getFragmentManager();
        Objects.requireNonNull(fragmentManager);
        fragmentManager.t1(bundle, SEARCH_FRAGMENT_STATE, this.searchModuleFragment);
        d0 d0Var = this.suggestionsFragment;
        if (d0Var != null && d0Var.isAdded()) {
            fragmentManager.t1(bundle, SUGGESTION_FRAGMENT_STATE, this.suggestionsFragment);
        }
        u uVar = this.routeSelectionFragment;
        if (uVar != null && uVar.isAdded()) {
            fragmentManager.t1(bundle, ROUTE_SELECTION_FRAGMENT_STATE, this.routeSelectionFragment);
        }
        bundle.putSerializable("facility_filter", this.facilityFilter);
        super.onSaveInstanceState(bundle);
    }

    public void p0() {
        this.generalContainer.requestFocus();
    }

    public void q0() {
        u uVar = this.routeSelectionFragment;
        if (uVar != null) {
            if (uVar.P0()) {
                this.routeSelectionFragment.Z0(false);
                this.routeSelectionFragment.b1(false);
            }
            this.routeSelectionFragment.O0(true);
            this.routeSelectionFragment.a1(false);
        }
    }

    public void r0() {
        this.routeSelectionFragment = new u();
    }

    public void s0() {
        u uVar = this.routeSelectionFragment;
        if (uVar != null) {
            uVar.O0(false);
            this.routeSelectionFragment.a1(true);
        }
    }

    public void t0() {
        this.resultsFragmentContainer.setVisibility(0);
        this.noResults.setVisibility(8);
    }

    @Subscribe
    public void v0(com.disney.wdpro.wayfindingui.manager.c.d dVar) {
        P0(false, 0);
        if (!dVar.b()) {
            O0();
            this.resultsFragmentContainer.setVisibility(8);
            K0(new f());
            return;
        }
        hideErrorBanner();
        com.disney.wdpro.wayfindingui.manager.c.b bVarA = dVar.a();
        Date dateA = bVarA.a();
        if (dateA.after(this.lastSearchResult) || this.lastSearchString.equalsIgnoreCase(bVarA.c())) {
            this.lastSearchResult = dateA;
            List<Facility> listA = bVarA.b().a();
            if (listA.isEmpty() && (!com.disney.wdpro.wayfindingui.utils.i.a(requireActivity()) || !this.selectionListener.isOnProperty() || !this.searchModuleFragment.P0())) {
                this.resultsFragmentContainer.setVisibility(8);
                M0();
            } else {
                this.suggestionsFragment.j0(bVarA.b(), this.searchModuleFragment.P0());
                this.resultsFragmentContainer.setVisibility(0);
                this.resultsFragmentContainer.announceForAccessibility(String.format(this.glueTextUtil.c(getString(r90.i.cb_accessibility_matches_found)), Integer.valueOf(listA.size())));
            }
        }
    }

    public void w0(Facility facility) {
        this.searchModuleFragment.L0(facility);
        this.suggestionsFragment.l0(this.searchModuleFragment.P0());
        F0();
    }

    @Subscribe
    public void x0(com.disney.wdpro.wayfindingui.manager.c.a aVar) {
        P0(false, 0);
        d dVar = new d();
        if (aVar.b()) {
            List<com.disney.wdpro.wayfinding.model.d> listB = com.disney.wdpro.wayfindingui.utils.m.b(aVar.a());
            t0();
            hideErrorBanner();
            if (this.selectionListener.l() == null || this.selectionListener.e0() == null) {
                G0();
                return;
            }
            if (listB.isEmpty()) {
                this.routeSelectionFragment = u.V0(listB);
            } else {
                this.routeSelectionFragment = u.V0(listB);
                this.suggestionsFragment.l0(false);
                p0();
            }
            A0(this.routeSelectionFragment, r90.f.fragment_container_results);
        } else {
            O0();
            K0(dVar);
        }
        com.disney.wdpro.wayfindingui.utils.h.b(requireActivity(), false);
    }

    @Subscribe
    public void y0(com.disney.wdpro.wayfindingui.manager.c.f fVar) {
        if (!fVar.b()) {
            this.resultsFragmentContainer.setVisibility(8);
            K0(new e());
            return;
        }
        hideErrorBanner();
        List<Facility> listA = fVar.a();
        this.currentLocation = this.selectionListener.k();
        if (listA.isEmpty()) {
            this.resultsFragmentContainer.setVisibility(8);
            return;
        }
        if (listA.size() == 1) {
            this.searchModuleFragment.A0(listA.get(0));
            if (com.disney.wdpro.wayfindingui.utils.i.a(requireActivity()) && this.selectionListener.isOnProperty()) {
                this.searchModuleFragment.G0(com.disney.wdpro.wayfindingui.dataModels.a.d(requireActivity(), this.currentLocation, this.glueTextUtil));
            } else {
                com.disney.wdpro.wayfindingui.utils.a.o(((com.disney.wdpro.commons.f) this).analyticsHelper, listA.get(0), getClass().getSimpleName());
            }
            if (this.selectionListener.e0() != null) {
                p0();
                F0();
                return;
            }
            return;
        }
        com.disney.wdpro.wayfindingui.manager.c.C0003c c0003c = new com.disney.wdpro.wayfindingui.manager.c.C0003c(listA, null);
        com.disney.wdpro.wayfindingui.utils.h.b(requireActivity(), false);
        this.searchModuleFragment.M0();
        com.disney.wdpro.wayfindingui.utils.a.n(((com.disney.wdpro.commons.f) this).analyticsHelper, getClass().getSimpleName());
        this.suggestionsFragment.k0(c0003c, this.searchModuleFragment.P0(), true);
        this.resultsFragmentContainer.setVisibility(0);
        if (com.disney.wdpro.wayfindingui.utils.i.a(requireActivity()) && this.selectionListener.isOnProperty()) {
            this.searchModuleFragment.G0(com.disney.wdpro.wayfindingui.dataModels.a.d(requireActivity(), this.currentLocation, this.glueTextUtil));
            this.searchModuleFragment.Q0(true);
            this.suggestionsFragment.p0(false);
        }
    }

    public void z0() {
        this.searchModuleFragment.y0();
    }
}
