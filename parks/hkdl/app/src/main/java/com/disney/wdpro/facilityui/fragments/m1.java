package com.disney.wdpro.facilityui.fragments;

import android.app.Activity;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bu.PinStackDialogData;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class m1 extends com.disney.wdpro.facilityui.maps.b implements ut.e, wt.a.InterfaceC0143a, wt.a.b, z0 {
    private com.google.common.collect.l0<String, au.x> ancestors;

    @Inject
    protected qt.h facetCategoryConfig;

    @Inject
    protected y0 facilityConfig;

    @Inject
    protected qs.u facilityLocationRule;

    @Inject
    protected qs.v facilityStatusRule;

    @Inject
    bp.l glueTextUtil;
    private com.google.common.collect.k0<bp.p, au.x> groupedFacilities;
    protected ns.h infoWindowAdapter;
    private ns.f infoWindowViewHolder;

    @Inject
    LiveConfigurations liveConfigurations;
    protected ut.d mLastSelectedMarker;
    protected int mMapPadding;
    protected h1 mapListener;
    private a mapLocationChangeListener;
    private List<au.x> nearbyFacilities;

    @Inject
    protected List<au.z> parkHours;
    private ws.g schedulesEvent;

    @Inject
    protected js.d0 schedulesRepository;
    private FinderClusterItem selectedItem;
    private boolean showBounds;

    @Inject
    wt.m travelTimeProvider;
    private ws.i waitTimesEvent;

    private static class a extends com.disney.wdpro.facilityui.maps.s {
        private final WeakReference<h1> mapListenerRef;
        private final WeakReference<wt.h> mapProviderRef;

        @Override // com.disney.wdpro.facilityui.maps.s, wt.g
        public void a(Location location) {
            WeakReference<h1> weakReference = this.mapListenerRef;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            h1 h1Var = this.mapListenerRef.get();
            if (this.mapConfiguration.m().b(new bp.p(location.getLatitude(), location.getLongitude()))) {
                h1Var.e(true);
                return;
            }
            WeakReference<wt.h> weakReference2 = this.mapProviderRef;
            if (weakReference2 != null && weakReference2.get() != null) {
                this.mapProviderRef.get().setMyLocationEnabled(false);
            }
            h1Var.e(false);
        }

        private a(h1 h1Var, com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar) {
            super(rVar, hVar);
            this.mapListenerRef = new WeakReference<>(h1Var);
            this.mapProviderRef = new WeakReference<>(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A2(bp.p pVar) {
        this.mapListener.b();
    }

    private void B2() {
        a aVar = this.mapLocationChangeListener;
        if (aVar != null) {
            aVar.mapListenerRef.clear();
            this.mapLocationChangeListener.mapProviderRef.clear();
        }
    }

    private au.x w2(au.x xVar) {
        com.google.common.collect.l0<String, au.x> l0Var = this.ancestors;
        au.x xVar2 = l0Var != null ? (au.x) l0Var.get(xVar.x1()) : null;
        return xVar2 != null ? xVar2 : xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x2(PinStackDialogData pinStackDialogData) {
        showPinStackDialog(pinStackDialogData, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(int i) {
        ut.d dVar = this.mLastSelectedMarker;
        if (dVar == null || !dVar.b()) {
            return;
        }
        this.mLastSelectedMarker.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z2(FinderClusterItem finderClusterItem, au.x xVar) {
        return Math.abs(finderClusterItem.b().getLatitude() - xVar.getLatitude()) <= 1.0E-4d && Math.abs(finderClusterItem.b().getLongitude() - xVar.getLongitude()) <= 1.0E-4d && !this.nearbyFacilities.contains(xVar);
    }

    @Override // wt.a.b
    public void R0(ut.d dVar) {
        this.mapListener.d("OpenPinDetail", this.selectedItem);
        this.mapListener.c(w2(this.selectedItem.X()));
    }

    @Override // ut.e
    public void X0(final FinderClusterItem finderClusterItem) {
        this.selectedItem = finderClusterItem;
        this.nearbyFacilities.clear();
        this.nearbyFacilities.addAll(finderClusterItem.o1());
        com.google.common.collect.x.m(this.groupedFacilities.C()).i(new com.google.common.base.q() { // from class: com.disney.wdpro.facilityui.fragments.i1
            public final boolean apply(Object obj) {
                return this.a.z2(finderClusterItem, (au.x) obj);
            }
        }).h(this.nearbyFacilities);
        this.infoWindowAdapter.U(this.nearbyFacilities, this.ancestors);
        if (this.nearbyFacilities.size() == 1 && (this.nearbyFacilities.get(0) instanceof au.v)) {
            au.v vVar = (au.v) this.nearbyFacilities.get(0);
            vVar.k(null);
            this.travelTimeProvider.b(vVar);
        }
    }

    @Override // wt.a.InterfaceC0143a
    public View getInfoWindow(ut.d dVar) {
        if (getActivity() != null && this.selectedItem != null) {
            this.mapListener.a();
            if (!this.selectedItem.a() && this.nearbyFacilities.size() <= 1) {
                this.mLastSelectedMarker = dVar;
                if (this.infoWindowViewHolder == null) {
                    this.infoWindowViewHolder = this.infoWindowAdapter.createViewHolder(this.mapProvider.getMapView(), 0);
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
                this.mapProvider.setMarkerWithInfoWindow(dVar, ((RecyclerView.f0) this.infoWindowViewHolder).itemView);
                return ((RecyclerView.f0) this.infoWindowViewHolder).itemView;
            }
            final PinStackDialogData pinStackDialogData = new PinStackDialogData(this.infoWindowAdapter.N(), this.waitTimesEvent, this.schedulesEvent, this.ancestors, new au.q.a().h());
            this.mapProvider.getMapView().post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.x2(pinStackDialogData);
                }
            });
        }
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    protected com.disney.wdpro.facilityui.maps.s getMapLocationChangeListener(com.disney.wdpro.facilityui.maps.r rVar, wt.h hVar) {
        return new a(this.mapListener, rVar, hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof vo.b)) {
            throw new IllegalStateException("Activity must extends " + vo.b.class.getName());
        }
        if (activity instanceof h1) {
            this.mapListener = (h1) activity;
            return;
        }
        throw new IllegalStateException("Activity must implement " + h1.class.getName());
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null || !getArguments().containsKey("boundsArgs")) {
            return;
        }
        this.showBounds = getArguments().getBoolean("boundsArgs");
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.mMapPadding = (int) getResources().getDimension(ls.g2.margin_small);
        setupMap();
        ns.h hVar = new ns.h(requireActivity(), this.facilityLocationRule, this.facilityStatusRule, this.facilityConfig, true, this.liveConfigurations, this.glueTextUtil);
        this.infoWindowAdapter = hVar;
        hVar.V(new ns.e.d() { // from class: com.disney.wdpro.facilityui.fragments.j1
            @Override // ns.e.d
            public final void a(int i) {
                this.a.y2(i);
            }
        });
        return viewOnCreateView;
    }

    @Override // com.disney.wdpro.facilityui.maps.b
    public void onDestroy() {
        super.onDestroy();
        this.mapListener = null;
        B2();
        this.mapLocationChangeListener = null;
    }

    @Override // com.disney.wdpro.facilityui.maps.b, com.disney.wdpro.facilityui.maps.p, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        this.mapListener.g(this);
    }

    @Subscribe
    public void onWalkingTimeRetrieved(wt.m.a aVar) {
        if (aVar != null && aVar.b() && this.nearbyFacilities.size() == 1 && this.infoWindowViewHolder != null && (this.nearbyFacilities.get(0) instanceof au.v)) {
            ((au.v) this.nearbyFacilities.get(0)).k(aVar.getTravelTimeInMinutes());
            this.infoWindowAdapter.U(this.nearbyFacilities, this.ancestors);
            this.infoWindowAdapter.bindViewHolder(this.infoWindowViewHolder, 0);
        }
    }

    protected void setupMap() {
        this.mapProvider.setInfoWindowAdapter(this);
        this.mapProvider.setOnInfoWindowClickListener(this);
        this.mapProvider.setOnMapClickListener(new wt.h.a() { // from class: com.disney.wdpro.facilityui.fragments.k1
            @Override // wt.h.a
            public final void a(bp.p pVar) {
                this.a.A2(pVar);
            }
        });
        if (this.showBounds) {
            displayBounds(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration.m());
        }
        wt.b bVar = this.mapProvider;
        if (bVar instanceof wt.a) {
            ((wt.a) bVar).setOnFacilitySelectedListener(this);
        }
        B2();
        a aVar = (a) getMapLocationChangeListener(((com.disney.wdpro.facilityui.maps.b) this).mapConfiguration, this.mapProvider);
        this.mapLocationChangeListener = aVar;
        this.mapProvider.setLocationChangeListener(aVar);
    }
}
