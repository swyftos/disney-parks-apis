package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.facilityui.viewmodels.DetailMapResult;
import hp.PinStackDialogData;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class v0 extends com.disney.wdpro.facilityui.maps.b implements bn.a {
    private static final String FACILITY_NAME_PARAM = "facilityName";
    private static final String FINDER_ITEM_LIST_PARAM = "finder_item_list";
    private static final String FINDER_ITEM_PARAM = "facilities";
    private static final String SHOULD_DISPLAY_CTAS = "shouldDisplayCTAs";
    private static final String SHOW_HEADER_PARAM = "show_header_param";
    public static final String TAG = "v0";
    private com.google.common.collect.a1<String, gp.x> ancestorsOfPOIs;

    @Inject
    com.disney.wdpro.analytics.o crashHelper;
    private com.disney.wdpro.facilityui.viewmodels.i detailMapViewModel;

    @Inject
    y0 facilityConfig;

    @Inject
    com.disney.wdpro.facilityui.business.u facilityLocationRule;
    private String facilityName;

    @Inject
    com.disney.wdpro.facilityui.business.v facilityStatusRule;

    @Inject
    com.disney.wdpro.facilityui.manager.p facilityUIManager;

    @Inject
    com.disney.wdpro.commons.utils.l glueTextUtil;
    private com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x> groupedFacilities;
    private com.disney.wdpro.facilityui.adapters.h infoWindowAdapter;
    private com.disney.wdpro.facilityui.adapters.f infoWindowViewHolder;
    private ep.d lastSelectedMarker;

    @Inject
    LiveConfigurations liveConfigurations;
    private TextView nameTextView;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private boolean shouldDisplayCTAs;
    private boolean showHeader;

    @Inject
    androidx.lifecycle.u1.c viewModelFactory;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;
    private androidx.lifecycle.s0<com.disney.wdpro.facilityui.event.i> waitTimesListener = new a();

    class a implements androidx.lifecycle.s0<com.disney.wdpro.facilityui.event.i> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(com.disney.wdpro.facilityui.event.i iVar) {
            v0.this.waitTimesEvent = iVar;
            v0.this.reloadWaitTimes();
        }
    }

    class b extends com.disney.wdpro.facilityui.maps.s {
        b(com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
            super(rVar, hVar);
        }

        @Override // com.disney.wdpro.facilityui.maps.s
        protected void setLocateMeProperties(boolean z) {
            super.setLocateMeProperties(z);
            v0.this.locateMeButtonDisplay(z);
        }
    }

    class c implements com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a {
        c() {
        }

        @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a
        public View getInfoWindow(ep.d dVar) {
            v0.this.lastSelectedMarker = dVar;
            return v0.this.getInfoWindow(dVar);
        }

        @Override // com.disney.wdpro.facilityui.maps.provider.a.InterfaceC0022a
        public View m() {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getInfoWindow(ep.d dVar) {
        if (getActivity() == null || dVar == null) {
            return null;
        }
        if (this.infoWindowAdapter.g0() == null) {
            this.crashHelper.recordHandledException(new NullPointerException("getFacilities() is null, class " + getClass().getName()));
            return null;
        }
        com.disney.wdpro.facilityui.adapters.h hVar = this.infoWindowAdapter;
        if (hVar != null && hVar.g0().size() > 1) {
            showPinStackDialog(new PinStackDialogData(this.infoWindowAdapter.g0(), this.waitTimesEvent, this.schedulesEvent, com.google.common.collect.a1.p(), new gp.q.a().h()), false);
            return null;
        }
        com.disney.wdpro.facilityui.adapters.h hVar2 = this.infoWindowAdapter;
        if (hVar2 != null) {
            if (this.infoWindowViewHolder == null) {
                this.infoWindowViewHolder = hVar2.createViewHolder(this.mapProvider.getMapView(), 0);
            }
            com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
            if (iVar != null) {
                this.infoWindowAdapter.r0(iVar);
            }
            com.disney.wdpro.facilityui.event.g gVar = this.schedulesEvent;
            if (gVar != null) {
                this.infoWindowAdapter.q0(gVar);
            }
            this.infoWindowAdapter.bindViewHolder(this.infoWindowViewHolder, 0);
        }
        this.mapProvider.setMarkerWithInfoWindow(dVar, ((RecyclerView.g0) this.infoWindowViewHolder).itemView);
        return ((RecyclerView.g0) this.infoWindowViewHolder).itemView;
    }

    private void initPins(List<gp.x> list) {
        com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x> z0VarB = com.google.common.collect.w1.b(list, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.fragments.p0
            public final Object apply(Object obj) {
                return v0.o0((gp.x) obj);
            }
        });
        this.groupedFacilities = z0VarB;
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar).setFacilities(z0VarB);
        }
        this.infoWindowAdapter.m0(list);
        reloadWaitTimes();
        refreshBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(DetailMapResult aVar) {
        this.ancestorsOfPOIs = aVar.b();
        com.disney.wdpro.facilityui.fragments.detail.p pVarA = aVar.getFinderDetailModel();
        if (pVarA != null) {
            initPins(pVarA, getView());
            onFacilityInformationLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
        reloadWaitTimes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMap$2(FinderClusterItem finderClusterItem) {
        if (getArguments() == null || !getArguments().containsKey(FINDER_ITEM_PARAM)) {
            this.infoWindowAdapter.m0(finderClusterItem.m1());
            return;
        }
        gp.x xVar = (gp.x) getArguments().getSerializable(FINDER_ITEM_PARAM);
        com.google.common.collect.a1<String, gp.x> a1VarQ = com.google.common.collect.a1.q(xVar.getId(), xVar);
        if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
            this.infoWindowAdapter.n0(finderClusterItem.m1(), this.ancestorsOfPOIs);
        } else {
            this.infoWindowAdapter.n0(finderClusterItem.m1(), a1VarQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMap$3(com.disney.wdpro.commons.utils.p pVar) {
        this.infoWindowAdapter.m0(null);
    }

    public static v0 newInstance(gp.x xVar, boolean z, String str, boolean z2) {
        v0 v0Var = new v0();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, z);
        bundle.putSerializable(FINDER_ITEM_PARAM, xVar);
        bundle.putString(FACILITY_NAME_PARAM, str);
        bundle.putBoolean(SHOULD_DISPLAY_CTAS, z2);
        v0Var.setArguments(bundle);
        return v0Var;
    }

    public static /* synthetic */ com.disney.wdpro.commons.utils.p o0(gp.x xVar) {
        return new com.disney.wdpro.commons.utils.p(xVar.getLatitude(), xVar.getLongitude());
    }

    public static /* synthetic */ com.disney.wdpro.commons.utils.p r0(gp.x xVar) {
        return new com.disney.wdpro.commons.utils.p(xVar.getLatitude(), xVar.getLongitude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadWaitTimes() {
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar).reloadWaitTimes(this.waitTimesEvent, this.schedulesEvent);
        }
        this.infoWindowAdapter.r0(this.waitTimesEvent);
    }

    private void setupMap() {
        this.infoWindowAdapter = new com.disney.wdpro.facilityui.adapters.h(getContext(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, this.shouldDisplayCTAs, this.liveConfigurations, this.glueTextUtil);
        this.mapProvider.setInfoWindowAdapter(new c());
        com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
        if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            ((com.disney.wdpro.facilityui.maps.provider.a) bVar).setOnFacilitySelectedListener(new ep.e() { // from class: com.disney.wdpro.facilityui.fragments.q0
                @Override // ep.e
                public final void L(FinderClusterItem finderClusterItem) {
                    this.a.lambda$setupMap$2(finderClusterItem);
                }
            });
        }
        this.mapProvider.setOnMapClickListener(new com.disney.wdpro.facilityui.maps.provider.h.a() { // from class: com.disney.wdpro.facilityui.fragments.r0
            @Override // com.disney.wdpro.facilityui.maps.provider.h.a
            public final void a(com.disney.wdpro.commons.utils.p pVar) {
                this.a.lambda$setupMap$3(pVar);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(com.disney.wdpro.facilityui.maps.r rVar, com.disney.wdpro.facilityui.maps.provider.h hVar) {
        return new b(rVar, hVar);
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected int layoutId() {
        return this.mapProvider.detailMapResourceId();
    }

    public boolean onBackPressed() {
        ep.d dVar = this.lastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return false;
        }
        this.lastSelectedMarker.a();
        return true;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.detailMapViewModel = (com.disney.wdpro.facilityui.viewmodels.i) androidx.lifecycle.v1.f(requireActivity(), this.viewModelFactory).a(com.disney.wdpro.facilityui.viewmodels.i.class);
        if (getArguments() == null) {
            throw new IllegalStateException("detail map called with no args");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.nameTextView = (TextView) viewOnCreateView.findViewById(com.disney.wdpro.facilityui.k2.finder_detail_name);
        if (getArguments() != null) {
            boolean z = getArguments().getBoolean(SHOW_HEADER_PARAM);
            this.showHeader = z;
            this.nameTextView.setVisibility(z ? 0 : 8);
            setupMap();
            this.shouldDisplayCTAs = getArguments().getBoolean(SHOULD_DISPLAY_CTAS, false);
            if (!getArguments().containsKey(FINDER_ITEM_PARAM)) {
                if (!getArguments().containsKey(FINDER_ITEM_LIST_PARAM)) {
                    throw new IllegalStateException("Detail map with no facility");
                }
                initPins((List) getArguments().getSerializable(FINDER_ITEM_LIST_PARAM));
                return viewOnCreateView;
            }
            gp.x xVar = (gp.x) getArguments().getSerializable(FINDER_ITEM_PARAM);
            if (xVar != null) {
                this.detailMapViewModel.F(xVar);
                return viewOnCreateView;
            }
        }
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public void onDestroy() {
        super.onDestroy();
        this.waitTimesListener = null;
        this.schedulesEvent = null;
    }

    protected void onFacilityInformationLoaded() {
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onResume() {
        super.onResume();
        if (this.mapProvider.showLocateMe()) {
            locateMeButtonDisplay(true);
        } else {
            getLocateMeButton().setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(com.disney.wdpro.facilityui.k2.detail_title_wrapper);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        manage(this.detailMapViewModel.y()).observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.fragments.t0
            public final void onChanged(Object obj) {
                this.a.lambda$onViewCreated$0((DetailMapResult) obj);
            }
        });
        manage(this.detailMapViewModel.I()).observe(getViewLifecycleOwner(), this.waitTimesListener);
        manage(this.detailMapViewModel.H()).observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.fragments.u0
            public final void onChanged(Object obj) {
                this.a.lambda$onViewCreated$1((com.disney.wdpro.facilityui.event.g) obj);
            }
        });
    }

    public void refreshBounds() {
        com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x> z0Var = this.groupedFacilities;
        com.google.common.collect.v0 v0VarC = z0Var != null ? z0Var.C() : null;
        if (v0VarC == null || v0VarC.isEmpty()) {
            return;
        }
        if (v0VarC.size() == 1) {
            gp.x xVar = (gp.x) v0VarC.j().next();
            this.mapProvider.moveCamera(new com.disney.wdpro.commons.utils.p(xVar.getLatitude(), xVar.getLongitude()), ((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.getDefZoom());
            return;
        }
        com.disney.wdpro.commons.utils.q.a aVar = new com.disney.wdpro.commons.utils.q.a();
        com.google.common.collect.i3 i3VarJ = v0VarC.j();
        while (i3VarJ.hasNext()) {
            gp.x xVar2 = (gp.x) i3VarJ.next();
            aVar.b(new com.disney.wdpro.commons.utils.p(xVar2.getLatitude(), xVar2.getLongitude()));
        }
        this.mapProvider.moveCamera(aVar.a(), (int) getResources().getDimension(com.disney.wdpro.facilityui.h2.find_on_map_zoom));
    }

    private void initPins(com.disney.wdpro.facilityui.fragments.detail.p pVar, View view) {
        List<gp.x> listL = pVar.k().isEmpty() ? com.google.common.collect.q1.l(new gp.x[]{pVar.g()}) : pVar.k();
        com.google.common.collect.z0<com.disney.wdpro.commons.utils.p, gp.x> z0VarB = com.google.common.collect.w1.b(listL, new com.google.common.base.k() { // from class: com.disney.wdpro.facilityui.fragments.s0
            public final Object apply(Object obj) {
                return v0.r0((gp.x) obj);
            }
        });
        this.groupedFacilities = z0VarB;
        if (view != null) {
            com.disney.wdpro.facilityui.maps.provider.b bVar = this.mapProvider;
            if (bVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
                ((com.disney.wdpro.facilityui.maps.provider.a) bVar).setFacilities(z0VarB);
            }
            this.infoWindowAdapter.m0(listL);
            reloadWaitTimes();
            if (this.showHeader) {
                this.nameTextView.setText(!TextUtils.isEmpty(this.facilityName) ? this.facilityName : pVar.g().getName());
            }
        }
        refreshBounds();
    }

    public static v0 newInstance(gp.x xVar, boolean z, String str) {
        return newInstance(xVar, z, str, false);
    }

    public static v0 newInstance(gp.x xVar, boolean z) {
        return newInstance(xVar, z, null, false);
    }

    public static v0 newInstance(gp.x xVar) {
        return newInstance(xVar, true);
    }

    public static v0 newInstance(List<gp.x> list, boolean z) {
        v0 v0Var = new v0();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, false);
        bundle.putSerializable(FINDER_ITEM_LIST_PARAM, (Serializable) list);
        bundle.putBoolean(SHOULD_DISPLAY_CTAS, z);
        v0Var.setArguments(bundle);
        return v0Var;
    }

    public static v0 newInstance(List<gp.x> list) {
        return newInstance(list, false);
    }
}
