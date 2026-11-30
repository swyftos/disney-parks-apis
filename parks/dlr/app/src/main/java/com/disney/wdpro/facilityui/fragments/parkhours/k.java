package com.disney.wdpro.facilityui.fragments.parkhours;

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
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.g2;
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

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class k extends com.disney.wdpro.commons.f implements com.disney.wdpro.facilityui.activities.u, b0 {
    public static final String KEY_FROM_FP_FLOW = "listDisabled";
    public static final String KEY_SELECTED_DATE = "selectedDate";
    private static final int PADDING_RIGHT = 16;
    private static final String PAGE_NAME = "content/parkhours";

    @Inject
    protected y0 facilityConfig;
    private boolean fromFPFlow;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private RecyclerView hoursViewRecycler;

    @Inject
    protected com.disney.wdpro.facilityui.fragments.parkhours.adapters.a parkHoursAdapter;
    private VistaRadialLoader parkHoursLoader;
    private View parkHoursLoaderContainer;
    private p2 parkHoursViewModel;

    @Inject
    protected x time;

    @Inject
    u1.c viewModelFactory;

    public static /* synthetic */ Unit R() {
        return null;
    }

    public static /* synthetic */ Unit S() {
        return null;
    }

    private void U(ViewGroup viewGroup) {
        String strC = this.glueTextUtil.c(viewGroup.getContext().getResources().getString(n2.cb_today_loader));
        this.parkHoursLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strC, strC, Integer.valueOf(f2.black)), com.disney.wdpro.support.radial_spinner.h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.i
            public final Object invoke() {
                return k.S();
            }
        }, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.j
            public final Object invoke() {
                return k.R();
            }
        }), new com.disney.wdpro.support.radial_spinner.a("ParkHoursTab", getClass().getSimpleName(), com.disney.wdpro.analytics.t.c.SHIELD, com.disney.wdpro.analytics.t.b.FULL, Collections.EMPTY_MAP));
        this.parkHoursLoader.u();
    }

    private void V() {
        manage(this.parkHoursViewModel.M()).observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.facilityui.fragments.parkhours.h
            public final void onChanged(Object obj) {
                this.a.X((j0.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(j0.a aVar) {
        this.parkHoursAdapter.L();
        if (aVar.isSuccess()) {
            this.parkHoursAdapter.I(aVar.a());
            this.parkHoursAdapter.K(aVar.c());
            this.parkHoursAdapter.J(aVar.b());
            this.parkHoursAdapter.M();
        }
        this.parkHoursLoaderContainer.setVisibility(8);
        this.parkHoursLoader.stop();
    }

    private void Z(View view) {
        int paddingTop = view.getPaddingTop() + ((int) getResources().getDimension(g2.arrow_down_height));
        TypedValue typedValue = new TypedValue();
        requireActivity().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
        view.setPadding(0, paddingTop + TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()), 0, 0);
    }

    @Override // com.disney.wdpro.facilityui.activities.u
    public String I() {
        return PAGE_NAME;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public List<View> getInsetTargetViews() {
        return Collections.singletonList(this.hoursViewRecycler);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p2 p2Var = (p2) v1.f(getActivity(), this.viewModelFactory).a(p2.class);
        this.parkHoursViewModel = p2Var;
        this.parkHoursAdapter.N(p2Var);
        this.parkHoursViewModel.S(getArguments());
        Boolean bool = (Boolean) this.parkHoursViewModel.I().getValue();
        if (bool != null) {
            this.fromFPFlow = bool.booleanValue();
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(l2.fragment_park_hours, viewGroup, false);
        this.parkHoursLoaderContainer = viewInflate.findViewById(j2.park_hours_loader_container);
        this.parkHoursLoader = viewInflate.findViewById(j2.park_hours_loader);
        U(viewGroup);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.park_hours_recycler);
        this.hoursViewRecycler = recyclerViewFindViewById;
        recyclerViewFindViewById.addItemDecoration(new com.disney.wdpro.support.widget.i(requireActivity(), 0, 16));
        this.hoursViewRecycler.setAdapter(this.parkHoursAdapter);
        this.hoursViewRecycler.setLayoutManager(new LinearLayoutManager(requireActivity()));
        if (this.fromFPFlow) {
            Z(viewInflate);
            this.fromFPFlow = false;
        }
        V();
        return viewInflate;
    }
}
