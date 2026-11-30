package ot;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.q0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import iu.p2;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import js.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ls.f2;
import ls.j2;
import ls.l2;
import ls.n2;
import qt.i0;
import s70.b0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class t extends com.disney.wdpro.commons.f implements ms.u, b0 {

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected qt.m facilityManager;
    private au.q filter;

    @Inject
    protected bp.l glueTextUtil;
    private p2 parkHoursViewModel;

    @Inject
    protected d0 schedulesRepository;

    @Inject
    protected x time;

    @Inject
    protected pt.b todayAdapter;
    private VistaRadialLoader todayLoader;
    private View todayLoaderContainer;
    private RecyclerView todayRecyclerView;

    @Inject
    u1.c viewModelFactory;

    public static /* synthetic */ Unit p2() {
        return null;
    }

    public static /* synthetic */ void q2(Void r0) {
    }

    public static /* synthetic */ Unit s2() {
        return null;
    }

    private void t2(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.cb_today_loader));
        this.todayLoader.q(new r80.g("genie_loader.json", new r80.i(strC, strC, Integer.valueOf(f2.black)), r80.h.LARGE, r80.f.STACKED, r80.d.LOTTIE, new Function0() { // from class: ot.r
            public final Object invoke() {
                return t.p2();
            }
        }, new Function0() { // from class: ot.s
            public final Object invoke() {
                return t.s2();
            }
        }), new r80.a("TodayTab", getClass().getSimpleName(), qm.r.c.SHIELD, qm.r.b.FULL, Collections.EMPTY_MAP));
        this.todayLoader.B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u2(i0.b bVar) {
        this.todayAdapter.P();
        if (bVar.isSuccess()) {
            pt.b bVar2 = this.todayAdapter;
            au.q qVar = this.filter;
            bVar2.S(bVar, (qVar == null || qVar.a()) ? false : true);
        } else {
            this.todayAdapter.R();
        }
        v2();
    }

    private void v2() {
        this.todayLoaderContainer.setVisibility(8);
        this.todayLoader.stop();
        this.todayRecyclerView.setVisibility(0);
    }

    @Override // ms.u
    public String L1() {
        return "content/timesguide";
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return Collections.singletonList(this.todayRecyclerView);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p2 p2Var = (p2) v1.d(requireActivity(), this.viewModelFactory).a(p2.class);
        this.parkHoursViewModel = p2Var;
        p2Var.R();
        this.todayAdapter.T(this.parkHoursViewModel);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(l2.fragment_park_info_today, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.today_list);
        this.todayRecyclerView = recyclerViewFindViewById;
        q0.x0(recyclerViewFindViewById, true);
        this.todayLoaderContainer = viewInflate.findViewById(j2.today_loader_container);
        this.todayLoader = viewInflate.findViewById(j2.today_loader);
        t2(viewGroup);
        this.todayRecyclerView.setAdapter(this.todayAdapter);
        this.todayRecyclerView.setLayoutManager(new LinearLayoutManager(requireActivity()));
        this.todayRecyclerView.s(new u80.e());
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        this.parkHoursViewModel.d0().call();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        manage(this.parkHoursViewModel.c0()).observe(getViewLifecycleOwner(), new s0() { // from class: ot.o
            public final void onChanged(Object obj) {
                t.q2((Void) obj);
            }
        });
        manage(this.parkHoursViewModel.b0()).observe(getViewLifecycleOwner(), new s0() { // from class: ot.p
            public final void onChanged(Object obj) {
                this.a.u2((i0.b) obj);
            }
        });
        manage(this.parkHoursViewModel.W()).observe(getViewLifecycleOwner(), new s0() { // from class: ot.q
            public final void onChanged(Object obj) {
                this.a.w2((au.q) obj);
            }
        });
    }

    public void w2(au.q qVar) {
        this.filter = qVar;
    }
}
