package ot;

import android.R;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ls.f2;
import ls.g2;
import ls.j2;
import ls.l2;
import ls.n2;
import qt.i0;
import s70.b0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class k extends com.disney.wdpro.commons.f implements ms.u, b0 {

    @Inject
    protected y0 facilityConfig;
    private boolean fromFPFlow;

    @Inject
    protected bp.l glueTextUtil;
    private RecyclerView hoursViewRecycler;

    @Inject
    protected pt.a parkHoursAdapter;
    private VistaRadialLoader parkHoursLoader;
    private View parkHoursLoaderContainer;
    private p2 parkHoursViewModel;

    @Inject
    protected x time;

    @Inject
    u1.c viewModelFactory;

    public static /* synthetic */ Unit p2() {
        return null;
    }

    public static /* synthetic */ Unit q2() {
        return null;
    }

    private void s2(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.cb_today_loader));
        this.parkHoursLoader.q(new r80.g("genie_loader.json", new r80.i(strC, strC, Integer.valueOf(f2.black)), r80.h.LARGE, r80.f.STACKED, r80.d.LOTTIE, new Function0() { // from class: ot.i
            public final Object invoke() {
                return k.q2();
            }
        }, new Function0() { // from class: ot.j
            public final Object invoke() {
                return k.p2();
            }
        }), new r80.a("ParkHoursTab", getClass().getSimpleName(), qm.r.c.SHIELD, qm.r.b.FULL, Collections.EMPTY_MAP));
        this.parkHoursLoader.B();
    }

    private void t2() {
        manage(this.parkHoursViewModel.Z()).observe(getViewLifecycleOwner(), new s0() { // from class: ot.h
            public final void onChanged(Object obj) {
                this.a.u2((i0.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u2(i0.a aVar) {
        this.parkHoursAdapter.M();
        if (aVar.isSuccess()) {
            this.parkHoursAdapter.J(aVar.a());
            this.parkHoursAdapter.L(aVar.c());
            this.parkHoursAdapter.K(aVar.b());
            this.parkHoursAdapter.N();
        }
        this.parkHoursLoaderContainer.setVisibility(8);
        this.parkHoursLoader.stop();
    }

    private void v2(View view) {
        int paddingTop = view.getPaddingTop() + ((int) getResources().getDimension(g2.arrow_down_height));
        TypedValue typedValue = new TypedValue();
        requireActivity().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
        view.setPadding(0, paddingTop + TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()), 0, 0);
    }

    @Override // ms.u
    public String L1() {
        return "content/parkhours";
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return Collections.singletonList(this.hoursViewRecycler);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p2 p2Var = (p2) v1.d(getActivity(), this.viewModelFactory).a(p2.class);
        this.parkHoursViewModel = p2Var;
        this.parkHoursAdapter.O(p2Var);
        this.parkHoursViewModel.e0(getArguments());
        Boolean bool = (Boolean) this.parkHoursViewModel.V().getValue();
        if (bool != null) {
            this.fromFPFlow = bool.booleanValue();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(l2.fragment_park_hours, viewGroup, false);
        this.parkHoursLoaderContainer = viewInflate.findViewById(j2.park_hours_loader_container);
        this.parkHoursLoader = viewInflate.findViewById(j2.park_hours_loader);
        s2(viewGroup);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.park_hours_recycler);
        this.hoursViewRecycler = recyclerViewFindViewById;
        recyclerViewFindViewById.s(new com.disney.wdpro.support.widget.i(requireActivity(), 0, 16));
        this.hoursViewRecycler.setAdapter(this.parkHoursAdapter);
        this.hoursViewRecycler.setLayoutManager(new LinearLayoutManager(requireActivity()));
        if (this.fromFPFlow) {
            v2(viewInflate);
            this.fromFPFlow = false;
        }
        t2();
        return viewInflate;
    }
}
