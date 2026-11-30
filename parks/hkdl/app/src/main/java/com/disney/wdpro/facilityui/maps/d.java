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
import au.a0;
import au.y;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.support.views.f0;
import com.google.common.collect.j0;
import com.google.common.collect.l0;
import com.google.common.collect.v0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import qs.u;
import qs.v;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class d extends androidx.fragment.app.l implements TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    protected qm.j analyticsHelper;
    private boolean canNavigateToDetails;
    private InterfaceC0049d dismissListener;

    @Inject
    protected qt.h facetCategoryConfig;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected jt.d facilityDetailNavigationProvider;
    private au.q facilityFilter;

    @Inject
    protected u facilityLocationRule;

    @Inject
    protected v facilityStatusRule;
    private ns.e finderListAdapter;
    private c finderListener;

    @Inject
    protected bp.l glueTextUtil;
    private RecyclerView infoWindowList;

    @Inject
    protected LiveConfigurations liveConfigurations;
    private vo.b navigator;

    @Inject
    protected List<a0> properties;
    private ws.g schedulesEvent;

    @Inject
    protected y sorter;

    @Inject
    protected x time;
    private ws.i waitTimesEvent;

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

    class b implements f0.b {
        b() {
        }

        public void a(View view, int i) {
            au.x xVar = d.this.finderListAdapter.N().get(i);
            d.this.analyticsHelper.e("OpenPinStackDetail", ps.e.a(), v0.k("page.detailname", xVar.getName()), v0.k("entity.type", xVar.F1().name()), v0.k("onesourceid", xVar.getId().split(";")[0]), v0.k("view.type", "Map"));
            if (d.this.finderListener != null) {
                d.this.finderListener.f("OpenPinStackDetail", xVar);
                if (d.this.canNavigateToDetails) {
                    d.this.finderListener.c(xVar);
                    return;
                }
                return;
            }
            d dVar = d.this;
            IntentNavigationEntry intentNavigationEntryB = dVar.facilityDetailNavigationProvider.b(dVar.requireActivity(), xVar, false, d.this.facilityFilter, 2, xVar.getName(), true, null, null, null);
            if (d.this.canNavigateToDetails) {
                d.this.navigator.navigate(null, intentNavigationEntryB);
            }
        }
    }

    public interface c {
        void a();

        void b();

        void c(au.x xVar);

        void f(String str, au.x xVar);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.d$d, reason: collision with other inner class name */
    public interface InterfaceC0049d {
        void onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d v2(j0<au.x> j0Var, ws.i iVar, ws.g gVar, l0<String, au.x> l0Var, au.q qVar, boolean z) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ancestors", l0Var);
        bundle.putSerializable("closeFacilities", j0Var);
        bundle.putSerializable("facilityFilter", qVar);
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
        this.navigator = activity instanceof vo.b ? (vo.b) activity : null;
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("FinderInfoWindowDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderInfoWindowDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderInfoWindowDialogFragment#onCreate", (ArrayList) null);
        }
        ((ls.b) requireActivity().getApplication()).k().h(this);
        super.onCreate(bundle);
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "FinderInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FinderInfoWindowDialogFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(l2.fragment_finder_info_window_dialog, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.info_window_list);
        this.infoWindowList = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(viewInflate.getContext(), 1, false));
        this.infoWindowList.s(new com.disney.wdpro.support.widget.i(requireActivity(), 16, 16));
        if (getArguments() != null) {
            l0<String, au.x> l0VarF = l0.f((Map) getArguments().getSerializable("ancestors"));
            this.finderListAdapter = new ns.e(getContext(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, this.liveConfigurations, this.glueTextUtil);
            List<au.x> listSort = this.sorter.sort((List) getArguments().getSerializable("closeFacilities"));
            this.facilityFilter = (au.q) getArguments().getSerializable("facilityFilter");
            this.finderListAdapter.U(listSort, l0VarF);
            this.finderListAdapter.Y(this.waitTimesEvent);
            this.finderListAdapter.X(this.schedulesEvent);
            this.infoWindowList.setAdapter(this.finderListAdapter);
            viewInflate.getViewTreeObserver().addOnPreDrawListener(new a(viewInflate));
            this.infoWindowList.v(new f0(requireActivity(), new b()));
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
            cVar.b();
        }
        InterfaceC0049d interfaceC0049d = this.dismissListener;
        if (interfaceC0049d != null) {
            interfaceC0049d.onDismiss();
        }
    }

    public void onStart() {
        super.onStart();
        c cVar = this.finderListener;
        if (cVar != null) {
            cVar.a();
        }
    }

    protected void onStop() {
        super.onStop();
    }

    public void w2(InterfaceC0049d interfaceC0049d) {
        this.dismissListener = interfaceC0049d;
    }

    public void x2(ws.g gVar) {
        ns.e eVar = this.finderListAdapter;
        if (eVar != null) {
            eVar.X(gVar);
        }
    }

    public void y2(ws.i iVar) {
        ns.e eVar = this.finderListAdapter;
        if (eVar != null) {
            eVar.Y(iVar);
        }
    }
}
