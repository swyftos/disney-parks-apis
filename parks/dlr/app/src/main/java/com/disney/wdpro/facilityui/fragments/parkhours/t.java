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
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.manager.j0;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.viewmodels.p2;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import yn.c0;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class t extends com.disney.wdpro.commons.f implements com.disney.wdpro.facilityui.activities.u, b0 {
    private static final String PAGE_NAME = "content/timesguide";

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected com.disney.wdpro.facilityui.manager.n facilityManager;
    private ro.q filter;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private p2 parkHoursViewModel;

    @Inject
    protected c0 schedulesRepository;

    @Inject
    protected x time;

    @Inject
    protected com.disney.wdpro.facilityui.fragments.parkhours.adapters.b todayAdapter;
    private VistaRadialLoader todayLoader;
    private View todayLoaderContainer;
    private RecyclerView todayRecyclerView;

    @Inject
    u1.c viewModelFactory;

    public static /* synthetic */ Unit R() {
        return null;
    }

    public static /* synthetic */ void S(Void r0) {
    }

    public static /* synthetic */ Unit U() {
        return null;
    }

    private void V(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.cb_today_loader));
        this.todayLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strC, strC, Integer.valueOf(f2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.r
            public final Object invoke() {
                return t.R();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.s
            public final Object invoke() {
                return t.U();
            }
        }), new com.disney.wdpro.support.radial_spinner.a("TodayTab", getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, Collections.EMPTY_MAP));
        this.todayLoader.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(j0.b bVar) {
        this.todayAdapter.P();
        if (bVar.isSuccess()) {
            com.disney.wdpro.facilityui.fragments.parkhours.adapters.b bVar2 = this.todayAdapter;
            ro.q qVar = this.filter;
            bVar2.S(bVar, (qVar == null || qVar.b()) ? false : true);
        } else {
            this.todayAdapter.R();
        }
        Z();
    }

    private void Z() {
        this.todayLoaderContainer.setVisibility(8);
        this.todayLoader.stop();
        this.todayRecyclerView.setVisibility(0);
    }

    @Override // com.disney.wdpro.facilityui.activities.u
    public String I() {
        return PAGE_NAME;
    }

    public void a0(ro.q qVar) {
        this.filter = qVar;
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
        this.todayAdapter.T(this.parkHoursViewModel);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(l2.fragment_park_info_today, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.today_list);
        this.todayRecyclerView = recyclerViewFindViewById;
        r0.z0(recyclerViewFindViewById, true);
        this.todayLoaderContainer = viewInflate.findViewById(j2.today_loader_container);
        this.todayLoader = viewInflate.findViewById(j2.today_loader);
        V(viewGroup);
        this.todayRecyclerView.setAdapter(this.todayAdapter);
        this.todayRecyclerView.setLayoutManager(new LinearLayoutManager(requireActivity()));
        this.todayRecyclerView.addItemDecoration(new com.disney.wdpro.support.sticky_header.e());
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        this.parkHoursViewModel.R().call();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        manage(this.parkHoursViewModel.Q()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.o
            public final void onChanged(Object obj) {
                t.S((Void) obj);
            }
        });
        manage(this.parkHoursViewModel.P()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.p
            public final void onChanged(Object obj) {
                this.a.X((j0.b) obj);
            }
        });
        manage(this.parkHoursViewModel.J()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.q
            public final void onChanged(Object obj) {
                this.a.a0((ro.q) obj);
            }
        });
    }
}
