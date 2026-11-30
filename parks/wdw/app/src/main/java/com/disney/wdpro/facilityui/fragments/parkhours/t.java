package com.disney.wdpro.facilityui.fragments.parkhours;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.activities.v;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.manager.p0;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oo.e0;

/* JADX INFO: loaded from: classes3.dex */
public class t extends com.disney.wdpro.commons.f implements v, b0 {
    private static final String PAGE_NAME = "content/timesguide";

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected com.disney.wdpro.facilityui.manager.p facilityManager;
    private gp.q filter;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private p2 parkHoursViewModel;

    @Inject
    protected e0 schedulesRepository;

    @Inject
    protected x time;

    @Inject
    protected com.disney.wdpro.facilityui.fragments.parkhours.adapters.b todayAdapter;
    private VistaRadialLoader todayLoader;
    private View todayLoaderContainer;
    private RecyclerView todayRecyclerView;

    @Inject
    u1.c viewModelFactory;

    public static /* synthetic */ Unit h0() {
        return null;
    }

    public static /* synthetic */ void j0(Void r0) {
    }

    public static /* synthetic */ Unit l0() {
        return null;
    }

    private void m0(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(o2.cb_today_loader));
        this.todayLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strC, strC, Integer.valueOf(g2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.r
            public final Object invoke() {
                return t.h0();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.s
            public final Object invoke() {
                return t.l0();
            }
        }), new com.disney.wdpro.support.radial_spinner.a("TodayTab", getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, Collections.EMPTY_MAP));
        this.todayLoader.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(p0.b bVar) {
        this.todayAdapter.i0();
        if (bVar.isSuccess()) {
            com.disney.wdpro.facilityui.fragments.parkhours.adapters.b bVar2 = this.todayAdapter;
            gp.q qVar = this.filter;
            bVar2.l0(bVar, (qVar == null || qVar.b()) ? false : true);
        } else {
            this.todayAdapter.k0();
        }
        p0();
    }

    private void p0() {
        this.todayLoaderContainer.setVisibility(8);
        this.todayLoader.stop();
        this.todayRecyclerView.setVisibility(0);
    }

    @Override // com.disney.wdpro.facilityui.activities.v
    public String X() {
        return PAGE_NAME;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return Collections.singletonList(this.todayRecyclerView);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p2 p2Var = (p2) v1.f(requireActivity(), this.viewModelFactory).a(p2.class);
        this.parkHoursViewModel = p2Var;
        p2Var.E();
        this.todayAdapter.m0(this.parkHoursViewModel);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(m2.fragment_park_info_today, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(k2.today_list);
        this.todayRecyclerView = recyclerViewFindViewById;
        r0.z0(recyclerViewFindViewById, true);
        this.todayLoaderContainer = viewInflate.findViewById(k2.today_loader_container);
        this.todayLoader = viewInflate.findViewById(k2.today_loader);
        m0(viewGroup);
        this.todayRecyclerView.setAdapter(this.todayAdapter);
        this.todayRecyclerView.setLayoutManager(new LinearLayoutManager(requireActivity()));
        this.todayRecyclerView.addItemDecoration(new com.disney.wdpro.support.sticky_header.e());
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        this.parkHoursViewModel.Q().call();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        manage(this.parkHoursViewModel.P()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.o
            public final void onChanged(Object obj) {
                t.j0((Void) obj);
            }
        });
        manage(this.parkHoursViewModel.O()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.p
            public final void onChanged(Object obj) {
                this.a.o0((p0.b) obj);
            }
        });
        manage(this.parkHoursViewModel.J()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.q
            public final void onChanged(Object obj) {
                this.a.q0((gp.q) obj);
            }
        });
    }

    public void q0(gp.q qVar) {
        this.filter = qVar;
    }
}
