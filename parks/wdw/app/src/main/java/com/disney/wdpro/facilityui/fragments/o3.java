package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.BusStopInformation;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.NextBusDestination;
import com.disney.wdpro.support.dialog.Banner;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class o3 extends com.disney.wdpro.commons.f implements com.disney.wdpro.facilityui.views.c, bn.a {
    private static final int MINIMUM_TABS_NEEDED_TO_BE_SCROLLABLE = 4;
    private static final int MINIMUM_TABS_NEEDED_TO_DISPLAY = 1;
    public static final String RESORT_ID_IPC_KEY = "resortId";
    private static String lastSelectedBusStopId;
    private Facility facility;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private View gradientView;
    private View headerSeparator;
    private View loadingView;

    @Inject
    com.disney.wdpro.facilityui.adapters.nextbus.g nextBusAdapter;

    @Inject
    com.disney.wdpro.facilityui.util.c0 nextBusAnalytics;

    @Inject
    com.disney.wdpro.facilityui.presenters.c presenter;
    final TabLayout.d tabSelectedListener = new a();
    private TabLayout tabs;

    @Inject
    List<gp.w> types;

    class a implements TabLayout.d {
        a() {
        }

        public void onTabReselected(TabLayout.f fVar) {
        }

        public void onTabSelected(TabLayout.f fVar) {
            String string = fVar.j().toString();
            o3.lastSelectedBusStopId = string;
            o3.this.presenter.n(string);
        }

        public void onTabUnselected(TabLayout.f fVar) {
        }
    }

    class b extends RecyclerView.v {
        final /* synthetic */ LinearLayoutManager val$linearLayoutManager;

        b(LinearLayoutManager linearLayoutManager) {
            this.val$linearLayoutManager = linearLayoutManager;
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            o3.this.p0(this.val$linearLayoutManager.findFirstCompletelyVisibleItemPosition() > 0);
        }
    }

    class c extends View.AccessibilityDelegate {
        final /* synthetic */ LinearLayoutManager val$linearLayoutManager;
        final /* synthetic */ RecyclerView val$recyclerView;

        c(LinearLayoutManager linearLayoutManager, RecyclerView recyclerView) {
            this.val$linearLayoutManager = linearLayoutManager;
            this.val$recyclerView = recyclerView;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32768) {
                if (this.val$linearLayoutManager.findFirstVisibleItemPosition() == this.val$recyclerView.getChildAdapterPosition(view)) {
                    RecyclerView recyclerView = this.val$recyclerView;
                    recyclerView.scrollBy(0, -recyclerView.getHeight());
                } else if (this.val$linearLayoutManager.findLastVisibleItemPosition() == this.val$recyclerView.getChildAdapterPosition(view)) {
                    RecyclerView recyclerView2 = this.val$recyclerView;
                    recyclerView2.scrollBy(0, recyclerView2.getHeight());
                }
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    private TabLayout.f k0() {
        for (int i = 0; i < this.tabs.getTabCount(); i++) {
            TabLayout.f tabAt = this.tabs.getTabAt(i);
            if (tabAt.l()) {
                return tabAt;
            }
        }
        return null;
    }

    private void l0(View view) {
        this.gradientView = view.findViewById(com.disney.wdpro.facilityui.k2.view_top_gradient);
        this.loadingView = view.findViewById(com.disney.wdpro.facilityui.k2.loading_indicator);
        RecyclerView recyclerViewFindViewById = view.findViewById(com.disney.wdpro.facilityui.k2.next_bus_destinations_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        recyclerViewFindViewById.setLayoutManager(linearLayoutManager);
        this.nextBusAdapter.clearItems();
        recyclerViewFindViewById.setAdapter(this.nextBusAdapter);
        recyclerViewFindViewById.addOnScrollListener(new b(linearLayoutManager));
        recyclerViewFindViewById.setAccessibilityDelegate(new c(linearLayoutManager, recyclerViewFindViewById));
    }

    public static Fragment m0(String str) {
        o3 o3Var = new o3();
        Bundle bundle = new Bundle();
        bundle.putString(RESORT_ID_IPC_KEY, str);
        o3Var.setArguments(bundle);
        return o3Var;
    }

    private void o0() {
        View view = this.loadingView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(boolean z) {
        this.gradientView.setVisibility(z ? 0 : 8);
    }

    private boolean q0(List<x4.e<String, String>> list) {
        if (this.tabs.getTabCount() != list.size()) {
            return true;
        }
        for (int i = 0; i < list.size(); i++) {
            TabLayout.f tabAt = this.tabs.getTabAt(i);
            if (tabAt != null && !tabAt.j().toString().equals(list.get(i).b)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.disney.wdpro.facilityui.views.c
    public void R(Facility facility) {
        this.facility = facility;
        ((TextView) getView().findViewById(com.disney.wdpro.facilityui.k2.next_bus_resort_name)).setText(facility.getName());
        ((TextView) getView().findViewById(com.disney.wdpro.facilityui.k2.reservation_type_icon)).setText(com.disney.wdpro.support.util.p.b(facility.getIcon(), gp.v.DEFAULT_HEX_ICON));
    }

    @Override // com.disney.wdpro.facilityui.views.c
    public void Y(List<x4.e<String, String>> list) {
        if (q0(list)) {
            Banner.dismissCurrentBanner();
            this.tabs.removeOnTabSelectedListener(this.tabSelectedListener);
            this.tabs.removeAllTabs();
            if (list.size() > 1) {
                this.tabs.setVisibility(0);
                this.headerSeparator.setVisibility(8);
                if (list.size() >= 4) {
                    this.tabs.setTabMode(0);
                } else {
                    this.tabs.setTabMode(1);
                }
                TabLayout.f tabAt = null;
                for (x4.e<String, String> eVar : list) {
                    TabLayout.f fVarNewTab = this.tabs.newTab();
                    fVarNewTab.v((CharSequence) eVar.a);
                    fVarNewTab.u(eVar.b);
                    String str = lastSelectedBusStopId;
                    if (str != null && str.equals(eVar.b)) {
                        fVarNewTab.n();
                        tabAt = fVarNewTab;
                    }
                    this.tabs.addTab(fVarNewTab);
                }
                if (tabAt == null) {
                    tabAt = this.tabs.getTabAt(0);
                }
                tabAt.n();
                com.disney.wdpro.support.util.b.D(this.tabs);
                this.tabs.addOnTabSelectedListener(this.tabSelectedListener);
            } else {
                this.tabs.setVisibility(8);
                this.headerSeparator.setVisibility(0);
            }
        }
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                this.presenter.n("");
                return;
            } else {
                this.presenter.n((String) list.get(0).b);
                return;
            }
        }
        TabLayout.f fVarK0 = k0();
        if (fVarK0 == null || fVarK0.j() == null) {
            return;
        }
        this.presenter.n(fVarK0.j().toString());
    }

    @Override // com.disney.wdpro.facilityui.views.c
    public void e0(boolean z) {
        o0();
        p0(false);
        this.nextBusAdapter.d0(z);
        if (z) {
            Banner.from(this.glueTextUtil.c(getString(com.disney.wdpro.facilityui.o2.cb_banner_weak_connection)), getActivity()).g().y();
        } else {
            Banner.from(this.glueTextUtil.c(getString(com.disney.wdpro.facilityui.o2.cb_next_bus_error_message)), getActivity()).C(this.glueTextUtil.c(getString(com.disney.wdpro.facilityui.o2.cb_next_bus_error_title))).g().y();
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public boolean onBackPressed() {
        this.nextBusAnalytics.a();
        this.nextBusAnalytics.e();
        this.nextBusAnalytics = null;
        return false;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(com.disney.wdpro.facilityui.m2.next_bus_view, viewGroup, false);
    }

    public void onDestroy() {
        com.disney.wdpro.facilityui.util.c0 c0Var = this.nextBusAnalytics;
        if (c0Var != null) {
            c0Var.g();
        }
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.presenter.g();
    }

    public void onPause() {
        super.onPause();
        com.disney.wdpro.facilityui.util.c0 c0Var = this.nextBusAnalytics;
        if (c0Var != null) {
            c0Var.a();
        }
    }

    public void onResume() {
        super.onResume();
        this.nextBusAnalytics.c();
    }

    public void onStart() {
        super.onStart();
        this.presenter.l();
    }

    public void onStop() {
        super.onStop();
        this.presenter.m();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (getArguments() != null) {
            this.presenter.p(this, getArguments().getString(RESORT_ID_IPC_KEY));
        }
        this.tabs = view.findViewById(com.disney.wdpro.facilityui.k2.tabs);
        view.findViewById(com.disney.wdpro.facilityui.k2.snowball_header).setHeaderTitle(this.glueTextUtil.c(getString(com.disney.wdpro.facilityui.o2.cb_resort_bus_schedule)));
        this.headerSeparator = view.findViewById(com.disney.wdpro.facilityui.k2.next_bus_header_hr);
        l0(view);
    }

    @Override // com.disney.wdpro.facilityui.views.c
    public void x(BusStopInformation busStopInformation) {
        o0();
        if (busStopInformation.getDestinations() == null || busStopInformation.getDestinations().isEmpty()) {
            e0(false);
            return;
        }
        List<NextBusDestination> destinations = busStopInformation.getDestinations();
        p0(false);
        this.nextBusAdapter.setItems(destinations);
        TabLayout.f fVarK0 = k0();
        if (this.nextBusAnalytics == null || fVarK0 == null || fVarK0.k() == null) {
            return;
        }
        this.nextBusAnalytics.d(this.facility, fVarK0, destinations);
        this.nextBusAnalytics.b();
    }
}
