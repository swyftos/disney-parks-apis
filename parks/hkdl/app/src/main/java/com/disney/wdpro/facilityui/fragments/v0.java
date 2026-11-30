package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bu.PinStackDialogData;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import iu.DetailMapResult;
import java.io.Serializable;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class v0 extends com.disney.wdpro.facilityui.maps.b implements vo.a {
    private static final String FACILITY_NAME_PARAM = "facilityName";
    private static final String FINDER_ITEM_LIST_PARAM = "finder_item_list";
    private static final String FINDER_ITEM_PARAM = "facilities";
    private static final String SHOULD_DISPLAY_CTAS = "shouldDisplayCTAs";
    private static final String SHOW_HEADER_PARAM = "show_header_param";
    public static final String TAG = "v0";
    private com.google.common.collect.l0<String, au.x> ancestorsOfPOIs;

    @Inject
    qm.n crashHelper;
    private iu.i detailMapViewModel;

    @Inject
    y0 facilityConfig;

    @Inject
    qs.u facilityLocationRule;
    private String facilityName;

    @Inject
    qs.v facilityStatusRule;

    @Inject
    qt.m facilityUIManager;

    @Inject
    bp.l glueTextUtil;
    private com.google.common.collect.k0<bp.p, au.x> groupedFacilities;
    private ns.h infoWindowAdapter;
    private ns.f infoWindowViewHolder;
    private ut.d lastSelectedMarker;

    @Inject
    LiveConfigurations liveConfigurations;
    private TextView nameTextView;
    private ws.g schedulesEvent;
    private boolean shouldDisplayCTAs;
    private boolean showHeader;

    @Inject
    androidx.lifecycle.u1.c viewModelFactory;
    private ws.i waitTimesEvent;
    private androidx.lifecycle.s0<ws.i> waitTimesListener = new a();

    class a implements androidx.lifecycle.s0<ws.i> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ws.i iVar) {
            v0.this.waitTimesEvent = iVar;
            v0.this.reloadWaitTimes();
        }
    }

    class b extends com.disney.wdpro.facilityui.maps.s {
        b(com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar) {
            super(rVar, hVar);
        }

        @Override // com.disney.wdpro.facilityui.maps.s
        protected void c(boolean z) {
            super.c(z);
            v0.this.locateMeButtonDisplay(z);
        }
    }

    class c implements wt.a.InterfaceC0143a {
        c() {
        }

        @Override // wt.a.InterfaceC0143a
        public View getInfoWindow(ut.d dVar) {
            v0.this.lastSelectedMarker = dVar;
            return v0.this.getInfoWindow(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getInfoWindow(ut.d dVar) {
        if (getActivity() == null || dVar == null) {
            return null;
        }
        if (this.infoWindowAdapter.N() == null) {
            this.crashHelper.recordHandledException(new NullPointerException("getFacilities() is null, class " + getClass().getName()));
            return null;
        }
        ns.h hVar = this.infoWindowAdapter;
        if (hVar != null && hVar.N().size() > 1) {
            showPinStackDialog(new PinStackDialogData(this.infoWindowAdapter.N(), this.waitTimesEvent, this.schedulesEvent, com.google.common.collect.l0.n(), new au.q.a().h()), false);
            return null;
        }
        ns.h hVar2 = this.infoWindowAdapter;
        if (hVar2 != null) {
            if (this.infoWindowViewHolder == null) {
                this.infoWindowViewHolder = hVar2.createViewHolder(this.mapProvider.getMapView(), 0);
            }
            ws.i iVar = this.waitTimesEvent;
            if (iVar != null) {
                this.infoWindowAdapter.Y(iVar);
            }
            ws.g gVar = this.schedulesEvent;
            if (gVar != null) {
                this.infoWindowAdapter.X(gVar);
            }
            this.infoWindowAdapter.bindViewHolder(this.infoWindowViewHolder, 0);
        }
        this.mapProvider.setMarkerWithInfoWindow(dVar, ((RecyclerView.f0) this.infoWindowViewHolder).itemView);
        return ((RecyclerView.f0) this.infoWindowViewHolder).itemView;
    }

    private void initPins(List<au.x> list) {
        com.google.common.collect.k0<bp.p, au.x> k0VarB = com.google.common.collect.y0.b(list, new com.google.common.base.h() { // from class: com.disney.wdpro.facilityui.fragments.p0
            public final Object apply(Object obj) {
                return v0.u2((au.x) obj);
            }
        });
        this.groupedFacilities = k0VarB;
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            ((wt.a) bVar).setFacilities(k0VarB);
        }
        this.infoWindowAdapter.T(list);
        reloadWaitTimes();
        refreshBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(DetailMapResult aVar) {
        this.ancestorsOfPOIs = aVar.b();
        zs.m mVarA = aVar.getFinderDetailModel();
        if (mVarA != null) {
            initPins(mVarA, getView());
            onFacilityInformationLoaded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(ws.g gVar) {
        this.schedulesEvent = gVar;
        reloadWaitTimes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMap$2(FinderClusterItem finderClusterItem) {
        if (getArguments() == null || !getArguments().containsKey(FINDER_ITEM_PARAM)) {
            this.infoWindowAdapter.T(finderClusterItem.o1());
            return;
        }
        au.x xVar = (au.x) getArguments().getSerializable(FINDER_ITEM_PARAM);
        com.google.common.collect.l0<String, au.x> l0VarO = com.google.common.collect.l0.o(xVar.getId(), xVar);
        if (xVar.getType() == Facility.FacilityDataType.POINT_OF_INTEREST) {
            this.infoWindowAdapter.U(finderClusterItem.o1(), this.ancestorsOfPOIs);
        } else {
            this.infoWindowAdapter.U(finderClusterItem.o1(), l0VarO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMap$3(bp.p pVar) {
        this.infoWindowAdapter.T(null);
    }

    public static v0 newInstance(au.x xVar, boolean z, String str, boolean z2) {
        v0 v0Var = new v0();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, z);
        bundle.putSerializable(FINDER_ITEM_PARAM, xVar);
        bundle.putString(FACILITY_NAME_PARAM, str);
        bundle.putBoolean(SHOULD_DISPLAY_CTAS, z2);
        v0Var.setArguments(bundle);
        return v0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadWaitTimes() {
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            ((wt.a) bVar).reloadWaitTimes(this.waitTimesEvent, this.schedulesEvent);
        }
        this.infoWindowAdapter.Y(this.waitTimesEvent);
    }

    private void setupMap() {
        this.infoWindowAdapter = new ns.h(getContext(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, this.shouldDisplayCTAs, this.liveConfigurations, this.glueTextUtil);
        this.mapProvider.setInfoWindowAdapter(new c());
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            ((wt.a) bVar).setOnFacilitySelectedListener(new ut.e() { // from class: com.disney.wdpro.facilityui.fragments.q0
                @Override // ut.e
                public final void X0(FinderClusterItem finderClusterItem) {
                    this.a.lambda$setupMap$2(finderClusterItem);
                }
            });
        }
        this.mapProvider.setOnMapClickListener(new wt.h.a() { // from class: com.disney.wdpro.facilityui.fragments.r0
            @Override // wt.h.a
            public final void a(bp.p pVar) {
                this.a.lambda$setupMap$3(pVar);
            }
        });
    }

    public static /* synthetic */ bp.p u2(au.x xVar) {
        return new bp.p(xVar.getLatitude(), xVar.getLongitude());
    }

    public static /* synthetic */ bp.p x2(au.x xVar) {
        return new bp.p(xVar.getLatitude(), xVar.getLongitude());
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar) {
        return new b(rVar, hVar);
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected int layoutId() {
        return this.mapProvider.detailMapResourceId();
    }

    @Override // vo.a
    public boolean onBackPressed() {
        ut.d dVar = this.lastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return false;
        }
        this.lastSelectedMarker.a();
        return true;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.detailMapViewModel = (iu.i) androidx.lifecycle.v1.d(requireActivity(), this.viewModelFactory).a(iu.i.class);
        if (getArguments() == null) {
            throw new IllegalStateException("detail map called with no args");
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.nameTextView = (TextView) viewOnCreateView.findViewById(ls.j2.finder_detail_name);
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
            au.x xVar = (au.x) getArguments().getSerializable(FINDER_ITEM_PARAM);
            if (xVar != null) {
                this.detailMapViewModel.S(xVar);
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

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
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
        View viewFindViewById = view.findViewById(ls.j2.detail_title_wrapper);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        manage(this.detailMapViewModel.L()).observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.fragments.t0
            public final void onChanged(Object obj) {
                this.a.lambda$onViewCreated$0((DetailMapResult) obj);
            }
        });
        manage(this.detailMapViewModel.V()).observe(getViewLifecycleOwner(), this.waitTimesListener);
        manage(this.detailMapViewModel.U()).observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.facilityui.fragments.u0
            public final void onChanged(Object obj) {
                this.a.lambda$onViewCreated$1((ws.g) obj);
            }
        });
    }

    public void refreshBounds() {
        com.google.common.collect.k0<bp.p, au.x> k0Var = this.groupedFacilities;
        com.google.common.collect.h0 h0VarC = k0Var != null ? k0Var.C() : null;
        if (h0VarC == null || h0VarC.isEmpty()) {
            return;
        }
        if (h0VarC.size() == 1) {
            au.x xVar = (au.x) h0VarC.h().next();
            this.mapProvider.moveCamera(new bp.p(xVar.getLatitude(), xVar.getLongitude()), ((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.e());
            return;
        }
        bp.q.a aVar = new bp.q.a();
        com.google.common.collect.b2 b2VarH = h0VarC.h();
        while (b2VarH.hasNext()) {
            au.x xVar2 = (au.x) b2VarH.next();
            aVar.b(new bp.p(xVar2.getLatitude(), xVar2.getLongitude()));
        }
        this.mapProvider.moveCamera(aVar.a(), (int) getResources().getDimension(ls.g2.find_on_map_zoom));
    }

    private void initPins(zs.m mVar, View view) {
        List<au.x> listK = mVar.k().isEmpty() ? com.google.common.collect.u0.k(new au.x[]{mVar.g()}) : mVar.k();
        com.google.common.collect.k0<bp.p, au.x> k0VarB = com.google.common.collect.y0.b(listK, new com.google.common.base.h() { // from class: com.disney.wdpro.facilityui.fragments.s0
            public final Object apply(Object obj) {
                return v0.x2((au.x) obj);
            }
        });
        this.groupedFacilities = k0VarB;
        if (view != null) {
            wt.b bVar = this.mapProvider;
            if (bVar instanceof wt.a) {
                ((wt.a) bVar).setFacilities(k0VarB);
            }
            this.infoWindowAdapter.T(listK);
            reloadWaitTimes();
            if (this.showHeader) {
                this.nameTextView.setText(!TextUtils.isEmpty(this.facilityName) ? this.facilityName : mVar.g().getName());
            }
        }
        refreshBounds();
    }

    public static v0 newInstance(au.x xVar, boolean z, String str) {
        return newInstance(xVar, z, str, false);
    }

    public static v0 newInstance(au.x xVar, boolean z) {
        return newInstance(xVar, z, null, false);
    }

    public static v0 newInstance(au.x xVar) {
        return newInstance(xVar, true);
    }

    public static v0 newInstance(List<au.x> list, boolean z) {
        v0 v0Var = new v0();
        Bundle bundle = new Bundle();
        bundle.putBoolean(SHOW_HEADER_PARAM, false);
        bundle.putSerializable(FINDER_ITEM_LIST_PARAM, (Serializable) list);
        bundle.putBoolean(SHOULD_DISPLAY_CTAS, z);
        v0Var.setArguments(bundle);
        return v0Var;
    }

    public static v0 newInstance(List<au.x> list) {
        return newInstance(list, false);
    }
}
