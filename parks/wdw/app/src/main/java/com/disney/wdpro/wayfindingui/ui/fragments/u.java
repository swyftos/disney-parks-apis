package com.disney.wdpro.wayfindingui.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.google.android.material.tabs.TabLayout;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.squareup.otto.Subscribe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.inject.Inject;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes30.dex */
public class u extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.bottombar.b0 {
    private static final String ALTERNATIVE_ROUTES = "alternativeRoutes";
    private static final int FOCUS_DELAY = 1000;
    private static final int MAX_ON_SCREEN_TAB_LIMIT = 4;
    private static final String SELECTED_ROUTE = "selectedRoute";
    private List<com.disney.wdpro.wayfinding.model.d> alternativeRoutes;

    @Inject
    protected com.disney.wdpro.commons.utils.a appVersionUtils;
    private ViewGroup destinationAlertHeader;
    private List<String> facilityIdForSkylinerType;
    private ViewGroup facilityStatusHeader;
    private Map<com.disney.wdpro.wayfinding.model.f, String> facilityStatusMessage;
    private List<WaitTimeInfo> facilityWaitTimes;
    private Animation fadeInAnimation;
    private Animation fadeOutAnimation;
    private View fragmentPreviewContainer;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private Button mapCTA;
    private ViewGroup mapGradient;
    private boolean mapIsGrey;
    private View noRouteScreen;
    private boolean noticeIsShown;
    private View rootView;
    private List<Schedule> schedulesFacility;
    private com.disney.wdpro.wayfinding.model.d selectedRoute;
    private b selectionListener;
    private TabLayout tabLayout;

    @Inject
    protected com.disney.wdpro.commons.x time;

    @Inject
    com.disney.wdpro.wayfindingui.manager.c wayfindingUIManager;

    class a implements TabLayout.d {
        a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(TabLayout.f fVar) {
            u.this.c1(fVar);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(TabLayout.f fVar) {
            u.this.z0(false, fVar, null);
            u.this.mapCTA.setClickable(false);
        }
    }

    public interface b extends com.disney.wdpro.wayfindingui.ui.activities.a, com.disney.wdpro.wayfindingui.ui.activities.b {
        void c0(com.disney.wdpro.wayfinding.model.d dVar);

        void s(com.disney.wdpro.wayfinding.model.d dVar);
    }

    private void A0() {
        ViewGroup viewGroup = (ViewGroup) this.tabLayout.getChildAt(0);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = (int) (((double) displayMetrics.widthPixels) / 4.5d);
        com.disney.wdpro.wayfindingui.dataModels.d[] dVarArrM0 = M0();
        if (dVarArrM0.length > 4) {
            this.tabLayout.setTabMode(0);
        } else {
            this.tabLayout.setTabMode(1);
        }
        int i2 = -1;
        int i3 = 0;
        for (com.disney.wdpro.wayfindingui.dataModels.d dVar : dVarArrM0) {
            if (dVar != com.disney.wdpro.wayfindingui.dataModels.d.DEFAULT) {
                TabLayout.f fVarNewTab = this.tabLayout.newTab();
                View viewInflate = LayoutInflater.from(requireActivity()).inflate(r90.h.tab_item, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(r90.f.tab_icon);
                viewInflate.setClickable(false);
                fVarNewTab.q(viewInflate);
                fVarNewTab.u(dVar.name());
                this.tabLayout.addTab(fVarNewTab);
                if (dVarArrM0.length > 4) {
                    TabLayout tabLayout = this.tabLayout;
                    tabLayout.getTabAt(tabLayout.getTabCount() - 1).i.setMinimumWidth(i);
                }
                viewGroup.getChildAt(i3).setClickable(false);
                i3++;
                int iGenerateViewId = View.generateViewId();
                viewInflate.setId(iGenerateViewId);
                viewInflate.setAccessibilityTraversalAfter(i2);
                textView.setText(dVar.getIconResource());
                Context context = getContext();
                Objects.requireNonNull(context);
                textView.setTextColor(androidx.core.content.a.getColor(context, r90.c.light_gray));
                i2 = iGenerateViewId;
            }
        }
        if (com.disney.wdpro.wayfindingui.utils.s.g(this.alternativeRoutes)) {
            d1(false);
            Z0(false);
            b1(false);
        } else {
            boolean z = true;
            for (com.disney.wdpro.wayfinding.model.d dVar2 : this.alternativeRoutes) {
                final TabLayout.f fVarL0 = L0(com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(dVar2.m()));
                if (fVarL0 != null) {
                    viewGroup.getChildAt(fVarL0.h()).setClickable(true);
                    View viewF = fVarL0.f();
                    if (viewF != null) {
                        viewF.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.p
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                fVarL0.n();
                            }
                        });
                    }
                    z0(z, fVarL0, String.valueOf(y0(dVar2)));
                }
                z = false;
            }
            d1(true);
        }
        E0();
    }

    private void B0(com.disney.wdpro.wayfinding.model.d dVar) {
        FragmentManager fragmentManager = getFragmentManager();
        Objects.requireNonNull(fragmentManager);
        n0 n0VarR = fragmentManager.r();
        d1(true);
        if (this.selectionListener.l() == null) {
            d1(false);
            return;
        }
        if (this.selectionListener.isOnProperty() && this.selectionListener.N0()) {
            n0VarR.v(r90.f.fragment_preview_container, h.q0(dVar));
        } else {
            n0VarR.v(r90.f.fragment_preview_container, j.k0(dVar));
        }
        n0VarR.k();
    }

    private void D0(Facility facility) {
        this.wayfindingUIManager.d(Arrays.asList(facility.getId(), com.disney.wdpro.wayfindingui.utils.s.e(facility)));
    }

    private void E0() {
        b1(false);
        com.disney.wdpro.wayfinding.model.d dVar = this.selectedRoute;
        if (dVar == null || !dVar.m().equalsIgnoreCase(com.disney.wdpro.wayfindingui.dataModels.d.SKYLINER.getTravelTypeName())) {
            return;
        }
        List<String> listC = this.selectedRoute.c();
        this.facilityIdForSkylinerType = listC;
        if (listC.size() > 0) {
            this.wayfindingUIManager.g(this.facilityIdForSkylinerType, com.disney.wdpro.wayfinding.model.f.SKYLINER);
        }
    }

    private void F0() {
        ArrayList arrayListI = q1.i();
        for (com.disney.wdpro.wayfindingui.dataModels.d dVar : M0()) {
            ArrayList arrayListI2 = q1.i();
            List<com.disney.wdpro.wayfinding.model.d> list = this.alternativeRoutes;
            if (list != null) {
                for (com.disney.wdpro.wayfinding.model.d dVar2 : list) {
                    if (dVar2.m().equalsIgnoreCase(dVar.getTravelTypeName())) {
                        arrayListI2.add(dVar2);
                    }
                }
            }
            arrayListI2.sort(new Comparator() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.m
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return u.j0((com.disney.wdpro.wayfinding.model.d) obj, (com.disney.wdpro.wayfinding.model.d) obj2);
                }
            });
            if (!arrayListI2.isEmpty()) {
                arrayListI.add((com.disney.wdpro.wayfinding.model.d) arrayListI2.get(0));
            }
        }
        arrayListI.sort(new Comparator() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.n
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return this.a.R0((com.disney.wdpro.wayfinding.model.d) obj, (com.disney.wdpro.wayfinding.model.d) obj2);
            }
        });
        this.alternativeRoutes = arrayListI;
    }

    private void G0(final View view) {
        view.postDelayed(new Runnable() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.s
            @Override // java.lang.Runnable
            public final void run() {
                view.sendAccessibilityEvent(128);
            }
        }, 1000L);
    }

    private com.disney.wdpro.wayfinding.model.d K0(final int i) {
        if (com.disney.wdpro.wayfindingui.utils.s.g(this.alternativeRoutes)) {
            return null;
        }
        return (com.disney.wdpro.wayfinding.model.d) CollectionsKt.firstOrNull(this.alternativeRoutes, new Function1() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.t
            public final Object invoke(Object obj) {
                return this.a.S0(i, (com.disney.wdpro.wayfinding.model.d) obj);
            }
        });
    }

    private TabLayout.f L0(com.disney.wdpro.wayfindingui.dataModels.d dVar) {
        if (this.tabLayout == null) {
            return null;
        }
        for (int i = 0; i < this.tabLayout.getTabCount(); i++) {
            TabLayout.f tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null && tabAt.j() != null && tabAt.j().equals(dVar.name())) {
                return tabAt;
            }
        }
        return null;
    }

    private com.disney.wdpro.wayfindingui.dataModels.d[] M0() {
        boolean zIsSkylinerEnabled = this.liveConfigurations.isSkylinerEnabled(this.appVersionUtils);
        com.disney.wdpro.wayfindingui.dataModels.d[] dVarArrValues = com.disney.wdpro.wayfindingui.dataModels.d.values();
        if (zIsSkylinerEnabled) {
            return dVarArrValues;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < dVarArrValues.length - 1; i++) {
            com.disney.wdpro.wayfindingui.dataModels.d dVar = dVarArrValues[i];
            if (dVar != com.disney.wdpro.wayfindingui.dataModels.d.SKYLINER) {
                arrayList.add(dVar);
            }
        }
        return (com.disney.wdpro.wayfindingui.dataModels.d[]) arrayList.toArray(new com.disney.wdpro.wayfindingui.dataModels.d[0]);
    }

    private boolean Q0() {
        return (this.selectedRoute == null || this.selectionListener.e0() == null || this.selectionListener.l() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ int R0(com.disney.wdpro.wayfinding.model.d dVar, com.disney.wdpro.wayfinding.model.d dVar2) {
        return Long.compare(y0(dVar), y0(dVar2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean S0(int i, com.disney.wdpro.wayfinding.model.d dVar) {
        return Boolean.valueOf(dVar.m().equalsIgnoreCase(M0()[i].toString()) || (com.disney.wdpro.wayfinding.model.g.WALKING.toString().equalsIgnoreCase(dVar.m()) && i == 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(TabLayout.f fVar) {
        this.tabLayout.smoothScrollTo(fVar.h() * fVar.i.getMinimumWidth(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() {
        this.noRouteScreen.sendAccessibilityEvent(8);
    }

    public static u V0(List<com.disney.wdpro.wayfinding.model.d> list) {
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ALTERNATIVE_ROUTES, (Serializable) list);
        uVar.setArguments(bundle);
        return uVar;
    }

    private void X0() {
        final TabLayout.f fVarL0;
        List<com.disney.wdpro.wayfinding.model.d> list = this.alternativeRoutes;
        if (list == null || list.isEmpty() || (fVarL0 = L0(com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(this.alternativeRoutes.get(0).m()))) == null || fVarL0.f() == null || !fVarL0.f().isClickable()) {
            return;
        }
        z0(true, fVarL0, null);
        x0((String) fVarL0.j());
        fVarL0.n();
        if (fVarL0.h() >= 4) {
            this.tabLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T0(fVarL0);
                }
            }, 500L);
        }
        this.selectedRoute = K0(fVarL0.h());
        G0(fVarL0.f());
    }

    private void Y0(View view, String str, boolean z, boolean z2, int i, int i2, com.disney.wdpro.commons.utils.l lVar) {
        String glueTextAccessibilityName = com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(str).getGlueTextAccessibilityName(view.getContext(), lVar);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(glueTextAccessibilityName).f(lVar.c(view.getContext().getString(r90.i.cb_accessibility_tab)));
        if (z) {
            TextView textView = (TextView) view.findViewById(r90.f.tab_time_value);
            TextView textView2 = (TextView) view.findViewById(r90.f.tab_time_unit);
            dVar.m(textView.getText().toString());
            dVar.f(textView2.getText().toString());
        } else {
            dVar.m(lVar.c(view.getContext().getString(r90.i.cb_accessibility_tab_disabled)));
        }
        dVar.m(String.format(lVar.c(view.getContext().getString(r90.i.cb_accessibility_tab_selected_option)), Integer.valueOf(i + 1), Integer.valueOf(i2)));
        view.setContentDescription(dVar.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(TabLayout.f fVar) {
        this.facilityIdForSkylinerType = null;
        b1(false);
        this.selectedRoute = K0(fVar.h());
        if (Q0()) {
            Object objJ = fVar.j();
            Objects.requireNonNull(objJ);
            x0(objJ.toString());
            z0(true, fVar, "");
            this.mapCTA.setClickable(true);
            B0(this.selectedRoute);
            w0();
            com.disney.wdpro.wayfindingui.utils.a.k(((com.disney.wdpro.commons.f) this).analyticsHelper, this.selectedRoute, this.selectionListener.e0(), this.selectionListener.l(), "ChangeRouteType");
        } else {
            d1(false);
        }
        e1();
        E0();
    }

    private void d1(boolean z) {
        this.mapCTA.setVisibility(z ? 0 : 8);
        this.fragmentPreviewContainer.setVisibility(z ? 0 : 8);
        this.noRouteScreen.setVisibility(z ? 8 : 0);
        if (z) {
            this.tabLayout.setSelectedTabIndicatorColor(androidx.core.content.a.getColor(requireActivity(), r90.c.disney_blue));
        } else {
            this.tabLayout.setSelectedTabIndicatorColor(androidx.core.content.a.getColor(requireActivity(), r90.c.transparent_white));
            this.noRouteScreen.postDelayed(new Runnable() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.U0();
                }
            }, 1000L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    private void e1() {
        u uVar;
        int tabCount = this.tabLayout.getTabCount();
        int i = 0;
        while (i < tabCount) {
            TabLayout.f tabAt = this.tabLayout.getTabAt(i);
            if (tabAt != null) {
                View viewF = tabAt.f();
                Object objJ = tabAt.j();
                if (viewF == null || objJ == null) {
                    uVar = this;
                } else {
                    uVar = this;
                    uVar.Y0(viewF, objJ.toString().toLowerCase(), viewF.isClickable(), tabAt.l(), i, tabCount, this.glueTextUtil);
                }
            } else {
                uVar = this;
            }
            i++;
            this = uVar;
        }
    }

    public static /* synthetic */ int j0(com.disney.wdpro.wayfinding.model.d dVar, com.disney.wdpro.wayfinding.model.d dVar2) {
        return (int) (dVar.f() - dVar2.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        if (this.selectedRoute != null) {
            if (this.selectionListener.isOnProperty() && com.disney.wdpro.wayfindingui.dataModels.d.isWalkingType(this.selectedRoute) && this.selectionListener.N0()) {
                this.selectionListener.c0(this.selectedRoute);
            } else {
                this.selectionListener.s(this.selectedRoute);
            }
        }
    }

    private void v0() {
        Z0(false);
        if (this.selectionListener.isOnProperty() && Q0()) {
            int iE = com.disney.wdpro.wayfindingui.utils.f.e(com.disney.wdpro.wayfindingui.utils.f.d(com.disney.wdpro.commons.x.v().getTime(), this.selectedRoute), this.schedulesFacility, this.facilityWaitTimes, this.time);
            String strN = com.disney.wdpro.wayfindingui.utils.f.n(requireActivity(), com.disney.wdpro.commons.x.v().getTime(), this.selectedRoute, iE, this.schedulesFacility, this.time, this.glueTextUtil);
            if (com.google.common.base.y.b(strN)) {
                return;
            }
            com.disney.wdpro.wayfindingui.utils.a.c(((com.disney.wdpro.commons.f) this).analyticsHelper, iE, strN, this.selectionListener.e0(), this.selectionListener.l());
            com.disney.wdpro.wayfindingui.utils.s.i(this.destinationAlertHeader, strN);
            Z0(true);
        }
    }

    private void w0() {
        List<Schedule> list = this.schedulesFacility;
        boolean z = list == null || list.isEmpty();
        if (com.disney.wdpro.wayfindingui.utils.s.g(this.alternativeRoutes) || z) {
            return;
        }
        v0();
    }

    private void x0(String str) {
        if (com.disney.wdpro.wayfindingui.dataModels.d.WALKING == com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(str)) {
            if (P0()) {
                Z0(false);
                b1(false);
            }
            if (this.selectionListener.isOnProperty() && this.selectionListener.N0()) {
                this.mapCTA.setText(this.glueTextUtil.c(getString(r90.i.cb_selection_route_button_walking_dynamic)));
            } else {
                this.mapCTA.setText(this.glueTextUtil.c(getString(r90.i.cb_selection_route_button_walking_static)));
            }
        } else {
            this.mapCTA.setText(this.glueTextUtil.c(getString(r90.i.cb_selection_route_button_transit_static)));
        }
        Button button = this.mapCTA;
        button.setContentDescription(button.getText());
    }

    private long y0(com.disney.wdpro.wayfinding.model.d dVar) {
        long jF = dVar.f();
        Iterator<com.disney.wdpro.wayfinding.model.e> it = dVar.o().iterator();
        while (it.hasNext()) {
            jF += (long) requireActivity().getResources().getInteger(com.disney.wdpro.wayfindingui.dataModels.d.getTravelType(it.next().n().name()).getTransportationFrequency());
        }
        return jF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(boolean z, TabLayout.f fVar, String str) {
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        if (fVar != null) {
            int color = androidx.core.content.a.getColor(rVarRequireActivity, r90.c.dark_blue_icon_tapped);
            int color2 = androidx.core.content.a.getColor(rVarRequireActivity, r90.c.disney_blue);
            View viewF = fVar.f();
            if (viewF != null) {
                TextView textView = (TextView) viewF.findViewById(r90.f.tab_time_value);
                textView.setTextColor(z ? color : color2);
                ((TextView) viewF.findViewById(r90.f.tab_icon)).setTextColor(z ? color : color2);
                TextView textView2 = (TextView) viewF.findViewById(r90.f.tab_time_unit);
                if (!z) {
                    color = color2;
                }
                textView2.setTextColor(color);
                if (com.google.common.base.y.b(str)) {
                    return;
                }
                viewF.findViewById(r90.f.tab_time_unit).setVisibility(0);
                textView.setText(str);
                viewF.setClickable(true);
            }
        }
    }

    @Subscribe
    public void C0(com.disney.wdpro.wayfindingui.manager.c.e eVar) {
        String strZ;
        if (!eVar.b() || (strZ = com.disney.wdpro.wayfindingui.utils.f.z(getContext(), eVar.a(), eVar.transportType, this.facilityIdForSkylinerType, this.glueTextUtil)) == null) {
            return;
        }
        if (this.facilityStatusMessage == null) {
            this.facilityStatusMessage = t1.t();
        }
        this.facilityStatusMessage.put(eVar.transportType, strZ);
        b1(true);
    }

    public void O0(boolean z) {
        ViewGroup viewGroup = this.mapGradient;
        if (viewGroup != null) {
            if (z && !this.mapIsGrey) {
                viewGroup.startAnimation(this.fadeOutAnimation);
            } else if (!z && this.mapIsGrey) {
                viewGroup.startAnimation(this.fadeInAnimation);
            }
        }
        this.mapIsGrey = z;
    }

    public boolean P0() {
        return this.noticeIsShown;
    }

    @Subscribe
    public void W0(com.disney.wdpro.wayfindingui.manager.c.h hVar) {
        final Facility facilityL;
        if (!hVar.b() || (facilityL = this.selectionListener.l()) == null) {
            return;
        }
        this.schedulesFacility = com.disney.wdpro.wayfindingui.utils.n.a(hVar.a(), facilityL.getId());
        this.facilityWaitTimes = (List) hVar.e().n().stream().filter(new Predicate() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.l
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WaitTimeInfo) obj).getFacilityId().equals(facilityL.getId());
            }
        }).collect(Collectors.toList());
        if (this.tabLayout != null) {
            v0();
        }
    }

    public void Z0(boolean z) {
        ViewGroup viewGroup = this.destinationAlertHeader;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
            this.noticeIsShown = z;
        }
    }

    public void a1(boolean z) {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout != null) {
            tabLayout.setVisibility(z ? 0 : 8);
        }
    }

    public void b1(boolean z) {
        Map<com.disney.wdpro.wayfinding.model.f, String> map;
        if (this.facilityStatusHeader != null) {
            TabLayout tabLayout = this.tabLayout;
            Object objJ = tabLayout.getTabAt(tabLayout.getSelectedTabPosition()).j();
            if (z && objJ != null && (map = this.facilityStatusMessage) != null && map.containsKey(com.disney.wdpro.wayfinding.model.f.getTransportType(objJ.toString()))) {
                String str = this.facilityStatusMessage.get(com.disney.wdpro.wayfinding.model.f.getTransportType(objJ.toString()));
                com.disney.wdpro.wayfindingui.utils.a.c(((com.disney.wdpro.commons.f) this).analyticsHelper, r90.i.cb_operating_hours_closed, str, this.selectionListener.e0(), this.selectionListener.l());
                com.disney.wdpro.wayfindingui.utils.s.i(this.facilityStatusHeader, str);
            }
            this.facilityStatusHeader.setVisibility(z ? 0 : 8);
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return androidx.camera.core.i.a(this.rootView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        this.selectionListener = (b) context;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.alternativeRoutes = (List) bundle.getSerializable(ALTERNATIVE_ROUTES);
            this.selectedRoute = (com.disney.wdpro.wayfinding.model.d) bundle.getSerializable("selectedRoute");
        } else if (arguments != null && !arguments.isEmpty()) {
            this.alternativeRoutes = (List) arguments.getSerializable(ALTERNATIVE_ROUTES);
            F0();
            if (this.selectionListener.l() != null && !com.disney.wdpro.wayfindingui.utils.s.g(this.alternativeRoutes)) {
                D0(this.selectionListener.l());
            }
        }
        if (this.fadeInAnimation == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 1.0f);
            this.fadeInAnimation = alphaAnimation;
            alphaAnimation.setFillAfter(true);
            this.fadeInAnimation.setDuration(300L);
            this.fadeInAnimation.setInterpolator(new AccelerateInterpolator());
        }
        if (this.fadeOutAnimation == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.5f);
            this.fadeOutAnimation = alphaAnimation2;
            alphaAnimation2.setFillAfter(true);
            this.fadeOutAnimation.setDuration(300L);
            this.fadeOutAnimation.setInterpolator(new AccelerateInterpolator());
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(r90.h.fragment_route_selection, viewGroup, false);
        this.mapCTA = (Button) viewInflate.findViewById(r90.f.route_selection_button);
        this.mapGradient = (ViewGroup) viewInflate.findViewById(r90.f.map_gradient);
        this.fragmentPreviewContainer = viewInflate.findViewById(r90.f.fragment_preview_container);
        this.noRouteScreen = viewInflate.findViewById(r90.f.no_route_screen);
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(r90.f.alert_header_destination);
        this.destinationAlertHeader = viewGroup2;
        viewGroup2.findViewById(r90.f.dismiss_icon).setVisibility(8);
        this.destinationAlertHeader.findViewById(r90.f.dismiss_icon).setContentDescription(this.glueTextUtil.c(getString(r90.i.cb_accessibility_dismiss)));
        ViewGroup viewGroup3 = (ViewGroup) viewInflate.findViewById(r90.f.alert_header_facility_status);
        this.facilityStatusHeader = viewGroup3;
        viewGroup3.findViewById(r90.f.dismiss_icon).setVisibility(8);
        this.facilityStatusHeader.findViewById(r90.f.dismiss_icon).setContentDescription(this.glueTextUtil.c(getString(r90.i.cb_accessibility_dismiss)));
        com.disney.wdpro.wayfindingui.utils.s.c(this.destinationAlertHeader);
        com.disney.wdpro.wayfindingui.utils.s.c(this.facilityStatusHeader);
        this.tabLayout = (TabLayout) viewInflate.findViewById(r90.f.tabs);
        A0();
        X0();
        e1();
        E0();
        w0();
        this.tabLayout.addOnTabSelectedListener((TabLayout.d) new a());
        this.mapCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.wayfindingui.ui.fragments.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$onCreateView$0(view);
            }
        });
        if (!Q0()) {
            d1(false);
            return viewInflate;
        }
        com.disney.wdpro.wayfindingui.utils.a.r(((com.disney.wdpro.commons.f) this).analyticsHelper, this.selectedRoute, this.alternativeRoutes.size(), this.selectionListener.e0(), this.selectionListener.l(), "Map", getClass().getSimpleName());
        B0(this.selectedRoute);
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        a1(true);
        O0(false);
        w0();
        E0();
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putSerializable(ALTERNATIVE_ROUTES, (Serializable) this.alternativeRoutes);
        bundle.putSerializable("selectedRoute", this.selectedRoute);
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.rootView = view;
    }
}
