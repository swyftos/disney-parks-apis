package com.disney.wdpro.facilityui.maps;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.business.v;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.support.views.g0;
import com.google.common.collect.a1;
import com.google.common.collect.t1;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import gp.b0;
import gp.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class d extends androidx.fragment.app.l implements TraceFieldInterface {
    public static final String ANCESTORS = "ancestors";
    public static final String CLOSE_FACILITIES = "closeFacilities";
    public static final String FACILITY_FILTER = "facilityFilter";
    private static final int MARGIN_LINE_DIVIDER = 16;
    public Trace _nr_trace;

    @Inject
    protected com.disney.wdpro.analytics.k analyticsHelper;
    private boolean canNavigateToDetails;
    private InterfaceC0021d dismissListener;

    @Inject
    protected com.disney.wdpro.facilityui.manager.k facetCategoryConfig;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected com.disney.wdpro.facilityui.fragments.finder.d facilityDetailNavigationProvider;
    private gp.q facilityFilter;

    @Inject
    protected u facilityLocationRule;

    @Inject
    protected v facilityStatusRule;
    private com.disney.wdpro.facilityui.adapters.e finderListAdapter;
    private c finderListener;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;
    private RecyclerView infoWindowList;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private bn.b navigator;

    @Inject
    protected List<b0> properties;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;

    @Inject
    protected y sorter;

    @Inject
    protected x time;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    class a implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View val$view;

        a(View view) {
            this.val$view = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int height = 0;
            for (int i = 0; i < Math.min(d.this.infoWindowList.getChildCount(), 5); i++) {
                height += d.this.infoWindowList.getChildAt(i).getHeight();
            }
            if (this.val$view.getHeight() < height) {
                return true;
            }
            ViewGroup.LayoutParams layoutParams = this.val$view.getLayoutParams();
            layoutParams.height = height;
            this.val$view.setLayoutParams(layoutParams);
            this.val$view.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    class b implements g0.b {
        b() {
        }

        public void a(View view, int i) {
            gp.x xVar = d.this.finderListAdapter.g0().get(i);
            d.this.analyticsHelper.e("OpenPinStackDetail", new Map.Entry[]{qo.f.a(), t1.m(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, xVar.getName()), t1.m("entity.type", xVar.getBuildingFacilityType().name()), t1.m(OlciAnalyticsUtils.ONE_SOURCE_ID_KEY, xVar.getId().split(";")[0]), t1.m("view.type", "Map")});
            if (d.this.finderListener != null) {
                d.this.finderListener.f("OpenPinStackDetail", xVar);
                if (d.this.canNavigateToDetails) {
                    d.this.finderListener.a(xVar);
                    return;
                }
                return;
            }
            d dVar = d.this;
            IntentNavigationEntry intentNavigationEntryB = dVar.facilityDetailNavigationProvider.b(dVar.requireActivity(), xVar, false, d.this.facilityFilter, 2, xVar.getName(), true, null, null, null);
            if (d.this.canNavigateToDetails) {
                d.this.navigator.navigate((String) null, intentNavigationEntryB);
            }
        }
    }

    public interface c {
        void a(gp.x xVar);

        void b();

        void c();

        void f(String str, gp.x xVar);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.d$d, reason: collision with other inner class name */
    public interface InterfaceC0021d {
        void onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d p0(com.google.common.collect.y0<gp.x> y0Var, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar, a1<String, gp.x> a1Var, gp.q qVar, boolean z) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putSerializable(ANCESTORS, a1Var);
        bundle.putSerializable(CLOSE_FACILITIES, y0Var);
        bundle.putSerializable(FACILITY_FILTER, qVar);
        dVar.setArguments(bundle);
        dVar.waitTimesEvent = iVar;
        dVar.schedulesEvent = gVar;
        dVar.canNavigateToDetails = z;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super/*androidx.fragment.app.Fragment*/.onAttach(activity);
        this.finderListener = activity instanceof c ? (c) activity : null;
        this.navigator = activity instanceof bn.b ? (bn.b) activity : null;
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("FinderInfoWindowDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderInfoWindowDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderInfoWindowDialogFragment#onCreate", (ArrayList) null);
        }
        ((com.disney.wdpro.facilityui.b) requireActivity().getApplication()).q().d(this);
        super.onCreate(bundle);
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(m2.fragment_finder_info_window_dialog, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(k2.info_window_list);
        this.infoWindowList = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(viewInflate.getContext(), 1, false));
        this.infoWindowList.addItemDecoration(new com.disney.wdpro.support.widget.i(requireActivity(), 16, 16));
        if (getArguments() != null) {
            a1<String, gp.x> a1VarE = a1.e((Map) getArguments().getSerializable(ANCESTORS));
            this.finderListAdapter = new com.disney.wdpro.facilityui.adapters.e(getContext(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, this.liveConfigurations, this.glueTextUtil);
            List<gp.x> listSort = this.sorter.sort((List) getArguments().getSerializable(CLOSE_FACILITIES));
            this.facilityFilter = (gp.q) getArguments().getSerializable(FACILITY_FILTER);
            this.finderListAdapter.n0(listSort, a1VarE);
            this.finderListAdapter.r0(this.waitTimesEvent);
            this.finderListAdapter.q0(this.schedulesEvent);
            this.infoWindowList.setAdapter(this.finderListAdapter);
            viewInflate.getViewTreeObserver().addOnPreDrawListener(new a(viewInflate));
            this.infoWindowList.addOnItemTouchListener(new g0(requireActivity(), new b()));
        }
        getDialog().getWindow().requestFeature(1);
        getDialog().getWindow().setDimAmount(0.0f);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onDetach() {
        super.onDetach();
        this.dismissListener = null;
        this.finderListener = null;
        this.waitTimesEvent = null;
        this.schedulesEvent = null;
    }

    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        c cVar = this.finderListener;
        if (cVar != null) {
            cVar.c();
        }
        InterfaceC0021d interfaceC0021d = this.dismissListener;
        if (interfaceC0021d != null) {
            interfaceC0021d.onDismiss();
        }
    }

    public void onStart() {
        super.onStart();
        c cVar = this.finderListener;
        if (cVar != null) {
            cVar.b();
        }
    }

    protected void onStop() {
        super.onStop();
    }

    public void q0(InterfaceC0021d interfaceC0021d) {
        this.dismissListener = interfaceC0021d;
    }

    public void r0(com.disney.wdpro.facilityui.event.g gVar) {
        com.disney.wdpro.facilityui.adapters.e eVar = this.finderListAdapter;
        if (eVar != null) {
            eVar.q0(gVar);
        }
    }

    public void s0(com.disney.wdpro.facilityui.event.i iVar) {
        com.disney.wdpro.facilityui.adapters.e eVar = this.finderListAdapter;
        if (eVar != null) {
            eVar.r0(iVar);
        }
    }
}
